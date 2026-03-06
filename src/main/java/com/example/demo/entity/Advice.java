package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author 镜子
 * @since 2024-03-14
 */
@Getter
@Setter
  @ApiModel(value = "Advice对象", description = "")
public class Advice implements Serializable {

    private static final long serialVersionUID = 1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Integer id;

      @ApiModelProperty("评分")
      private String name;

      @ApiModelProperty("建议")
      private String content;

      @ApiModelProperty("建议人")
      private String user;

      @ApiModelProperty("建议时间")
      private String time;

      @ApiModelProperty("分数")
      private String score;


}
