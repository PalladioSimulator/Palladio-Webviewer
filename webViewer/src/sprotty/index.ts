import 'reflect-metadata'
import 'sprotty/css/sprotty.css'
import './diagramElements/elementStyles.css'
import { Container } from "inversify"
import { loadDefaultModules, LocalModelSource, TYPES } from "sprotty"
import { diagramModule } from "./diagramElements/di.config"
import { edgeModule } from "./diagramElements/edges/di.config"
import { nodeModule } from "./diagramElements/nodes/di.config"
import { portModule } from "./diagramElements/ports/di.config"
import { unbindHookModule } from "./editMode/di.config"
import { elkLayoutModule } from "sprotty-elk"
import { SGraph } from 'sprotty-protocol'

let container: Container| undefined

export function init() {
    container = new Container()
    loadDefaultModules(container)
    container.load(elkLayoutModule)
    container.load(unbindHookModule, diagramModule, nodeModule, edgeModule, portModule,)
}

export function load(content: SGraph) {
    if (!container) return
    const localModelSource = container!.get<LocalModelSource>(TYPES.ModelSource)
    localModelSource.setModel(content)

}