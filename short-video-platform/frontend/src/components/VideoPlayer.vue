<template>
  <div class="player glass-panel">
    <video
      ref="videoRef"
      class="video-core"
      :src="src"
      :poster="poster"
      controls
      playsinline
      preload="metadata"
      @play="handlePlay"
    />
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  src: String,
  poster: String
})

const emit = defineEmits(['played'])
const videoRef = ref()
let played = false

const handlePlay = () => {
  if (!played) {
    emit('played')
    played = true
  }
}
</script>

<style scoped>
.player {
  overflow: hidden;
  padding: 14px;
}

.video-core {
  width: 100%;
  border-radius: 18px;
  background: #000;
  max-height: 72vh;
}
</style>
