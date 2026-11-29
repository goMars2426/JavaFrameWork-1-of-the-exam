# 《JAVA框架技术（一）》课程资料

本仓库收录《JAVA框架技术（一）》课程全部资料，共 **67 个文件**（编号 `01–67`）。

> 更新时间：2026-11-29

## 内容主线

> MyBatis 基础 → 进阶 → 注解 → 动态SQL → 多表/关联 → 缓存 → MyBatis-Plus → Spring IoC → AOP → 整合MyBatis → MVC → SSM → Spring AI

下面按这条主线（实际内容 + Java 包名）归类，并逐个写明每个文件的真实内容。

---

## 一、课程文档与评分

### 01《JAVA框架技术(一)》（AI赋能版）课程实验指导书.docx
课程实验指导书。含两部分：第一部分"实验总则"（教学目标、实验总体安排、环境工具清单、实验守则、实验报告要求、成绩评定）；第二部分"实验一：AI 赋能 MyBatis 与 MyBatis-Plus 环境搭建及 CRUD 实操"。共 16 学时。

### 02《JAVA框架技术(一)》（AI赋能版）实验报告评分标准.docx
实验报告评分标准。含：评分目的、成绩折算公式（实验一/二按 6:10 学时权重折算入总评）、报告规范性要求、四个评分维度（环境搭建与功能开发 40 分、问题排查 20 分、AI 工具规范化 20 分、报告质量 20 分）、实验一/实验二专项评分要点、扣分与一票否决条款。

### 03 SSM实训案例任务书.docx
实训任务书（V2.0 简化版）。基于 SSM 的"资料上传下载系统"（作业提交与查看）。含：案例背景、版本调整说明与课前脚手架清单、技术约束与禁止事项、五项功能需求（F1 登录+拦截器、F2 上传+元信息入库、F3 列表、F4 下载、F5 选做）。

### 04《JAVA框架技术(一)》课程项目设计评分表.docx
企业级 CMS 项目评分表（**总分 20 分**）。考核维度：项目架构与数据库设计 4 分、基础核心功能 6 分、进阶拓展功能 4 分、代码规范与工程化质量 3 分、AI 合理应用 2 分、项目文档与部署 1 分。含违规处理条款。

### 05《JAVA框架技术(一)》课程项目设计评分表 (1).docx
同名评分表另一版（**总分 100 分**）。考核维度与 04 相同，但各维度分值放大 5 倍（架构 20、基础 30、进阶 20、规范 15、AI 10、文档 5）。违规条款相同。

---

## 二、MyBatis 基础（组件 / CRUD / 主键回填 / 事务）

### 07 mybatis01 MyBatis基础入门.html
讲义。内容：模块概览、实体类 User 与 user 表、核心流程"四步走"与四大核心对象（SqlSessionFactory/SqlSession/Executor/MappedStatement）、mybatis-config.xml 主配置、XML 方式 CRUD、注解方式 CRUD、参数绑定、主键回填、事务管理、Log4j 日志、运行结果、常见问题、知识点清单。

### 18 第1节 Mybatis的组件_详细版.html
实验详细版。第 1 节（6 学时分解）：实验目标、环境配置、创建 Mybatis 项目、编写配置文件、创建实体类与 Mapper 接口、编写测试类并运行、问题排查。

### 41 UserMapper (3).java
`com.chapter01`。用户 Mapper 接口，继承 `BaseUserMapper`（自带 findById/addUser/updateUser/deleteUser）。自己写 3 个方法：`findAll`（查所有）、`findById(id)`（按 ID 查）、`findByUsernameLike(username)`（模糊查询，用 `${}` 演示 SQL 注入风险）。

### 47 UserMapperTest (4).java
`com.chapter01`。基础 CRUD 测试类。6 个测试方法：testFindAll、testFindById、testFindByUsernameLike、testAddUser、testUpdateUser、testDeleteUser；含 `destroy()` 清理方法（关闭 SqlSessionFactory）。

### 48 UserMapperTest (5).java
`com.chapter01`。XML + 注解混合测试类。10 个测试方法：在 47 的 6 个基础 CRUD 测试之外，多了 4 个 XML 方式测试（testFindByIdByXml、testFindByUsernameByXml、testinsertByXml、testfindByNameAndPass）；但没有 `destroy()` 清理方法。

