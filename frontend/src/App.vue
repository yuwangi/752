<template>
  <div id="app">
    <Navbar v-if="!$route.meta.hideNavbar" />
    <transition name="fade" mode="out-in">
      <router-view class="main-content" />
    </transition>
  </div>
</template>

<script>
import Navbar from './components/Navbar.vue'

export default {
  components: { Navbar }
}
</script>

<style>
.main-content {
  padding: 20px 20px 40px;
  max-width: 1200px;
  margin: 0 auto;
  min-height: calc(100vh - 100px);
}
.fade-enter-active, .fade-leave-active {
  transition: opacity 0.3s;
}
.fade-enter, .fade-leave-to {
  opacity: 0;
}
</style>
