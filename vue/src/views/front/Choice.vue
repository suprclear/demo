
<script>
export default {
  name: "choice",
  data() {
    return {
      form: {},
      dialogFormVisible: false,
      swiper: {},
      isShowAnswer: -1,// 控制是否显示解析
      isActive: -1,
      num : 0,
      tmList: [
        {
          id: 1,
          title: '1、下列哪部著作的成书标志着中医学理论体系的形成( )',
          correct: 1,
          answer: [
            'A.《伤寒杂病论》',
            'B.《黄帝内经》',
            'C.《千金要方》',
            'D.《中藏经》'
          ],
          userAnswer: -1,
          content: "B",
        },
        {
          id: 2,
          title: '2、我国第一部针灸学专著是( )',
          correct: 2,
          answer: ['A.《针灸大成》', 'B.《铜人腧穴针灸图经》', 'C.《针灸甲乙经》', 'D.《黄帝内经》'],
          userAnswer: -1,
          content: "C",
        },
        {
          id: 3,
          title: '3、中医四大经典著作是( )',
          correct: 0,
          answer: [
            'A.《黄帝内经》、《难经》、《伤寒杂病论》、《神农本草经》',
            'B.《黄帝内经》、《伤寒论》、《类经》、《难经》',
            'C.《素问》、《灵枢》、《神农本草经》、《伤寒论》',
            'D.《黄帝内经》、《类经》、《难经》、《脉经》'
          ],
          userAnswer: -1,
          content: "A",
        },
        {
          id: 4,
          title: '4、金元四大家中，主张“阳常有余，阴常不足”，治疗以养阴清热为主的是( )',
          correct: 3,
          answer: [
            'A.刘完素',
            'B.张从正',
            'C.李东垣',
            'D.朱震亨'
          ],
          userAnswer: -1,
          content: "D",
        }
      ],
    }
  },
  methods: {

    chechan(v1, v2, index, index1) {

      if (v1.userAnswer !== -1) return // 代表已经答过了
      this.isActive = index1//选中当前选项
      this.isShowAnswer = index //选完显示答案和解析
      v1.userAnswer = index1;   //此处非常关键，已经改变了 tmList数组
      if (index1 === v1.correct) {
        this.num = this.num+25
        alert(this.num)
        this.nextto();
      }
      console.log("点击的答案" + v1, "正确答案" + `${v2}`, "第" + `${index + 1}` + "题", `点击了第${index + 1}题的第${index1 + 1}答案`);

      //判断最后一个  此判断只适用于最后一个题目的答案 和没一道题的 选项唯一   根据自己的业务判断最后一个题
      let clicklast = v1.content;
      let arrlast = this.tmList[this.tmList.length-1].content;
      if(clicklast==arrlast){
        alert("恭喜你完成答题")
      }

    },

    nextto() {
      //获取当前索引
      let thisindex = this.swiper.activeIndex;
      this.swiper.slideTo(thisindex + 1, 1000, false);
    },
    save(){
      this.request.post("/choice",this.form).then(res => {
        if (res.data) {
          this.$message.success("保存成功")
          this.dialogFormVisible = false
        }else {
          this.$message.error("保存失败")
        }
      })
    },
    handleAdd(){
      this.dialogFormVisible = true
      this.form.nickname = "中医著作"
      this.form.score = this.num
    },
  },
  mounted() {
    let that = this;
    that.swiper = new Swiper('.swiper-container', {
      initialSlide: 0, //默认显示
      autoplay:false,//等同于以下设置
      on: {
        touchStart: function () {
          // alert(this.activeIndex);//切换结束时，告诉我现在是第几个slide
        },
      },
    })
  },
  created() {

  }
}

</script>

<template>
  <div  v-cloak id='app' class="recommendPage">
    <div class="swiper-container">
      <div class="swiper-wrapper">
        <div class="swiper-slide" v-for="(item, index) in tmList" :key="index">
          <div class="box">
            <div class="qes-num"> {{ index + 1 }}/{{tmList.length}}</div>
            <p class="title">{{item.title}}</p>
            <div class="anlist">
              <ul>

                <li :class="{
						    	'success-active': item.userAnswer === subIndex,
								'error-active':item.userAnswer!==item.correct && item.userAnswer === subIndex}"
                    v-for="(sub, subIndex) in item.answer" :key="sub.id" class="lis"
                    @click="chechan(item,sub,  index,subIndex)">
                  {{ sub }}
                </li>
              </ul>
            </div>
            <div v-if="isShowAnswer===index||item.userAnswer!==-1">
              <div class="mar20">
                正确答案: <span class="redcol"> {{ item.answer[item.correct] }}</span>
              </div>
              <div class="mar20 pa20">解析: {{ item.content }}</div>
            </div>
          </div>
        </div>
        <el-button @click=handleAdd>答题完成</el-button>
      </div>
    </div>
    <el-dialog title="是否保存此次记录" :visible.sync="dialogFormVisible" width="30%">
      <el-form label-width="80px" size="small">
        <el-form-item label="答卷名">
          <el-input v-model="form.nickname" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="分数">
          <el-input v-model="form.score" autocomplete="off"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<style scoped>
* {
  padding: 0;
  margin: 0;
}
[v-cloak]{
  display: none
}
#app{
  width: 100%;
  height: 100%;
}
ul li {
  list-style: none;
}


/* swiper */
.swiper-container {
  background: #fff;

}
.swiper-container .swiper-slide {
  width: 100%;
  height: 100%;
  background: #fff;
  color: #000;
  font-size: 16px;
}

/* swiper */
.box {
  width: 94%;
  margin: 0 auto;
}

.qes-num {
  margin-left: 8px;
}

.anlist {
  margin-top: 15px;
}

.anlist ul li {
  padding: 10px 0px;
  background: #f6f6f6;
  margin: 5px;
  border-radius: 7px;
  text-indent: 12px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.anlist .success-active {
  background: #021a02ad;
  color: #fff;
  position: relative;
}

.anlist .success-active::before{
  position: absolute;
  content: "✔";
  top: 8px;
  left: 2px;
  font-size: 25px;
  color: #80e4ba;
}

.anlist .error-active {
  background: #c15a5a;
  color: #fff;
  position: relative;
}
.anlist .error-active::before{
  position: absolute;
  content: "×";
  top: 8px;
  left: 2px;
  font-size: 35px;
  color: #80e4ba;
}
.van-radio {
  margin: 10px 0px;
}

.redcol {
  color: red;
}

.mar20 {
  margin: 20px auto;
}
.pa20{
  background: #7c937014;
  padding: 10px;
  border-radius: 10px;
  font-size: 14px;
  color: #999;
  line-height: 28px;
}
</style>