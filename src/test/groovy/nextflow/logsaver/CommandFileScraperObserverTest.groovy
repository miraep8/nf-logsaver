package miraep8.plugin

import nextflow.Session
import spock.lang.Specification

/**
 * Implements a basic factory test
 *
 */
class CommandFileScraperObserverTest extends Specification {

    def 'should create the observer instance' () {
        given:
        def factory = new CommandFileScraperFactory()
        when:
        def result = factory.create(Mock(Session))
        then:
        result.size() == 1
        result.first() instanceof CommandFileScraperObserver
    }

}
