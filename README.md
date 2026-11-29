# 《JAVA框架技术（一）》课程资料

本仓库收录《JAVA框架技术（一）》课程全部资料，共 **67 个文件**（编号 `01–67`）。

> 更新时间：2026-11-30

## 内容主线

> 基础 → 注解 → 进阶 → 动态SQL → 多表/关联 → 缓存 → MyBatis-Plus → Spring IoC → AOP → 整合MyBatis → MVC → SSM → Spring AI

---

## 第零章、课程文档与评分

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 01 | 《JAVA框架技术(一)》（AI赋能版）课程实验指导书.docx | 文档 | 实验指导书，共 16 学时<br>第一部分"实验总则"：目标、总体安排、环境工具、守则、报告要求、成绩评定<br>第二部分"实验一"：AI 赋能 MyBatis 与 MyBatis-Plus 环境搭建及 CRUD 实操 |
| 02 | 《JAVA框架技术(一)》（AI赋能版）实验报告评分标准.docx | 文档 | 评分标准<br>成绩折算公式：实验一/二按 6:10 学时权重折算<br>四个评分维度：环境搭建与功能开发 40 分、问题排查 20 分、AI 工具 20 分、报告质量 20 分<br>含实验一/二专项评分要点、扣分与一票否决条款 |
| 03 | SSM实训案例任务书.docx | 文档 | 实训任务书（V2.0 简化版）：基于 SSM 的"资料上传下载系统"<br>含案例背景、课前脚手架清单、技术约束与禁止事项<br>五项功能需求：登录+拦截器、上传+入库、列表、下载、选做 |
| 04 | 《JAVA框架技术(一)》课程项目设计评分表.docx | 文档 | 企业级 CMS 项目评分表（总分 20 分）<br>维度：架构与数据库 4、基础功能 6、进阶功能 4、代码规范 3、AI 应用 2、文档部署 1<br>含违规条款 |
| 05 | 《JAVA框架技术(一)》课程项目设计评分表 (1).docx | 文档 | 同名评分表另一版（总分 100 分）<br>维度与 04 相同，分值放大 5 倍（20/30/20/15/10/5） |

---

## 第一章、MyBatis 基础（组件 / CRUD / 主键回填 / 事务）

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 07 | mybatis01 MyBatis基础入门.html | 讲义 | — | 核心流程"四步走"<br>四大核心对象：SqlSessionFactory / SqlSession / Executor / MappedStatement<br>mybatis-config.xml、XML 方式实现 CRUD、注解方式实现 CRUD、参数绑定、主键回填、事务、Log4j、踩坑 |
| 18 | 第1节 Mybatis的组件_详细版.html | 实验 | — | MyBatis 组件与环境配置<br>创建项目、配置文件、实体类与 Mapper 接口、测试类、问题排查 |
| 34 | Dept.java（实体类） | 实体类 | — | `com.entity`，部门实体（dept 表），在 68-entity 文件夹<br>字段：deptno / dname / loc、deleted（逻辑删除）、emps（一对多 List&lt;Emp&gt;） |
| 35 | Emp.java（实体类） | 实体类 | — | `com.entity`，员工实体（emp 表），在 68-entity 文件夹<br>字段：empno / ename / job / mgr / hiredate / sal / comm / deptno、deleted、dept（多对一）、skills（多对多） |
| 36 | Skill.java（实体类） | 实体类 | — | `com.entity`，技能实体（skill 表），在 68-entity 文件夹<br>字段：id / name / description、emps（多对多） |
| 39 | UserMapper.java | 代码 | mybatis01 第六节 | `com.chapter01`，用户 Mapper 接口（注解方式），继承 BaseUserMapper<br>比 40 多：findById(id)、findByUsernameLike(username)（`${}` 演示注入）<br>比 40 少：login 方法 |
| 47 | UserMapperTest (1)a.java | 代码 | mybatis01 第五/六节 | `com.chapter01`，基础 CRUD 测试，6 个方法（第一章基础，与 46 动态 SQL 完全不同）<br>testFindAll / testFindById / testFindByUsernameLike / testAddUser / testUpdateUser / testDeleteUser<br>含 destroy() 清理方法 |
| 48 | UserMapperTest (1)b.java | 代码 | mybatis01 第五/六节 | `com.chapter01`，XML + 注解混合测试，10 个方法（第一章基础，与 46 动态 SQL 完全不同）<br>比 47 多 4 个 XML 方式：testFindByIdByXml / testFindByUsernameByXml / testinsertByXml / testfindByNameAndPass<br>少 destroy() |
| 54 | UserMapper (1).xml | 映射 | mybatis01 第五节 | `com.chapter01.UserMapper`，基础 CRUD 映射（XML 方式；与 53 同名但语句完全不重叠）<br>语句：findAllByxml、findById、findByNameAndPass、findByUsernameXML、addUserxml、addUser、updateUser、deleteUser、selectById、insert、update、deleteById、selectAll |

