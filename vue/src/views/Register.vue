<script>
import user from "@/views/User.vue";

export default {
  name: "Register",
  data(){
    return{
      user:{},
      rules: {
        role:[
          {required: true, message: '请选择角色', trigger: 'blur'},
        ],
        username: [
          {required: true, message: '请输入用户名', trigger: 'blur'},
          {min: 3, max: 10, message: '长度在 3 到 10 个字符', trigger: 'blur'}
        ],
        password: [
          {required: true, message: '请输入密码', trigger: 'blur'},
          {min: 1, max: 20, message: '长度在 1 到 20 个字符', trigger: 'blur'}
        ],
        confirmPassword: [
          {required: true, message: '请输入密码', trigger: 'blur'},
          {min: 1, max: 20, message: '长度在 1 到 20 个字符', trigger: 'blur'}
        ],
        nickname: [
          {required: true, message: '请输入昵称', trigger: 'blur'},
          {min: 1, max: 20, message: '长度在 2 到 10 个字符', trigger: 'blur'}
        ],
        address: [
          {required: true, message: '请输入地址', trigger: 'blur'},
          {min: 1, max: 20, message: '长度在 10 到 20 个字符', trigger: 'blur'}
        ],
        study: [
          {required: true, message: '请选择学习方向', trigger: 'blur'},
        ]
      },
      options: [{
        value: 'ROLE_ADMIN',
        label: '管理员'
      }, {
        value: 'ROLE_USER',
        label: '普通用户'
      }],

      study: [{
        value: '中医药',
        label: '中医药'
      },{
        value: '内',
        label: '中医分类(内)'
      },{
        value: '外',
        label: '中医分类(外)'
      },{
        value: '儿',
        label: '中医分类(儿)'
      },{
        value: '妇',
        label: '中医分类(妇)'
      },{
        value: '针灸',
        label: '中医分类(针灸)'
      },{
        value: '五官',
        label: '中医分类(五官)'
      },{
        value: '骨伤',
        label: '中医分类(骨伤)'
      },{
        value: '健康科普知识',
        label: '健康科普知识'
      },],
      value: ''
    }
  },
  methods:{
    register(){
      this.$refs['userForm'].validate((valid) => {
        if (valid) { //表单校验合法
          if(this.user.password !== this.user.confirmPassword){
            this.$message.error("两次输入的密码不一致")
            return false
          }
          this.request.post("/user/register",this.user).then(res => {
            if(res.code === '200'){
              this.$message.success("注册成功")
            }else{
              this.$message.error(res.msg)
            }
          })
        }
      });

    }
  }
}
</script>

<template>
  <div class="wrapper">
    <div style="margin: 200px auto; background-color: #fff; width: 350px; padding: 20px; border-radius: 10px">
      <div style="margin: 20px 0; text-align: center; font-size: 24px"><b>注 册</b></div>
      <el-form :model="user" :rules="rules" ref="userForm">
        <el-form-item prop="role">
          <el-select clearable v-model="user.role" placeholder="请选择角色" style="width: 100%">
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="username">
          <el-input placeholder="请输入账号" size="medium" style="margin: 10px 0" prefix-icon="el-icon-user" v-model="user.username"></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input placeholder="请输入密码" size="medium" style="margin: 10px 0" prefix-icon="el-icon-lock" show-password v-model="user.password"></el-input>
        </el-form-item>
        <el-form-item prop="confirmPassword">
          <el-input placeholder="请确认密码" size="medium" style="margin: 10px 0" prefix-icon="el-icon-lock" show-password v-model="user.confirmPassword"></el-input>
        </el-form-item>
        <el-form-item prop="nickname">
          <el-input placeholder="请输入昵称" size="medium" style="margin: 10px 0" prefix-icon="el-icon-lock" v-model="user.nickname"></el-input>
        </el-form-item>
        <div v-if="user.role === 'ROLE_ADMIN'">
          <el-form-item prop="address">
            <el-input placeholder="请输入地址" size="medium" style="margin: 10px 0" prefix-icon="el-icon-lock" v-model="user.address"></el-input>
          </el-form-item>
        </div>
        <div v-if="user.role === 'ROLE_USER'">
          <el-form-item prop="study">
            <el-select clearable v-model="user.study" placeholder="请选择学习方向" style="width: 100%">
              <el-option v-for="item in study" :key="item.value" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </el-form-item>
        </div>

        <el-form-item style="margin: 10px 0; text-align: right">
          <el-button type="primary" size="small" autocomplete="off" @click="register">确定</el-button>
          <el-button type="warning" size="small" autocomplete="off" @click="$router.push('/login')">返回登录</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<style>
.wrapper{
  height: 100vh;
  background-image: linear-gradient(to bottom right, #FC466B, #3F5EFB);
  overflow: hidden;
}

</style>