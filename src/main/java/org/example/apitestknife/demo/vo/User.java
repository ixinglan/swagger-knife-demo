package org.example.apitestknife.demo.vo;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Schema(description = "用户信息")
//@JsonPropertyOrder({ "id", "name", "age", "address", "hobbies" }) //可以按字段顺序排序
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Schema(description = "用户id")
    private int id;

    @Schema(description = "用户名")
    private String name;

    @Schema(description = "用户年龄")
    private int age;

    @Schema(description = "用户地址")
    private String address;

    @Schema(description = "用户爱好")
    private List<String> hobbies;
}