---

## 第二章、MyBatis 注解开发（@Select / @Insert / @Update / @Delete）

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 20 | 第3节 Mybatis映射器的使用与注解开发_详细版.html | 实验 | — | 映射器与注解开发<br>注解开发、@Param、`#{}` vs `${}` 对比、XML 与注解混合开发 |
| 21 | 第1节 MyBatis注解基础与CRUD_详细版.html | 实验 | — | 注解 CRUD<br>注解开发概述、环境准备、@Select / @Insert / @Update / @Delete<br>完整案例：用户管理 CRUD |
| 42 | UserMapperAnnotation.java | 代码 | mybatis01 第六节 | `com.chapter01`，注解方式 CRUD 接口<br>方法：findAll / findById / addUser / updateUser / deleteUser / findByUsernameLike（全用注解写 SQL） |
| 49 | UserMapperAnnotationTest.java | 代码 | mybatis01 第六节 | `com.chapter01`，注解 CRUD 测试（第二章注解，与 50 进阶不同）<br>共有（与 50）：testFindAll / testFindById / testAddUser<br>独有：testRegisterAnnotationMapper（注册注解 Mapper） |

---

## 第三章、MyBatis 进阶（resultMap / Vo / 日志）

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 08 | mybatis02 MyBatis进阶.html | 讲义 | — | resultType 自动映射、resultMap 自定义映射<br>Vo 类封装、多参数传递、日志进阶、`#{}` vs `${}`、XML vs 注解差异 |
| 19 | 第2节 Mybatis的日志的使用_详细版.html | 实验 | — | 日志框架集成与配置、Junit 单元测试、ApiFox 接口测试、AI 辅助测试 |
| 40 | UserMapper (1).java | 代码 | mybatis02 第五节 | `com.chapter02`，用户 Mapper 接口（日志），继承 BaseUserMapper<br>方法：findAll、login(username, password)（按用户名+密码查，演示日志参数输出） |
| 50 | UserMapperAnnotationTest(1).java | 代码 | mybatis02 第一/三节 | `com.chapter02`，注解 + resultType/Vo 测试（第三章进阶，与 49 注解不同）<br>共有（与 49）：testFindAll / testFindById / testAddUser<br>独有：testFindAllByResultType（resultType 查所有）/ testFindAllByVo（Vo 类封装） |

---

## 第四章、动态 SQL + ResultMap

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 09 | mybatis03 动态SQL与ResultMap.html | 讲义 | — | 动态 SQL 6 大标签：if / where / set / choose / foreach / trim<br>ResultMap 注解方式 |
| 41 | UserMapper (2).java | 代码 | mybatis03 第二/四节 | `com.chapter03`，用户 Mapper 接口<br>ResultMap 四种方式：匿名注解 / 命名注解 / 引用注解 / 引用 XML<br>动态 SQL：注解 `<script>` + XML 方式 |
| 46 | UserMapperTest.java | 代码 | mybatis03 第二节 | `com.chapter03`，ResultMap + 动态 SQL 测试（第四章动态SQL，与 47/48 基础 CRUD 完全不同）<br>ResultMap：testAnnoAnonymousResultMap / testAnnoNamedResultMap / testAnnoRefAnnoResultMap / testAnnoRefXmlResultMap<br>动态 SQL：testDynamicIfWhere / testDynamicSet / testDynamicChoose / testDynamicForeachIn / testDynamicForeachBatchInsert / testDynamicTrim |
| 53 | UserMapper.xml | 映射 | mybatis03 第二节 | `com.chapter03.UserMapper`，最全版映射（与 54 同名但语句完全不重叠，53 是动态 SQL、54 是基础 CRUD）<br>resultMap：userResultMap<br>动态 SQL：findUsersByCondition(if/where)、updateUserSelective(set)、findUserPriority(choose)、findByIds(foreach)、batchInsert(foreach)、findUsersByTrim(trim)<br>sql 片段：userColumns、commonWhereCondition；findUsersWithInclude(include) |

