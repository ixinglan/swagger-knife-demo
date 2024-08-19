package org.example.apitestknife.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.apitestknife.demo.vo.Result;
import org.example.apitestknife.demo.vo.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Tag(name = "demo示例", description = "demo示例")
@RestController
@RequestMapping("/api/demo")
public class DemoController {

    //生成一个 get请求
    @Operation(summary = "get请求", description = "get请求")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功返回产品信息"),
            @ApiResponse(responseCode = "404", description = "产品未找到")
    })
    @GetMapping("/get")
    public Result<String> get(@Parameter(name = "id", required = true, example = "1") Integer id) {
        return Result.success("get");
    }

    //生成一个 post请求
    @Operation(summary = "post请求", description = "post请求")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "成功返回产品信息"),
            @ApiResponse(responseCode = "404", description = "产品未找到")
    })
    @PostMapping("/post")
    public Result<List<User>> post(@RequestBody User user) {
        List<User> users = new ArrayList<>();
        users.add(new User(1, "张三", 18, "北京", new ArrayList<String>() {{
            add("足球");
            add("篮球");
        }}));
        users.add(new User(2, "李四", 19, "上海", new ArrayList<String>() {{
            add("足球");
            add("排球");
        }}));
        users.add(new User(3, "王五", 20, "广州", new ArrayList<String>() {{
            add("足球");
            add("排球");
        }}));
        return Result.success(users);
    }

}
