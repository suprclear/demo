<script>
import  axios from "axios";


export default {
  name: "Collect",
  data() {
    return {
      collect: {},
      user:localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
    }
  },
  created() {
    //请求分页查询数据
    this.load()
  },
  methods: {
    load(){
      const id = this.$route.query.id
      this.request.get("/collect/" +id).then(res => {
        this.collect = res.data
      })
    },
  }
}
</script>

<template>
  <div style="color: #666">
    <div style="margin: 20px 0;">
      <div class="pd-10" style="font-size: 20px;color: #42b983; cursor: pointer">{{collect.name}}</div>
      <div style="font-size: 12px; margin-top: 10px">
        <i class="el-icon-user-solid"></i> <span>{{collect.user}}</span>
        <i class="el-icon-time" style="padding-left: 10px"></i> <span>{{collect.time}}</span>
      </div>
    </div>

    <div>
      <mavon-editor
          class="md"
          :value="collect.content"
          :subfield="false"
          :defaultOpen="'preview'"
          :toolbarsFlag="false"
          :editable="false"
          :scrollStyle="true"
          :ishljs="true"
      />
    </div>

  </div>
</template>

<style>
.headerBg{
  background: #eee!important;
}
</style>