---

## 第五章、多表查询与关联映射

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 10 | mybatis04-05 多表查询与关联映射.html | 讲义 | — | mybatis04 多表查询：association / collection、@One / @Many、延迟加载<br>mybatis05：一对一 / 一对多 / 多对多全解、N+1 vs JOIN |
| 22 | 第1节 一对一与多对一映射_详细版.html | 实验 | — | association 映射 |
| 23 | 第2节 一对多映射_详细版.html | 实验 | — | collection 映射 |
| 24 | 第3节 多对多映射_详细版.html | 实验 | — | 多对多映射 |
| 31 | 专项实验 MyBatis 关联映射综合实战_详细版.html | 专项实验 | — | 学习目标、核心知识点、源码对照、运行结果、注意事项、小结 |
| 44 | Chapter05Test.java | 代码 | mybatis05 | `com.chapter05`，关联映射测试，8 个测试<br>一对一/多对一/一对多/多对多，各分 XML 与注解两种方式 + testComparison |
| 51 | Chapter05DeptMapper（一对多）.xml | 映射 | mybatis05 | `com.chapter05.Chapter05DeptMapper`，一对多映射<br>resultMap：deptWithEmpsMap（collection）+ one2manyByXml |
| 52 | Chapter05EmpMapper（多对一 + 多对多映射）.xml | 映射 | mybatis05 | `com.chapter05.Chapter05EmpMapper`，多对一 + 多对多映射<br>resultMap：empWithDeptMap(association)、empWithSkillsMap(collection)<br>语句：one2oneByXml / many2oneByXml / many2manyByXml |
| 65 | chapter05.rar | 压缩包 | — | 第 05 章源码包<br>chapter05mapper（XML+配置）、chapter05Java（接口）、chapter05test（测试） |

---

## 第六章、MyBatis 缓存机制

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 11 | mybatis06 MyBatis缓存机制.html | 讲义 | — | 缓存查询流程、一级缓存（LocalCache）、二级缓存（Mapper Cache）<br>失效场景、CacheKey、一级 vs 二级对比 |
| 28 | 第1节 一级缓存：SqlSession 级别_详细版.html | 实验 | — | 一级缓存 |
| 29 | 第2节 二级缓存：Mapper 级别_详细版.html | 实验 | — | 二级缓存 |
| 30 | 第3节 缓存查询流程、CacheKey 与两级对比_详细版.html | 实验 | — | 缓存流程与对比 |
| 32 | 专项实验 MyBatis 缓存机制综合实战_详细版.html | 专项实验 | — | 学习目标、核心知识点、源码对照、运行结果、注意事项、小结 |
| 63 | mybatis06知识点.md | 笔记 | — | 缓存知识点笔记<br>缓存查询流程图、一级/二级缓存特性表、失效场景、CacheKey |

---

## 第七章、MyBatis-Plus

