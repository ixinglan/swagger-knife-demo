# knife4j使用 demo

## 1.简介
knife4j是一个开源的在线API文档、可视化RESTful接口调试工具，基于swagger-bootstrap-ui二次开发。
### 1.1.knife4j版本概述
![img.png](src/main/resources/static/img.png)

### 1.2.springboot版本兼容性
![img.png](src/main/resources/static/img2.png)

### 1.3.knife4j规范说明
> 在Spring Boot框架中,Knife4j对于服务端将Spring的开放接口解析成Swagger2或者OpenAPI3规范的框架，也是依赖的第三方框架组件。说明如下：

Swagger2规范：依赖Springfox项目，该项目目前几乎处于停更状态，但很多老项目依然使用的是该规范，所以Knife4j在更新前端Ui的同时也继续保持了兼容
OpenAPI3规范：依赖Springdoc项目，更新发版频率非常快，建议开发者尽快迁移过来使用OpenAPI3规范,Knife4j后面的重心也会在这里。
![img.png](src/main/resources/static/img3.png)

### 1.4.使用指南
所以推荐使用 knife4.0 及以上版本
#### 1.4.1.springboot2.x使用 knife4j
**swagger2规范**
```xml
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-openapi2-spring-boot-starter</artifactId>
    <version>{maven仓库最新版本}</version>
</dependency>
```
**openapi3规范**
```xml
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-openapi3-jakarta-spring-boot-starter</artifactId>
    <version>{maven仓库最新版本}</version>
</dependency>
```

#### 1.4.2.springboot3.x使用 knife4j
**openapi3规范**
```xml
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-openapi3-jakarta-spring-boot-starter</artifactId>
    <version>{maven仓库最新版本}</version>
</dependency>
```

## 2.直接使用springdoc
由于knife4j 4.0 openapi3规范底层就是用springdoc，先直接用 springdoc试试
springdoc内部使用的就是 swagger的 ui
```xml
<!--springboot 2.x版本-->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-ui</artifactId>
    <version>1.7.0</version>
</dependency>
```
```xml
<!--springboot 3.x版本-->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.2.0</version>
</dependency>
```

## 3.使用knife4j
我们直接看 springboot3使用knife4j的demo， 只支持openapi3规范
注解和 springdoc 一样
```xml
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-openapi3-jakarta-spring-boot-starter</artifactId>
    <version>4.5.0</version>
</dependency>
```
```yaml
# springdoc-openapi项目配置
springdoc:
  swagger-ui:
    path: /swagger-ui.html
    tags-sorter: alpha
    operations-sorter: alpha
  api-docs:
    path: /v3/api-docs
  group-configs:
    - group: 'default'
      paths-to-match: '/**'
      packages-to-scan: org.example.apitestknife

# knife4j的增强配置，不需要增强可以不配
# 增加配置可查看官方文档： https://doc.xiaominfo.com/docs/features/enhance
knife4j:
  enable: true
  setting:
    language: zh_cn
```
访问地址：
- http://localhost:8080/swagger-ui.html
- http://localhost:8080/doc.html
