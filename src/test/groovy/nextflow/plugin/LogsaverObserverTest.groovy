package nextflow.plugin

import nextflow.Session
import spock.lang.Specification

/**
 * Implements a basic factory test
 *
 */
class LogsaverObserverTest extends Specification {

    def 'should create the observer instance' () {
        given:
        def factory = new LogsaverFactory()
        when:
        def result = factory.create(Mock(Session))
        then:
        result.size() == 1
        result.first() instanceof LogsaverObserver
    }

}
