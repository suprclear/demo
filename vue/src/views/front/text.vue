<template>
  <el-container>
    <el-carousel :interval="5000" arrow="always">
      <el-carousel-item v-for="item in imgs" :key="item">
        <img :src="item" alt="" style="width: 100%">
      </el-carousel-item>
    </el-carousel>
    <el-main>
      <el-row :gutter="20">
        <el-col :span="4"><div class="grid-content bg-purple" style="font-size: 20px;font-weight: bolder">中医百家讲堂</div></el-col>
        <el-col :span="16"><div class="grid-content bg-purple"></div></el-col>
        <el-col :span="4"><div class="grid-content bg-purple">查看更多<i class="el-icon-more-outline"></i></div></el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card><a class="grid-content bg-purple" href="https://www.zhiyuanzhongyi.com/videodetails?id=2" target="_blank"><img src="https://cdn.zhiyuanzhongyi.com/video/covers_img/20230216/1d2dab9f08d251c260b213d69260207af169e0b5_640.webp" style="width: 100%">
          <p>中医基础理论-潘毅-广州中医药大学-121讲全-有字幕</p>
        </a></el-card></el-col>
        <el-col :span="6">
          <el-card><a class="grid-content bg-purple" href="https://www.zhiyuanzhongyi.com/videodetails?id=5" target="_blank"><img src="https://cdn.zhiyuanzhongyi.com/video/covers_img/20230216/b4291e330c8b02cca68322dbd9fe3031fc09772c_640.webp" style="width: 100%">
          <p>中医诊断学-李灿东-福建中医药大学</p>
          </a></el-card></el-col>
        <el-col :span="6">
          <el-card><a class="grid-content bg-purple" href="https://www.zhiyuanzhongyi.com/videodetails?id=6" target="_blank"><img src="https://cdn.zhiyuanzhongyi.com/video/covers_img/20230216/16c93f7711624c42af9522dea101dfb5c01f4a03_640.webp" style="width: 100%">
          <p>郝万山精讲伤寒论·实战版2021 55期全 新版</p>
          </a></el-card></el-col>
        <el-col :span="6">
          <el-card><a class="grid-content bg-purple" href="https://www.zhiyuanzhongyi.com/videodetails?id=13" target="_blank"><img src="https://cdn.zhiyuanzhongyi.com/video/covers_img/20230216/2c480e0a1c8312bfcc50320a867f11a17e6c8ec8_640.webp" style="width: 100%">
          <p>中药学-张廷模-成都中医药大学-79讲全-有字幕</p>
          </a></el-card></el-col>
      </el-row>
      <div style="background: url('https://zhiyuanzhongyi.obs.cn-east-3.myhuaweicloud.com/web/ic_background.webp')">
      <el-row :gutter="20">
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple" style="font-size: 20px;font-weight: bolder">学术专著</div></el-col>
        <el-col :span="16"><div class="grid-content bg-purple"></div></el-col>
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple">查看更多<i class="el-icon-more-outline"></i></div></el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="6"><div @click="$router.push('/front/articleDetail?id=57')"><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/0502ecaf76978c032dc4362d5a47335a136a959d_640.webp" style="width: 110px;position: absolute;top: 5px;left: 10px"><div style="position: absolute;top: 50px;left: 125px"><p>书名：伤寒论</p><p>作者：张仲景</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/42816fec633c4f699d898edf5f1f779bb5c0f699_640.webp" style="width: 110px;position: absolute;top: 5px;left: 305px"><div style="position: absolute;top: 50px;left: 420px"><p>书名：金匮要略</p><p>作者：张仲景</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/f9a649ee78ed9ce17d2d8a68a1e1d5566e43ffb8_640.webp" style="width: 110px;position: absolute;top: 5px;left: 600px"><div style="position: absolute;top: 50px;left: 720px"><p>书名：黄帝内经素问</p><p>作者：佚名</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/4f46119a7c08b78632b93d8512f0b312fdb54326_640.webp" style="width: 110px;position: absolute;top: 5px;left: 895px"><div style="position: absolute;top: 50px;left: 1010px"><p>书名：黄帝内经灵枢</p><p>作者：佚名</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/6b5bb2470caca292c4af05212f99029402c3f503_640.webp" style="width: 110px;position: absolute;top: 185px;left: 10px"><div style="position: absolute;top: 250px;left: 125px"><p>书名：神农本草经</p><p>作者：佚名</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/4966338eac9d3042b5581becbd989e5a6d069c58_640.webp" style="width: 110px;position: absolute;top: 185px;left: 305px"><div style="position: absolute;top: 250px;left: 420px"><p>书名：温病条辨</p><p>作者：吴瑭</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/11_640.webp" style="width: 110px;position: absolute;top: 185px;left: 600px"><div style="position: absolute;top: 250px;left: 720px"><p>书名：读素问钞</p><p>作者：滑寿</p></div></div></el-col>
        <el-col :span="6"><div><img src="https://www.zhiyuanzhongyi.com/_nuxt/img/ic_book_container_unselect.4c44e91.webp" style="width: 100%;position: relative">
          <img src="https://cdn.zhiyuanzhongyi.com/book/covers_img/20230302/12_640.webp" style="width: 110px;position: absolute;top: 185px;left: 895px"><div style="position: absolute;top: 250px;left: 1010px"><p>书名：古本难经阐注</p><p>作者：丁锦</p></div></div></el-col>
      </el-row>
      </div>
      <el-row :gutter="20">
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple" style="font-size: 20px;font-weight: bolder">中医药博物馆</div></el-col>
        <el-col :span="16"><div class="grid-content bg-purple"></div></el-col>
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple">查看更多<i class="el-icon-more-outline"></i></div></el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="4"><el-card><div class="grid-content bg-purple" @click="$router.push('/front/articleDetail?id=61')"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/43b93f2720f10141a4331743f179812f552032f0145956416.jpg" style="width: 100%;height: 187px;position: relative">甘草</div></el-card></el-col>
        <el-col :span="4"><el-card><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/479eee5aa6e52d48066d05b56ef61a51a62c60c3145957481.jpg" style="width: 100%;height: 187px;position: relative">人参</div></el-card></el-col>
        <el-col :span="4"><el-card><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/19c7840d93d71e16055e9cadfbb2fddfe5089825145958740.jpg" style="width: 100%;height: 187px;position: relative">三棱</div></el-card></el-col>
        <el-col :span="4"><el-card><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/42062ee1cb2504a13f0fc619c5b69eb5801bf354145959658.jpg" style="width: 100%;height: 187px;position: relative">千年健</div></el-card></el-col>
        <el-col :span="4"><el-card><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/8346e942d74877224c38e58499f394b9c241999a150003801.jpg" style="width: 100%;height: 187px;position: relative">天花粉</div></el-card></el-col>
        <el-col :span="4"><el-card><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/ed052646fff3bdee4bb97c61e1f8767572750c3e150004899.jpg" style="width: 100%;height: 187px;position: relative">天南星</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/932f2d0ea4b8a7c311c44b2683fddd3276587455150006978.jpg" style="width: 100%;height: 187px;position: relative">巴戟天</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/9dd02d181a6950663a699af56a98a6eda0cbe192150006503.jpg" style="width: 100%;height: 187px;position: relative">升麻</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/caf16ca3ba6c4b71b89fc0ca2e5c0d67e98eedee150007559.jpg" style="width: 100%;height: 187px;position: relative">三七</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/997859609508bb26bb36c386a219e68813d33faf150008531.jpg" style="width: 100%;height: 187px;position: relative">土茯苓</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/d19b540d1ea99146ef7d673bdb2fe14bce639aac150009109.jpg" style="width: 100%;height: 187px;position: relative">山豆根</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/c1d2ed1a7a4dea976fd971bffc87811fec48a747150010451.jpg" style="width: 100%;height: 187px;position: relative">山药</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/112b46273ea520942c660540b6cbe8aec69b413b150011498.jpg" style="width: 100%;height: 187px;position: relative">川贝母</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/cbc5a836e6622c14df43745924edff6b962f0181150012480.jpg" style="width: 100%;height: 187px;position: relative">川芎</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/2ec5d08586f14f68cb639f692ff9a78ce79b7eed150013980.jpg" style="width: 100%;height: 187px;position: relative">丹参</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/256fc2c6af3c2def77cd918d25c8521e388ceb7f150014307.jpg" style="width: 100%;height: 187px;position: relative">天麻</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/16f2229fcfe8bdb4fe12fee56e857c525f808e73150015131.jpg" style="width: 100%;height: 187px;position: relative">大黄</div></el-card></el-col>
        <el-col :span="4"><el-card style="margin-top: 5px"><div class="grid-content bg-purple"><img src="https://cdn.zhiyuanzhongyi.com/img/watermark/fea2cc307111bce615a722018ec305bc5b0a6715150015585.jpg" style="width: 100%;height: 187px;position: relative">木香</div></el-card></el-col>
      </el-row>
      <div style="background: url('https://zhiyuanzhongyi.obs.cn-east-3.myhuaweicloud.com/web/ic_background.webp')">
        <el-row :gutter="20">
          <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple" style="font-size: 20px;font-weight: bolder">名医名院</div></el-col>
          <el-col :span="16"><div class="grid-content bg-purple"></div></el-col>
          <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple">查看更多<i class="el-icon-more-outline"></i></div></el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8"><div class="grid-content bg-purple" @click="$router.push('/front/articleDetail?id=62')"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220122/1-220122151405R5.png"><p>张仲景 （医圣）</p><p>张仲景 （东汉末年著名医学家）古代伟大的医学家。他的医学著作《伤寒杂病论》对后世医学发展起了巨大的作用。张仲景也因对医学的杰出贡献被后人称为“医圣”</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220122/1-220122145033920.png"><p>孙思邈（药王）</p><p>孙思邈（公元约581年～682年）为唐代著名道士，医药学家。孙思邈在其所著的《大医精诚 》一书中写道：“凡大医治病，必当安神定志，无欲无求，先发大慈恻...</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220122/1-22012214410bD.png"><p>李时珍（药圣）</p><p>李时珍 （明代医药学家）湖北蕲州（今湖北省蕲春县蕲州镇）人《奇经八脉考》《濒湖脉学》与“医圣”万密斋齐名，古有“万密斋的方，李时珍的药”之说。</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20221109/1-2211091A402Y0.jpg"><p>王清任（清代名医</p><p>王清任（1768～1831）又名全任，字勋臣。清代直隶省（今河北省）玉田县人。他曾做过武库生，后至北京行医，是嘉庆至道光年间的名医。为人刚直磊落，凡事主...</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220122/1-220122150932T8.png"><p>华佗</p><p>华佗（外科鼻祖）魏有华佗，设立疮科，剔骨疗疾，神效良多”。可见，后世尊华佗为“外科鼻祖，”尤其“精于方药”。人们称他为“神医”发明了“五禽戏”</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220122/1-22012215032E93.png"><p>扁鹊（医祖）</p><p>扁鹊（公元前407—前310）被尊为中国传统医学的鼻祖，扁鹊尤擅长望诊和切诊。扁鹊精于内、外、妇、儿、五官等科，应用砭刺、针灸、按摩、汤液、热熨等法.....</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220117/1-22011F03102Q6.jpg"><p>倪海厦(全才)</p><p>倪海厦汉唐中医学院创始人，一人兼五术，医， 命，星，山，卜，一次偶然的机遇，根据《医宗金鉴》将姐姐妇科疾病治愈而与中医结缘。著作包括针灸、黄帝内经...</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220117/1-22011F0415E55.jpg"><p>李可-名老医</p><p>李可老中医(1930年--2013年2月7日)，男，山西省灵石县人，是我国较有影响力的名老中医之一。他自学成才，善于抢救疑难危重病，所著的《李可老中医急...</p></div></el-col>
          <el-col :span="8"><div class="grid-content bg-purple"><img style="height: 292px;width: 215px" src="https://www.zydbk.com/uploads/allimg/20220121/1-2201210R103239.jpg"><p>胡希恕（经方家）</p><p>胡希恕先生是公认的经方大师，毕生沉酣仲景之学，兼受汤本求真的影响，临床善用经方，近于出神入化，被誉为“经方学派的大师”。名医刘渡舟先生曾赞誉他...</p></div></el-col>
        </el-row>
      </div>

      <el-row :gutter="20">
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple" style="font-size: 20px;font-weight: bolder">知识竞答</div></el-col>
        <el-col :span="16"><div class="grid-content bg-purple"></div></el-col>
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple">查看更多<i class="el-icon-more-outline"></i></div></el-col>
      </el-row>

      <el-container>
        <el-aside width="400px" style="text-align: center;font-size: 20px;">答题记录图<div id="main" style="width: 400px;height: 400px"></div>
          <el-input  style="display:none;" placeholder="请输入名称" suffix-icon="el-icon-search" v-model="name=user.nickname"></el-input>
          <el-button class="ml-5" type="primary" @click="load">查看答题记录</el-button>
          <el-table :data="tableData" border stripe :header-cell-class-name="headerBg">
            <el-table-column prop="id" label="Id" width="80">
            </el-table-column>
            <el-table-column prop="name" label="用户名" width="80">
            </el-table-column>
            <el-table-column prop="nickname" label="答卷名" width="80">
            </el-table-column>
            <el-table-column prop="score" label="答对数量" width="120">
              <template slot-scope="scope">
                <el-progress :percentage="scope.row.score"></el-progress>
              </template>
            </el-table-column>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-popconfirm
                    class="ml-5"
                    confirm-button-text='确定'
                    cancel-button-text='我再想想'
                    icon="el-icon-info"
                    icon-color="red"
                    title="这是一段内容确定删除吗？"
                    @confirm="del(scope.row.id)"
                >
                  <el-button type="danger" slot="reference">删除 <i class="el-icon-remove-outline"></i></el-button>
                </el-popconfirm>
              </template>
            </el-table-column>
          </el-table>
        </el-aside>
        <el-main height="400px">
          <el-row :gutter="20">
            <el-col :span="12"><div class="grid-content bg-purple"><div class="block" style="width: 350px;height: 200px">
              <span class="demonstration">中医著作</span>
              <a href="http://localhost:8080/front/choice">
              <el-image style="width: 350px;height: 235px" src="https://netshopimg.oss-cn-beijing.aliyuncs.com/upload/image/20200601/15909912074958.jpg"></el-image>
              </a>
            </div></div></el-col>
            <el-col :span="12"><div class="grid-content bg-purple"><div class="block" style="width: 350px">
              <span class="demonstration">名医事迹</span>
              <a href="http://localhost:8080/front/choice1">
              <el-image style="width: 350px;height: 235px" src="https://ts1.cn.mm.bing.net/th/id/R-C.9e84e0062a93a6d80e2e46790e878290?rik=eE1Xs2Wz2yHcUA&riu=http%3a%2f%2fimg95.699pic.com%2fphoto%2f40097%2f0969.jpg_wh860.jpg&ehk=YxStE7nqwkPuaYObQY71dha%2bAj8JpVw6LqWUHBb0xvI%3d&risl=&pid=ImgRaw&r=0"></el-image>
              </a>
            </div></div></el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12"><div class="grid-content bg-purple"><div class="block" style="width: 350px">
              <span class="demonstration">中药知识</span>
              <a href="http://localhost:8080/front/choice2">
              <el-image style="width: 350px;height: 235px" src="https://bpic.588ku.com/back_list_pic/20/08/04/18aab3c7d0fd4e42129de0674754c632.jpg!/fh/300/quality/90/unsharp/true/compress/true"></el-image>
              </a>
            </div></div></el-col>
            <el-col :span="12"><div class="grid-content bg-purple"><div class="block" style="width: 350px">
              <span class="demonstration">中医知识</span>
              <a href="http://localhost:8080/front/choice3">
              <el-image style="width: 350px;height: 235px" src="https://img.zcool.cn/community/012d9f554bea9c000001bf72cd40bc.jpg@1280w_1l_2o_100sh.jpg"></el-image>
              </a>
            </div></div></el-col>
          </el-row>
        </el-main>
      </el-container>




      <el-row :gutter="20">
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple" style="font-size: 20px;font-weight: bolder">行业新闻</div></el-col>
        <el-col :span="16"><div class="grid-content bg-purple"></div></el-col>
        <el-col style="margin-top: 10px" :span="4"><div class="grid-content bg-purple">查看更多<i class="el-icon-more-outline"></i></div></el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12"><div><dl>
          <dd style="font-size: 18px; margin: 10px 10px">置顶<a href="http://www.tcmnews.com.cn/heidi-498/" target="_blank">|卫生院医生教学生通过穴位按摩预防流感</a></dd>
          <dd style="font-size: 18px; margin: 10px 10px">置顶<a href="http://www.tcmnews.com.cn/heidi-512/" target="_blank">|北京中医医院延庆医院开展葫芦灸免费体验活动</a></dd>
          <dd style="font-size: 18px; margin: 10px 10px">置顶<a href="http://www.tcmnews.com.cn/heidi-513/" target="_blank">|中医师为学生讲解耳穴保健知识</a></dd>
          <dd style="font-size: 18px; margin: 10px 10px">置顶<a href="http://www.tcmnews.com.cn/heidi-499/" target="_blank">|专家在为患者进行中医特色小针刀治疗</a></dd>
        </dl></div></el-col>
        <el-col :span="12"><div class="grid-content bg-purple"><el-carousel :interval="4000" type="card" height="200px">
          <el-carousel-item v-for="item in img2s" :key="item">
            <img :src="item" alt="" style="height: 100%">
          </el-carousel-item>
        </el-carousel></div></el-col>
      </el-row>
    </el-main>
    <el-footer>
      <div style="font-size: 20px">友情链接</div>
      <el-row :gutter="20">
        <el-col :span="6"><a href="https://www.zydbk.com/gdmy/462.html" target="_blank">历史春秋网</a></el-col>
        <el-col :span="6"><a href="https://www.zydbk.com/" target="_blank">中医大宝库</a></el-col>
        <el-col :span="6"><a href="http://www.zlnow.com/" target="_blank">中医诊疗网</a></el-col>
        <el-col :span="6"><a href="https://www.zhzyw.com/" target="_blank">中医中药网</a></el-col>
      </el-row>
    </el-footer>
  </el-container>