### 54 UserMapper (5).xml
`com.chapter01.UserMapper`。基础 CRUD 映射文件。语句：findAllByxml、findById、findByNameAndPass、findByUsernameXML、addUserxml、addUser、updateUser、deleteUser、selectById、insert、update、deleteById、selectAll。

---

## 三、MyBatis 进阶（resultMap / Vo / 日志）

### 08 mybatis02 MyBatis进阶.html
讲义。内容：resultType 自动映射、resultMap 自定义映射（重点）、Vo 类封装、多参数传递、日志进阶、参数绑定 `#{}` vs `${}`、XML 与注解方式差异、踩坑、运行结果。

### 19 第2节 Mybatis的日志的使用_详细版.html
实验详细版。日志框架集成与配置、Junit 单元测试编写、ApiFox 接口测试、AI 辅助测试开发。

### 40 UserMapper (1).java
`com.chapter02`。用户 Mapper 接口，继承 `BaseUserMapper`。自己写 2 个方法：`findAll`（查所有）、`login(username, password)`（按用户名+密码查，演示日志参数输出）。教学重点是"日志打印"。

### 49 UserMapperAnnotationTest.java
`com.chapter02`。注解 + resultType/Vo 测试类。方法：testFindAllByResultType、testFindAll、testFindAllByVo、testFindById、testAddUser。

---

## 四、MyBatis 注解开发（@Select / @Insert / @Update / @Delete）

### 20 第3节 Mybatis映射器的使用与注解开发_详细版.html
实验详细版。注解开发完整操作、@Param 注解、`#{}` vs `${}` 对比实验、XML 与注解混合开发。

### 21 第1节 MyBatis注解基础与CRUD_详细版.html
实验详细版。MyBatis 注解开发概述、环境准备、@Select 查询、@Insert 插入、@Update 更新、@Delete 删除、完整案例：用户管理 CRUD。

### 42 UserMapperAnnotation.java
`com.chapter01`。注解方式 CRUD 接口。方法：findAll、findById、addUser、updateUser、deleteUser、findByUsernameLike（全用 @Select/@Insert/@Update/@Delete 注解写 SQL）。

### 50 UserMapperAnnotationTest (2).java
`com.chapter01`。注解 CRUD 测试类。方法：testFindAll、testFindById、testAddUser、testRegisterAnnotationMapper（注册注解 Mapper）。

---

## 五、动态 SQL + ResultMap

### 09 mybatis03 动态SQL与ResultMap.html
讲义。内容：动态 SQL 是什么、动态 SQL 6 大标签（if/where/set/choose/foreach/trim）、ResultMap 注解方式（重点）、要点总结。

### 39 UserMapper.java
`com.chapter03`。用户 Mapper 接口。ResultMap 四种方式（匿名注解 ResultMap、命名注解 ResultMap、引用注解 ResultMap、引用 XML ResultMap）+ 动态 SQL（注解 `<script>` 方式 + XML 方式）。

### 46 UserMapperTest (3).java
`com.chapter03`。ResultMap + 动态 SQL 测试类。方法：testAnnoAnonymousResultMap、testAnnoNamedResultMap、testAnnoRefAnnoResultMap、testAnnoRefXmlResultMap、testAnnoDynamicScript、testDynamicIfWhere、testDynamicSet、testDynamicChoose、testDynamicForeachIn、testDynamicForeachBatchInsert、testDynamicTrim。

### 53 UserMapper (2).xml
`com.chapter03.UserMapper`。最全版映射文件。含 userResultMap、findUsersByCondition（if/where）、updateUserSelective（set）、findUserPriority（choose）、findByIds（foreach）、batchInsert（foreach）、findUsersByTrim（trim）、sql 片段（userColumns/commonWhereCondition）、findUsersWithInclude（include）。

---

## 六、多表查询与关联映射

### 10 mybatis04-05 多表查询与关联映射.html
讲义。两部分：mybatis04 多表查询（association/collection、@One/@Many、延迟加载）；mybatis05 一对一/一对多/多对多全解、N+1 vs JOIN。

