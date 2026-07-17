import { createApp } from 'vue'
import App from './App.vue'
import './assets/page.css'
import './assets/theme.css'
import { TabManager } from './TabManager';
import { RepositoryTransformer, type RepositoryFileContent } from './sprotty/transformer/Repository';
import { AllocationTransformer, type AllocationFileContent } from './sprotty/transformer/Allocation';
import { AssemblyTransformer, type AssemblyFileContent } from './sprotty/transformer/Assembly';
import { ResourceEnvironmentTransformer, type ResourceEnvironmentFileContent } from './sprotty/transformer/ResourceEnvironment';
import { UsageModelTransformer, type UsageModelFileContent } from './sprotty/transformer/UsageModel';

const url = window.location.href

fetch(url + 'allocation.json').then((response) => 
  response.json().then((json) => {
    new AllocationTransformer().transform(json as AllocationFileContent).then((graph) => {
      TabManager.getInstance().addTab(
        'Allocation',
        graph,
        false,
        false
      )
    })
  })
)

fetch(url + 'system.json').then((response) => 
  response.json().then((json) => {
    new AssemblyTransformer().transform(json as AssemblyFileContent).then((graph) => {
      TabManager.getInstance().addTab(
        'System',
        graph,
        false,
        false
      )
    })
  })
)

fetch(url + 'repository.json').then((response) => 
  response.json().then((json) => {
    new RepositoryTransformer().transform(json as RepositoryFileContent).then((graph) => {
      TabManager.getInstance().addTab(
        'Repository',
        graph,
        false,
        false
      )
    })
  })
)

fetch(url + 'resourceEnvironment.json').then((response) => 
  response.json().then((json) => {
    new ResourceEnvironmentTransformer().transform(json as ResourceEnvironmentFileContent).then((graph) => {
      TabManager.getInstance().addTab(
        'Resource Environment',
        graph,
        false,
        false
      )
    })
  })
)

fetch(url + 'usageModel.json').then((response) => 
  response.json().then((json) => {
    new UsageModelTransformer().transform(json as UsageModelFileContent).then((graph) => {
      TabManager.getInstance().addTab(
        'Usage Model',
        graph,
        false,
        false
      )
    })
  })
)

const app = createApp(App)
app.mount('#app')