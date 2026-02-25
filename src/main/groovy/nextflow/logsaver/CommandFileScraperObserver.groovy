/*
 * Copyright 2025, Seqera Labs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package nextflow.logsaver

import groovy.transform.CompileStatic
import groovy.util.logging.Slf4j
import nextflow.Session
import nextflow.trace.TraceObserver
import nextflow.trace.TraceRecord
import nextflow.processor.TaskHandler
import nextflow.processor.TaskRun
import java.nio.file.Files
import java.io.File
import java.nio.file.Path
import java.nio.file.Paths

/**
 * Implements an observer that allows implementing custom
 * logic on nextflow execution events.
 */
@Slf4j
@CompileStatic
class CommandFileScraperObserver implements TraceObserver {

    private Session session
    private Path logFolder

    @Override
    void onFlowCreate(Session session) {
        this.session = session
        log.debug "CommandFileScraper plugin: Initialized successfully"
        def outdir = session.params.outdir ?: 'results'
        this.logFolder = Paths.get(outdir.toString()).resolve('logsaver_command_err_out_sh_files')
        if ( !Files.exists(logFolder) ) {
            Files.createDirectories(logFolder)
            log.info "Created plugin log directory: ${logFolder}"
        }
    }

    @Override
    void onProcessComplete(TaskHandler handler, TraceRecord trace) {
        
        TaskRun task = handler.getTask()

       if (task && task.workDir && logFolder) {
            def fileMap = [
                '.command.err': '.err',
                '.command.out': '.out',
                '.command.sh': '.sh'
            ]
            def procName = task.name.tokenize(':')[-1].toLowerCase()
            def shortHash = task.hash.toString().substring(0, 6)
            def fileBase = "${procName}_${shortHash}"
            fileMap.each { String fileName, String extension ->
                Path workdirCommandFile = task.workDir.resolve(fileName)
                
                if (Files.exists(workdirCommandFile)) {
                    Path destination = logFolder.resolve("${fileBase}${extension}")
                    Files.copy(workdirCommandFile, destination, java.nio.file.StandardCopyOption.REPLACE_EXISTING)
                }
            }
        }
    }
}