### 22 / 23 / 24 详细版实验（关联映射三节）
- 22：第1节 一对一与多对一映射（association）
- 23：第2节 一对多映射（collection）
- 24：第3节 多对多映射

### 31 专项实验 MyBatis 关联映射综合实战_详细版.html
专项实验：学习目标、核心知识点、项目源码对照、运行结果、注意事项与坑、小结。

### 34 Dept.java
`com.entity`。部门实体类（dept 表）。字段：deptno、dname、loc、deleted（逻辑删除 `@TableLogic`）、emps（一对多 `List<Emp>`）。

### 35 Emp.java
`com.entity`。员工实体类（emp 表）。字段：empno、ename、job、mgr、hiredate、sal、comm、deptno、deleted（逻辑删除）、dept（多对一）、skills（多对多 `List<Skill>`）。

### 36 Skill.java
`com.entity`。技能实体类（skill 表）。字段：id、name、description、emps（多对多 `List<Emp>`）。

### 44 Chapter05Test.java
`com.chapter05`。关联映射测试类。8 个测试：testOne2oneByXml/ByAnn、testMany2oneByXml/ByAnn、testOne2manyByXml/ByAnn、testMany2manyByXml/ByAnn、testComparison。

### 51 Chapter05DeptMapper (1).xml
`com.chapter05.Chapter05DeptMapper`。一对多映射文件。resultMap deptWithEmpsMap（collection 映射 emps）+ one2manyByXml。

### 52 Chapter05EmpMapper.xml
`com.chapter05.Chapter05EmpMapper`。多对一 + 多对多映射文件。resultMap empWithDeptMap（association）+ empWithSkillsMap（collection）；语句 one2oneByXml、many2oneByXml、many2manyByXml。

### 65 chapter05.rar
第 05 章源码包：chapter05mapper（mapper XML + 配置）、chapter05Java（mapper 接口）、chapter05test（测试类）。

---

## 七、MyBatis 缓存机制

### 11 mybatis06 MyBatis缓存机制.html
讲义。内容：缓存查询流程、一级缓存（LocalCache）、二级缓存（Mapper Cache）、缓存失效场景、select 标签缓存属性、CacheKey 结构、一级 vs 二级完整对比、如何判断走了缓存、要点总结。

### 28 / 29 / 30 详细版实验（缓存三节）
- 28：第1节 一级缓存：SqlSession 级别
- 29：第2节 二级缓存：Mapper 级别
- 30：第3节 缓存查询流程、CacheKey 与两级对比

### 32 专项实验 MyBatis 缓存机制综合实战_详细版.html
专项实验：学习目标、核心知识点、源码对照、运行结果、注意事项、小结。

### 63 mybatis06知识点.md
缓存机制知识点笔记（Markdown）。含缓存查询流程图、一级/二级缓存特性表、失效场景、CacheKey 说明。

---

## 八、MyBatis-Plus

### 12 mybatis07 MyBatis-Plus快速开发.html
讲义。内容：MP 是什么、BaseMapper 自动 CRUD 17 方法、核心注解、自动填充 MetaObjectHandler、分页 PaginationInnerInterceptor、Wrapper 条件构造器、ActiveRecord 模式、原生 MyBatis vs MP 对比。

### 25 / 26 / 27 详细版实验（MP 三节）
- 25：第1节 快速入门与 BaseMapper CRUD
- 26：第2节 条件构造器与高级查询（Wrapper）
- 27：第3节 分页、自动填充、逻辑删除与乐观锁

### 33 专项实验 MyBatis-Plus 综合实战_详细版.html
专项实验：学习目标、核心知识点、源码对照、运行结果、注意事项、小结。

### 37 Student.java
`com.chaperMybatisPlus.entity`。Student 实体类，演示 MP 核心注解：@TableName、@TableId（自增）、@TableField（updateStrategy）、@TableLogic（逻辑删除）、@Version（乐观锁）、自动填充 createTime/updateTime。

### 38 StudentMapper.java
`com.chaperMybatisPlus.mapper`。继承 `BaseMapper<Student>`，自动获得 17 个 CRUD 方法。

### 43 MybatisPlusConfig.java
`com.chaperMybatisPlus.config`。MP 插件配置：PaginationInnerInterceptor（分页）、BlockAttackInnerInterceptor（防全表删改）、OptimisticLockerInnerInterceptor（乐观锁）。含悲观锁 vs 乐观锁详解注释。