| 编号 | 文件 | 类型 | 对应讲义 | 内容 |
|------|------|------|---------|------|
| 12 | mybatis07 MyBatis-Plus快速开发.html | 讲义 | — | BaseMapper 17 方法、核心注解、自动填充 MetaObjectHandler<br>分页插件、Wrapper、ActiveRecord、原生 MyBatis vs MP |
| 25 | 第1节 MyBatis-Plus 快速入门与 BaseMapper CRUD_详细版.html | 实验 | — | 快速入门 |
| 26 | 第2节 条件构造器与高级查询_详细版.html | 实验 | — | Wrapper |
| 27 | 第3节 分页、自动填充、逻辑删除与乐观锁_详细版.html | 实验 | — | 分页 / 自动填充 / 逻辑删除 / 乐观锁 |
| 33 | 专项实验 MyBatis-Plus 综合实战_详细版.html | 专项实验 | — | 学习目标、核心知识点、源码对照、运行结果、注意事项、小结 |
| 37 | Student.java | 代码 | mybatis07 第三节 | `com.chaperMybatisPlus.entity`，Student 实体<br>演示 MP 注解：@TableName / @TableId / @TableField / @TableLogic / @Version / 自动填充 |
| 38 | StudentMapper.java | 代码 | mybatis07 第二节 | `com.chaperMybatisPlus.mapper`，继承 `BaseMapper<Student>`，自动获得 17 个 CRUD 方法 |
| 43 | MybatisPlusConfig.java | 代码 | mybatis07 第四/五节 | `com.chaperMybatisPlus.config`，MP 插件：分页 + 防全表删改 + 乐观锁<br>含悲观锁/乐观锁详解注释 |
| 45 | StudentTest.java | 代码 | mybatis07 第二~六节 | `com.chaperMybatisPlus`，MP 测试<br>覆盖 CRUD / 批量 / Wrapper / 分页 / 自动填充 / 逻辑删除 / 乐观锁 / 字段策略 |
| 57 | mybatis-plus-config.xml | 配置 | — | MP 配置：db.properties、LOG4J、驼峰、关闭二级缓存 |
| 59 | pom-MyBatis-Plus版.xml | 配置 | — | MP 独立版 Maven 依赖<br>MyBatis 3.5.15 + mybatis-plus-extension + junit-vintage-engine |

---

## 第八章、Spring IoC

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 13 | springioc Spring IoC与依赖注入.html | 讲义 | IoC/DI 解决的问题、XML 七种注入、注解装配、Bean 作用域、Bean 生命周期、注解速查表 |

## 第九章、Spring AOP

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 14 | springaop Spring AOP面向切面编程.html | 讲义 | 为什么需要 AOP、核心概念、五种通知<br>execution 切点、注解/XML 实现、JDK 代理 vs CGLIB |

## 第十章、Spring 整合 MyBatis

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 15 | springdao Spring整合MyBatis.html | 讲义 | 整合四件套、XML/全注解整合、Mapper 代理原理、声明式事务、回滚实测 |
| 64 | Spring.rar | 压缩包 | Spring 源码包<br>含 IoC（Car/Person/Wheel）、Aop（Annotation/XML 切面）、dao（Annotation/XML 整合）三模块 |

## 第十一章、Spring MVC

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 16 | springmvc SpringMVC.html | 讲义 | 执行流程、Controller 两种写法、中文乱码、静态资源、文件清单 |

## 第十二章、SSM 三层整合

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 17 | ssm SSM三层整合.html | 讲义 | 整合四件套、父子容器、三层代码对照、@Transactional、易错点、异常速查 |
| 58 | pom-SSM整合版.xml | 配置 | SSM 整合版 Maven 依赖<br>Spring 4.3.30 + MyBatis 3.5.13 + mybatis-spring + mybatis-plus + druid + HikariCP |
| 67 | SpringSpringMVCMybatis.rar | 压缩包 | SSM 项目完整包（40 MB）<br>含 target 编译产物、src、.git、sql、实训资料.md、项目课程设计报告.html |

---

## 第十三章、Spring AI + Vue3 聊天助手

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 06 | Spring AI + Vue3 智能聊天助手开发实践-张建军.pptx | 课件 | Spring AI + Vue3 聊天助手<br>开发环境、Spring AI 配置与 DeepSeek 接入、依赖<br>application.yml（base-url / api-key / model）、SSE、WebFlux |
| 66 | AIAssistant_back.rar | 压缩包 | Spring Boot AI 助手后端项目<br>含 .idea、src（AiAssistantBackApplication、ChatAIController）、application.properties、target、pom.xml |

---

## 第十四章、公共配置与工具

| 编号 | 文件 | 类型 | 内容 |
|------|------|------|------|
| 55 | mybatis-config.xml | 配置 | MyBatis 主配置：db.properties、LOG4J、驼峰、注册 chapter01 Mapper |
| 56 | mybatis-config-annotation.xml | 配置 | 注解方式主配置，同 55，但注册注解 Mapper |
| 60 | User_db.sql | 配置 | user 表建表 + 10 条测试数据（testuser1~testuser10） |
| 61 | db.properties | 配置 | 数据库连接：jdbc:mysql://localhost:3306/test、用户名 root |
| 62 | log4j-log4j.properties | 配置 | Log4j 配置（org.mybatis，新版）<br>DEBUG 输出 MyBatis 与 java.sql 的 SQL，关闭 Spring/Apache 日志 |
