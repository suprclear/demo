<script>
export default {
  name: "FrontHome",
  data(){
    return {
      files:[]
    }
  },
  created() {
    this.request.get("/file/front/all").then(res => {
      console.log(res.data)
      this.files = res.data.filter(v => v.type === 'png' || v.type === 'jpg' || v.type === 'webp')
    })
  },
  methods:{}
}
</script>

<template>
  <div >
    <div style="margin: 15px;">
      <el-input placeholder="请输入内容"  class="input-with-select">
        <el-select  slot="prepend" placeholder="请选择">
          <el-option label="选项1" value="1"></el-option>
          <el-option label="选项2" value="2"></el-option>
          <el-option label="选项3" value="3"></el-option>
        </el-select>
        <el-button slot="append" icon="el-icon-search"></el-button>
      </el-input>
    </div>

    <div class="game-video">
      <div class="bg-anchor lt"></div>
      <div class="bg-anchor rt"></div>
      <div class="bg-anchor lb"></div>
      <div class="bg-anchor rb"></div>
      <div>
        <iframe width="1200" height="675" src="//player.bilibili.com/player.html?aid=65111718&amp;
			page=1"  border="0" framespacing="0" allowfullscreen="true">
        </iframe>
      </div>
    </div>


    <div style="margin: 10px 0">
      <el-row :gutter="5" >
        <el-col :span="6" v-for="item in files" :key="item.id" v-if="item.enable === true && item.isDelete === false" style="margin-bottom: 10px">
          <el-card>
            <img :src="item.url" alt="" style="width: 100%">
            <div style="=padding: 10px 0">
              <span style="color: #666; padding: 10px">{{ item.name }}</span>
              <div style="padding: 10px"><el-button type="primary" @click="$router.push('/front/articleDetail?id=' + item.id)">查看</el-button></div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<style>


</style>