### 45 StudentTest.java
`com.chaperMybatisPlus`。MP 测试类。覆盖：CRUD、批量、条件构造器（QueryWrapper/LambdaQueryWrapper）、分页、自动填充、逻辑删除、乐观锁、字段策略。含 MP 构建链路的正确/错误对比注释。

### 57 mybatis-plus-config.xml
MP 配置文件。引入 db.properties、LOG4J、驼峰映射、关闭二级缓存（cacheEnabled=false）。

### 59 pom-MyBatis-Plus版.xml
MP 独立版 Maven 依赖：MyBatis 3.5.15 + mybatis-plus-extension 3.5.3.1 + junit-vintage-engine。

---

## 九、Spring IoC

### 13 springioc Spring IoC与依赖注入.html
讲义。内容：IoC/DI 解决的问题、容器与 Bean 两种装配方式、XML 七种注入写法、注解方式与组件扫描、Bean 作用域 singleton/prototype、Bean 生命周期、注解速查表。

## 十、Spring AOP

### 14 springaop Spring AOP面向切面编程.html
讲义。内容：为什么需要 AOP、核心概念术语、五种通知与执行顺序、execution 切点语法、注解方式实现、XML 方式实现、JDK 动态代理 vs CGLIB。

## 十一、Spring 整合 MyBatis

### 15 springdao Spring整合MyBatis.html
讲义。内容：为什么整合、整合"四件套"、XML 整合配置、全注解整合、Mapper 接口代理原理、声明式事务、事务回滚实测。

### 64 Spring.rar
Spring 源码包。含三个模块：Ioc（Car/Person/Wheel 等）、Aop（Annotation/XML 切面）、dao（Annotation/XML 整合 MyBatis）。

## 十二、Spring MVC

### 16 springmvc SpringMVC.html
讲义。内容：SpringMVC 执行流程（核心组件）、Controller 两种写法、中文乱码与静态资源、模块文件清单、要点总结。

## 十三、SSM 三层整合

### 17 ssm SSM三层整合.html
讲义。内容：整合思路、整合四件套（applicationContext.xml）、父子容器（SSM 经典结构）、三层代码对照、@Transactional 事务验证、易错点、文件清单、异常速查。

### 58 pom-SSM整合版.xml
SSM 整合版 Maven 依赖：Spring 4.3.30 + MyBatis 3.5.13 + mybatis-spring 2.1.2 + mybatis-plus 3.5.5 + druid + HikariCP。

### 67 SpringSpringMVCMybatis (1).rar
SSM 三层整合项目完整包（40 MB）。含 target 编译产物、src 源码、.git 历史、sql、实训资料.md、项目课程设计报告.html。

---

## 十四、Spring AI + Vue3 聊天助手

### 06 Spring AI + Vue3 智能聊天助手开发实践-张建军.pptx
PPT 课件。课程项目：基于 Spring AI + Vue3 的智能聊天助手。含开发环境准备、Spring AI 配置与 DeepSeek 接入、核心依赖（spring-ai-openai-spring-boot-starter）、application.yml 配置（base-url/api-key/model）、SSE、WebFlux。

### 66 AIAssistant_back.rar
Spring Boot AI 助手后端项目。含 .idea、src（AiAssistantBackApplication、ChatAIController）、application.properties、target 编译产物、pom.xml。

---

## 十五、公共配置与工具

### 55 mybatis-config (1).xml
MyBatis 主配置。引入 db.properties、开启 LOG4J 日志、开启驼峰映射、注册 chapter01 的 Mapper。

### 56 mybatis-config-annotation.xml
MyBatis 注解方式主配置。同 55，但注册的是注解方式 Mapper。

### 60 User_db.sql
user 表建表语句 + 10 条测试数据（testuser1~testuser10）。

### 61 db.properties
数据库连接配置：jdbc:mysql://localhost:3306/test、用户名 root、密码空。

### 62 log4j-log4j.properties
Log4j 配置（org.mybatis，适配新版 MyBatis）。根日志 DEBUG、控制台 Appender、输出 MyBatis 与 java.sql 的 SQL 日志、关闭 Spring/Apache 日志。
