<script>
export default {
  name: "Restudy",
  data(){
    return {
      imgs:[
          'http://localhost:9090/file/d8bc507da6b24824b5375ce18e2220ea.jpg',
          'http://localhost:9090/file/a5050a468d3848e0af0000b259b9c038.jpg',
          'http://localhost:9090/file/e37768fc0fb9481d94ac120527b64710.jpg'
      ],
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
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
  }
}
</script>

<template>
  <div >

    <div style="display: flex; height: 60px; line-height: 60px; border-bottom: 1px solid #ccc">
      <div style="width: 300px;display: flex;padding-left: 30px;">

        <div style="flex: 1">中医学习模块</div>
      </div>
      <div style="flex: 1">
        <!--      导航菜单-->
        <el-menu :default-active="'1'" class="el-menu-demo" mode="horizontal" router>
          <el-menu-item index="2">行业新闻</el-menu-item>
          <el-menu-item index="3">学术专著</el-menu-item>
          <el-menu-item index="4">中医百家讲堂</el-menu-item>
          <el-menu-item index="5">名医名院</el-menu-item>
          <el-menu-item index="6">中医药博物馆</el-menu-item>
          <el-menu-item index="/front/home">返回首页</el-menu-item>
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
              <span style="text-decoration: none; color: #FC466B" @click="logout">退出</span>
            </el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </div>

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

    <div style="margin: 10px 0">
      <el-carousel height="450px" :interval="5000">
        <el-carousel-item v-for="item in imgs" :key="item">
          <img :src="item" alt="" style="width: 100%">
        </el-carousel-item>
      </el-carousel>
    </div>

    <div style="margin: 10px 0">
      <el-row :gutter="5" >
        <el-col :span="6" v-for="item in files" :key="item.id" v-if="item.enable === true && item.isDelete === false" style="margin-bottom: 10px">
          <el-card>
            <img :src="item.url" alt="" style="width: 100%">
            <div style="=padding: 10px 0">
              <span style="color: #666; padding: 10px">{{ item.name }}</span>
              <div style="padding: 10px"><el-button type="primary">查看</el-button></div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<style>


</style>