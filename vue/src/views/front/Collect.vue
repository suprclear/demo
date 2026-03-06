<script>
import  axios from "axios";


export default {
  name: "Collect",
  data() {
    return {
      tableData: [],
      total: 0,
      pageNum: 1,
      pageSize: 10,
      name: "",
      username:"",
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      form: {},
      dialogFormVisible: false,
      menuDialogVis: false,
      multipleSelection:[],
      headerBg:'headerBg',
      menuData: [],
      props:{
        label:'name',
      },
      expends:[],
      checks:[],
      roleId: 0,
      content:'',
      viewDialogVis:false
    }
  },

  methods: {
    load(){
      this.request.get("/collect/page",{
        params:{
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name,
          username: this.username
        }
      }).then(res => {
        this.tableData = res.data.records
        this.total = res.data.total
      })

      // fetch("http://localhost:9090/user/page?pageNum="+this.pageNum+"&pageSize=" + this.pageSize + "&username=" + this.username).then(res => res.json()).then(res =>{
      //   console.log(res)
      //   this.tableData = res.data
      //   this.total = res.total
      // })
    },
    save(){
      this.request.post("/collect",this.form).then(res => {
        if (res.data) {
          this.$message.success("保存成功")
          this.dialogFormVisible = false
          this.load()
        }else {
          this.$message.error("保存失败")
        }
      })
    },
    handleAdd(){
      this.dialogFormVisible = true
      this.form = {}
    },
    handleEdit(row){
      this.form = Object.assign({},row)//将row拷贝到空对象，防止前端数据改变
      this.dialogFormVisible = true
    },
    del(id){
      this.request.delete("/collect/" + id).then(res => {
        if (res.data) {
          this.$message.success("删除成功")
          this.load()
        }else {
          this.$message.error("删除失败")
        }
      })
    },
    handleSelectionChange(val){
      console.log(val)
      this.multipleSelection = val
    },
    delBatch(){
      let ids = this.multipleSelection.map(v => v.id) //[{},{},{}] => [1,2,3]
      this.request.post("/collect/del/batch", ids).then(res => {
        if (res.data) {
          this.$message.success("批量删除成功")
          this.load()
        }else {
          this.$message.error("批量删除失败")
        }
      })
    },
    reset(){
      this.name = ""
      this.load();
    },
    handleSizeChange(pageSize){
      console.log(pageSize)
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      console.log(pageNum)
      this.pageNum = pageNum
      this.load()
    },
  }
}
</script>

<template>
  <div>


    <div style="margin: 10px 0">
      <h1>收藏夹</h1>
      <el-input style="width: 200px" placeholder="请输入名称" suffix-icon="el-icon-search" v-model="name"></el-input>
      <el-input style="width: 200px;display:none;" placeholder="请输入名称" suffix-icon="el-icon-search" v-model="username=user.nickname"></el-input>
      <el-button class="ml-5" type="primary" @click="load">搜索</el-button>
      <el-button type="warning" @click="reset">重置</el-button>
    </div>

    <div style="margin: 10px 0">
      <div style="padding: 10px 0; border-bottom: 1px dashed #ccc" v-for="item in tableData"  :key="item.id">
        <div class="pd-10" style="font-size: 20px;color: #42b983; cursor: pointer" @click="$router.push('/front/collectDetail?id=' + item.id)">{{item.name}}</div>
        <div style="font-size: 12px; margin-top: 10px">
          <i class="el-icon-user-solid"></i>发布人：<span>{{item.user}}</span>
          <i class="el-icon-time" style="padding-left: 10px"></i>发布时间：<span>{{item.time}}</span>
        </div>
        <el-button type="danger" @click="del(item.id)">删除 <i class="el-icon-remove-outline"></i></el-button>
      </div>
    </div>

    <div style="padding: 10px 0">
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-sizes="[2, 5, 10, 20]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
      </el-pagination>
    </div>

    <el-dialog title="文章信息" :visible.sync="viewDialogVis" width="60%">
      <el-card>
        <div>
          <mavon-editor
              class="md"
              :value="content"
              :subfield="false"
              :defaultOpen="'preview'"
              :toolbarsFlag="false"
              :editable="false"
              :scrollStyle="true"
              :ishljs="true"
          />
        </div>
      </el-card>
    </el-dialog>


  </div>
</template>

<style>
.headerBg{
  background: #eee!important;
}
</style>