<script>
import  axios from "axios";


export default {
  name: "Article",
  data() {
    return {
      article: {},
      user:localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      form: {},
      dialogFormVisible: false,
    }

  },
  created() {
    //请求分页查询数据
    this.load()
  },
  methods: {
    load(){
      const id = this.$route.query.id
      this.request.get("/article/" +id).then(res => {
        this.article = res.data
        this.handleAdd1()
      })
    },
    save(){
      this.request.post("/collect",this.form).then(res => {
        if (res.code === '200') {
          this.$message.success("收藏成功")
          this.dialogFormVisible = false
        }else {
          this.$message.error("已收藏")
        }
      })
    },
    save1(){
      this.request.post("/record",this.form).then(res => {
        if (res.code === '200') {

          this.dialogFormVisible = false
        }else {
          this.$message.error("已收藏")
        }
      })
    },
    handleAdd(){
      this.dialogFormVisible = true
      this.form.name = this.article.name
      this.form.content = this.article.content
      this.form.user = this.article.user
    },
    handleAdd1(){
      this.form.name = this.article.name
      this.form.content = '/front/articleDetail?id='+this.article.id
      this.form.user = this.article.user
      this.save1()
    },
    xia(){
      this.$router.push('/front/articleDetail?id=' + (this.article.id + 1))
      this.$router.go(0)
    },
    shang(){
      this.$router.push('/front/articleDetail?id=' + (this.article.id - 1))
      this.$router.go(0)
    },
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
  <div style="color: #666">
    <div style="margin: 20px 0;">
      <div class="pd-10" style="font-size: 20px;color: #42b983; cursor: pointer">{{article.name}}</div>
      <div style="font-size: 12px; margin-top: 10px">
        <i class="el-icon-user-solid"></i> <span>{{article.user}}</span>
        <i class="el-icon-time" style="padding-left: 10px"></i> <span>{{article.time}}</span>
      </div>
      <el-button v-if="article.id <= 56" type="primary" @click="handleAdd">收藏<i class="el-icon-circle-plus-outline"></i></el-button>
      <div v-if="57 <article.id && article.id <= 60" class="pd-10" style="font-size: 20px;color: #3f3fe3; cursor: pointer" @click="shang">{{article.name}}上一章</div>
      <div v-if="57 <=article.id && article.id < 60"class="pd-10" style="font-size: 20px;color: #fac436; cursor: pointer" @click="xia">{{article.name}}下一章</div>
  </div>

    <el-dialog title="是否收藏" :visible.sync="dialogFormVisible" width="30%">
      <el-form label-width="80px" size="small">

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">确 定</el-button>
      </div>
    </el-dialog>

    <div>
    <mavon-editor
        class="md"
        :value="article.content"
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