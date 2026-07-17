<template>
  <div id="main" :style="{ cursor: hasSelectedUncertainty ? 'cell' : 'default' }">
    <div id="diagram-tab-manager">
      <DiagramTabDisplay />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import DiagramTabDisplay from './components/DiagramTabDisplay.vue';

const hasSelectedUncertainty = ref(false)

</script>

<style scoped>
#main {
  display: flex;
  flex-direction: row;
  background-color: var(--color-background);
  height: 100vh;
  max-width: 100vw;
  width: 100vw;
  overflow: hidden;
}

#diagram-tab-manager {
  height: 100%;
  flex-grow: 1;
  min-width: 0;
}

#sidebar-holder {
  width: 300px;
  min-width: 300px;
  height: 100%;
}
</style>