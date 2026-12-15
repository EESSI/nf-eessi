package eessi.plugin

import nextflow.Session
import nextflow.processor.TaskConfig
import nextflow.processor.TaskHandler
import nextflow.processor.TaskRun
import nextflow.trace.TraceRecord
import spock.lang.Specification

class EessiObserverTest extends Specification {

    def 'should create the observer instance when enabled or by default' () {
        given:
        def factory = new EessiFactory()

        when:
        def result = factory.create(Mock(Session))

        then:
        result.size() == 1
        result.first() instanceof EessiObserver
    }

    def 'should return empty list when explicitly disabled' () {
        given:
        def factory = new EessiFactory()
        def session = Mock(Session) {
            getConfig() >> [eessi: [enabled: false]]
        }

        when:
        def result = factory.create(session)

        then:
        result.isEmpty()
    }

    def 'should inject default eessi init script in beforeScript' () {
        given:
        def session = Mock(Session)
        def observer = new EessiObserver(session)
        def taskConfig = new TaskConfig()
        def taskRun = Mock(TaskRun) {
            getConfig() >> taskConfig
        }
        def taskHandler = Mock(TaskHandler) {
            getTask() >> taskRun
        }

        when:
        observer.onProcessPending(taskHandler, Mock(TraceRecord))

        then:
        taskConfig.getBeforeScript().contains('/cvmfs/software.eessi.io/versions/2023.06/init/lmod/bash')
        taskConfig.getBeforeScript().contains('export EESSI_SILENT=1')
    }

    def 'should inject configured eessi version and preserve existing beforeScript' () {
        given:
        def session = Mock(Session) {
            getConfig() >> [eessi: [version: '2025.06']]
        }
        def observer = new EessiObserver(session)
        def taskConfig = new TaskConfig()
        taskConfig.put('beforeScript', 'echo "existing script"')
        def taskRun = Mock(TaskRun) {
            getConfig() >> taskConfig
        }
        def taskHandler = Mock(TaskHandler) {
            getTask() >> taskRun
        }

        when:
        observer.onProcessPending(taskHandler, Mock(TraceRecord))

        then:
        def beforeScript = taskConfig.getBeforeScript()
        beforeScript.contains('/cvmfs/software.eessi.io/versions/2025.06/init/lmod/bash')
        beforeScript.endsWith('echo "existing script"')
    }
}
