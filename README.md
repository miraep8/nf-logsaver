# nf-logsaver plugin

## Summary

When initiated this plugin does the following:
- creates a new logsaver directory to save log files in.  This will be in your specified `outdir` or, if none is specified in a folder called `results`.  The name of the new folder will be `logsaver_command_files`.
- for each step in your pipeline the `.command.err`, `.command.sh` and `.command.out` files will be moved from the `work` dir to the logsave dir and renamed with the name of that step plus the shrt version of the job specific hash. 

The intention of this is to help with debugging a particular step that went wrong, particularly if the `work` dir is deleted by default without needing to explicitly mark each of these log files as an expected output of the pipeline. 

## Get Started

1. Run a pipeline with the plugin: `nextflow run hello -plugins nf-logsaver@0.1.0`

If you wish to build locally:

1. Build and install the plugin to your local Nextflow installation: `make install`
2. Run a pipeline with the plugin: `nextflow run hello -plugins nf-logsaver@0.1.0`

## Examples

Running 
`nextflow run nf-core/taxprofiler \
            -r 1.2.5 \
            -profile <your profile> \
            -plugins nf-logsaver@0.1.0 \
            -params-file {params_file}`

On an example sample `gutzymo.1177` will result in a folder in your outdir with the following files (Note the hashes will be run-specific):

<details>
<summary>logsaver_command_files</summary>
'bracken_bracken (bracken_run|gutzymo.1177)_8aeb91.err'
'bracken_bracken (bracken_run|gutzymo.1177)_8aeb91.out'
'bracken_bracken (bracken_run|gutzymo.1177)_8aeb91.run'
'kraken2_kraken2 (bracken_run|bracken|gutzymo.1177)_8c5db9.err'
'kraken2_kraken2 (bracken_run|bracken|gutzymo.1177)_8c5db9.out'
'kraken2_kraken2 (bracken_run|bracken|gutzymo.1177)_8c5db9.run'
'kraken2_kraken2 (kraken_quick_run|kraken2|gutzymo.1177)_796a30.err'
'kraken2_kraken2 (kraken_quick_run|kraken2|gutzymo.1177)_796a30.out'
'kraken2_kraken2 (kraken_quick_run|kraken2|gutzymo.1177)_796a30.run'
'krakentools_kreport2krona (gutzymo.1177)_095ed2.err'
'krakentools_kreport2krona (gutzymo.1177)_095ed2.out'
'krakentools_kreport2krona (gutzymo.1177)_095ed2.run'
'krakentools_kreport2krona (gutzymo.1177)_dc623b.err'
'krakentools_kreport2krona (gutzymo.1177)_dc623b.out'
'krakentools_kreport2krona (gutzymo.1177)_dc623b.run'
'krona_cleanup (gutzymo.1177)_2beef9.err'
'krona_cleanup (gutzymo.1177)_2beef9.out'
'krona_cleanup (gutzymo.1177)_2beef9.run'
'krona_cleanup (gutzymo.1177)_ca6c75.err'
'krona_cleanup (gutzymo.1177)_ca6c75.out'
'krona_cleanup (gutzymo.1177)_ca6c75.run'
'krona_ktimporttext (bracken_run)_63dc7d.err'
'krona_ktimporttext (bracken_run)_63dc7d.out'
'krona_ktimporttext (bracken_run)_63dc7d.run'
'krona_ktimporttext (kraken_quick_run)_e15594.err'
'krona_ktimporttext (kraken_quick_run)_e15594.out'
'krona_ktimporttext (kraken_quick_run)_e15594.run'
'metaphlan_metaphlan (db1|gutzymo.1177)_6b01c4.err'
'metaphlan_metaphlan (db1|gutzymo.1177)_6b01c4.out'
'metaphlan_metaphlan (db1|gutzymo.1177)_6b01c4.run'
'multiqc_e8eeef.err'
'multiqc_e8eeef.out'
'multiqc_e8eeef.run'
</details>

## License
MIT

> [!NOTE]
> The Nextflow Plugin registry is currently available as preview technology. Contact info@nextflow.io to learn how to get access to it.
> 