</template>

<script>
import * as echarts from 'echarts'
import user from "@/views/User.vue";
export default {
  data(){
    return{
      tableData: [],
      total: 0,
      pageNum: 1,
      pageSize: 10,
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      username: "",
      name :"",
      email: "",
      address: "",
      form: {},
      dialogFormVisible: false,
      multipleSelection:[],
      headerBg:'headerBg',
      roles:[],
      imgs:[
          'https://pic4.zhimg.com/v2-99411d4eefc3db6ffa27b63207f12005_r.jpg',
          'https://img95.699pic.com/photo/40179/2717.jpg_wh300.jpg!/fh/300/quality/90',
          'https://img.51miz.com/Element/00/80/83/52/46d53bf5_E808352_a38c65c0.jpg',
          'https://bpic.588ku.com/back_origin_min_pic/19/04/12/9fcde6177285d42288a237cf3221e362.jpg',
          'https://img.51miz.com/Element/00/71/27/20/3b459bdc_E712720_da2c02fb.jpg'
      ],
      img2s:[
        'http://www.tcmnews.com.cn/wp-content/uploads/2023/12/17022601023001704_1280x851.jpg',
        'http://www.tcmnews.com.cn/wp-content/uploads/2024/03/17091750618301907_1052x686.png',
        'http://www.tcmnews.com.cn/wp-content/uploads/2024/03/17095185201251829_1148x853.jpg',
        'http://www.tcmnews.com.cn/wp-content/uploads/2023/12/17018278853051546_2170x1472.jpg',
      ]
    }
  },
  methods: {
    load() {
      this.request.get("/choice/page", {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name
        }
      }).then(res => {
        this.tableData = res.data.records
        this.total = res.data.total
      })
    }
  },
  mounted() {
    var chartDom = document.getElementById('main');
    var myChart = echarts.init(chartDom);
    var option;

    option = {
      angleAxis: {
        show: false,
        max: 10
      },
      radiusAxis: {
        show: false,
        type: 'category',
        data: ['中医知识', '中药知识', '名医事迹', '中医著作']
      },
      polar: {},
      series: [
        {
          type: 'bar',
          data: [3, 4, 5, 6],
          colorBy: 'data',
          roundCap: true,
          label: {
            show: true,
            // 试试改成 'insideStart'
            position: 'start',
            formatter: '{b}'
          },
          coordinateSystem: 'polar'
        }
      ]
    };
    myChart.setOption(option);
  }
}
</script>
<style>
.el-footer {
  background-color: #B3C0D1;
  color: #333;
  text-align: center;
  line-height: 60px;
}

.el-row {
  margin-bottom: 20px;
  &:last-child {
    margin-bottom: 0;
  }
}
.el-col {
  border-radius: 4px;
}
.bg-purple-dark {
  background: #99a9bf;
}

.bg-purple-light {
  background: #e5e9f2;
}
.grid-content {
  border-radius: 4px;
  min-height: 36px;
  text-align: center;
}
.row-bg {
  padding: 10px 0;
  background-color: #f9fafc;
}
a{
  text-decoration: none;
  color: #2b2b2b;
}
</style>