<script>
import axios from "axios";

export default {
  name: "Front",
  data(){
    return {
      dialogFormVisible: false,
      centerDialogVisible: false,
      form:{},
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
    }
  },
  created() {

  },
  methods:{
    logout(){
      this.$router.push("/login")
      localStorage.removeItem("user")
      this.$message.success("退出成功")
    },
    save(){
      this.request.post("/advice",this.form).then(res => {
        if (res.data) {
          this.$message.success("保存成功")
          this.dialogFormVisible = false
        }else {
          this.$message.error("保存失败")
        }
      })
    },
    handleAdd(){
      this.centerDialogVisible = true
      this.form = {}
    },
    //绑定@imgAdd event
    imgAdd(pos,$file){
      let $vm = this.$refs.md
      //第一步，将图片上传到服务器
      const formData = new FormData();
      formData.append('file',$file);
      axios({
        url: 'http://localhost:9090/file/upload',
        method: 'post',
        data: formData,
        headers:{ 'Content-Type' : 'multipart/form-data' },
      }).then((res) => {
        //第二步，将返回的url替换到文本原位置！[...](./0) -> ![...](url)
        $vm.$img2Url(pos,res.data)
      })
    },
  }
}

</script>

<template>
<div>

  <div style="display: flex; height: 60px; line-height: 60px; border-bottom: 1px solid #ccc">
    <div style="width: 300px;display: flex;padding-left: 30px;">
      <div style="width: 60px">
        <a href="/front/home" target="_self" style="margin-top: 10px">
          <img src="https://pic4.zhimg.com/v2-99411d4eefc3db6ffa27b63207f12005_r.jpg" alt="" style="width: 50px;height:50px;border-radius: 25px">
        </a>
      </div>
      <div style="flex: 1">欢迎来到中医学习平台</div>
    </div>
    <div style="flex: 1">
<!--      导航菜单-->
      <el-menu :default-active="'1'" class="el-menu-demo" mode="horizontal" router>
        <el-submenu index="1">
          <template slot="title">功能栏</template>
          <el-menu-item index="1-1">发展历史</el-menu-item>
          <el-menu-item index="1-2">医学理论</el-menu-item>
          <el-menu-item index="1-3">医学分类</el-menu-item>
          <el-menu-item index="1-4">四大经典</el-menu-item>
          <el-menu-item index="1-5">治疗手段</el-menu-item>
          <el-menu-item index="1-6">医学名医</el-menu-item>
          <el-submenu index="1-7">
            <template slot="title">更多</template>
            <el-menu-item index="1-7-1">选项1</el-menu-item>
            <el-menu-item index="1-7-2">选项2</el-menu-item>
            <el-menu-item index="1-7-3">选项3</el-menu-item>
          </el-submenu>
        </el-submenu>
        <el-menu-item index="/front/text">中医药学习</el-menu-item>
        <el-menu-item index="3">中医分类</el-menu-item>
        <el-menu-item index="/front/article">健康科普知识</el-menu-item>
      </el-menu>

    </div>
    <div style="width: 200px"></div>
    <div v-if="!user.username" style="text-align: right; padding-right: 30px">
      <el-button @click="$router.push('/login')">登录</el-button>
      <el-button @click="$router.push('/register')">注册</el-button>
    </div>
    <div v-else>
      <el-dropdown style="width: 120px; cursor: pointer">
        <div style="display: inline-block">
          <img :src="user.avatarUrl" alt=""
               style="width: 30px; height: 30px; border-radius: 50%; position: relative; top: 10px; right: 5px">
          <span>{{ user.nickname }}</span><i class="el-icon-arrow-down" style="margin-left: 5px"></i>
        </div>
        <el-dropdown-menu slot="dropdown" style="width: 100px; text-align: center">
          <el-dropdown-item style="font-size: 14px; padding: 5px 0">
            <router-link to="/front/person" style="text-decoration: none; color: #242424">个人信息</router-link>
          </el-dropdown-item>
          <el-dropdown-item style="font-size: 14px; padding: 5px 0">
            <router-link to="/front/password" style="text-decoration: none; color: #E6A23C">修改密码</router-link>
          </el-dropdown-item>
          <el-dropdown-item style="font-size: 14px; padding: 5px 0">
            <router-link to="/front/record" style="text-decoration: none; color: #E6A23C">学习记录</router-link>
          </el-dropdown-item>
          <el-dropdown-item style="font-size: 14px; padding: 5px 0">
            <router-link to="/front/collect" style="text-decoration: none; color: #E6A23C">收藏夹</router-link>
          </el-dropdown-item>
          <el-dropdown-item style="font-size: 14px; padding: 5px 0">
            <span style="text-decoration: none; color: #FC466B" @click="handleAdd">退出</span>
          </el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </div>

  <el-dialog title="是否对平台进行评价" :visible.sync="centerDialogVisible" width="20%">
    <div slot="footer" class="dialog-footer">
      <el-button @click="logout">取 消</el-button>
      <el-button type="primary" @click="dialogFormVisible = true;centerDialogVisible = false">是</el-button>
    </div>
  </el-dialog>

  <el-dialog title="建议详细" :visible.sync="dialogFormVisible" width="60%">
    <el-form label-width="80px" size="small">
      <el-form-item label="建议标题">
        <el-input v-model="form.name" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="建议内容">
        <mavon-editor ref="md" v-model="form.content" :ishljs="true" @imgAdd="imgAdd"></mavon-editor>
      </el-form-item>
      <el-form-item label="评分">
        <el-input v-model="form.score" autocomplete="off"></el-input>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button @click="dialogFormVisible = false">取 消</el-button>
      <el-button type="primary" @click="save">已反馈</el-button>
    </div>
  </el-dialog>

  <div style="width: 1200px;margin: 0 auto" >
    <router-view />
  </div>
</div>
</template>

<style>
 a{
  text-decoration:none;
  color: #FC466B;
}
</style>