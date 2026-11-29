# 《JAVA框架技术（一）》课程资料

本仓库收录《JAVA框架技术（一）》课程全部资料，共 **67 个文件**（编号 `01–67`）。

> 更新时间：2026-11-29

## 内容主线

> MyBatis 基础 → 进阶 → 注解 → 动态SQL → 多表/关联 → 缓存 → MyBatis-Plus → Spring IoC → AOP → 整合MyBatis → MVC → SSM → Spring AI

下面按这条主线（实际内容 + Java 包名）归类，不按文件自带的"第几章"编号。

---

## 一、课程文档与评分

| 编号 | 文件 | 内容 |
|------|------|------|
| 01 | 《JAVA框架技术(一)》（AI赋能版）课程实验指导书.docx | 实验指导书，含课程代码、学分、学时、实验安排 |
| 02 | 《JAVA框架技术(一)》（AI赋能版）实验报告评分标准.docx | 报告评分标准，含成绩折算公式 |
| 03 | SSM实训案例任务书.docx | 实训任务书：基于 SSM 的资料上传下载系统 |
| 04 | 《JAVA框架技术(一)》课程项目设计评分表.docx | 企业级 CMS 项目评分表（总分 20 分） |
| 05 | 《JAVA框架技术(一)》课程项目设计评分表 (1).docx | 同名评分表另一版（总分 100 分） |

---

## 二、MyBatis 基础（组件 / CRUD / 主键回填 / 事务）

| 编号 | 文件 | 内容 |
|------|------|------|
| 07 | mybatis01 MyBatis基础入门.html | 讲义：核心流程、四大核心对象、XML/注解 CRUD、主键回填、事务 |
| 18 | 第1节 Mybatis的组件_详细版.html | 实验：MyBatis 组件与环境配置 |
| 41 | UserMapper (3).java | 组件与基础 CRUD 接口（`com.chapter01`） |
| 47 | UserMapperTest (4).java | 基础 CRUD 测试，6 个方法，含 `destroy()` 清理方法（`com.chapter01`） |
| 48 | UserMapperTest (5).java | XML + 注解混合测试，10 个方法。比 47 多 4 个 XML 方式测试（findByIdByXml / findByUsernameByXml / insertByXml / findByNameAndPass），少 `destroy()` 清理方法（`com.chapter01`） |
| 54 | UserMapper (5).xml | 基础 CRUD + 多条件查询 + 主键回填（`com.chapter01`） |

---

## 三、MyBatis 进阶（resultMap / Vo / 日志）

| 编号 | 文件 | 内容 |
|------|------|------|
| 08 | mybatis02 MyBatis进阶.html | 讲义：resultType / resultMap 自定义映射、Vo 类、多参数、`#{}` vs `${}` |
| 19 | 第2节 Mybatis的日志的使用_详细版.html | 实验：日志框架集成、日志级别 |
| 40 | UserMapper (1).java | 日志使用接口（`com.chapter02`） |
| 49 | UserMapperAnnotationTest.java | resultType / Vo 查询测试（`com.chapter02`） |

---

## 四、MyBatis 注解开发（@Select / @Insert / @Update / @Delete）

| 编号 | 文件 | 内容 |
|------|------|------|
| 20 | 第3节 Mybatis映射器的使用与注解开发_详细版.html | 实验：注解开发、@Param、XML 与注解混合 |
| 21 | 第1节 MyBatis注解基础与CRUD_详细版.html | 实验：@Select/@Insert/@Update/@Delete 注解 CRUD |
| 42 | UserMapperAnnotation.java | 注解方式 CRUD 接口（`com.chapter01`） |
| 50 | UserMapperAnnotationTest (2).java | 注解 CRUD + 注册 Mapper 测试（`com.chapter01`） |

---

## 五、动态 SQL + ResultMap

| 编号 | 文件 | 内容 |
|------|------|------|
| 09 | mybatis03 动态SQL与ResultMap.html | 讲义：动态 SQL 6 大标签 + ResultMap 注解方式 |
| 39 | UserMapper.java | ResultMap 四种方式 + 动态 SQL 接口（`com.chapter03`） |
| 46 | UserMapperTest (3).java | ResultMap + 动态 SQL 测试（`com.chapter03`） |
| 53 | UserMapper (2).xml | resultMap + 6 大动态 SQL + sql 片段 + include（`com.chapter03`） |

---

## 六、多表查询与关联映射

| 编号 | 文件 | 内容 |
|------|------|------|
| 10 | mybatis04-05 多表查询与关联映射.html | 讲义：association / collection、@One/@Many、延迟加载、N+1 vs JOIN |
| 22 | 第1节 一对一与多对一映射_详细版.html | 实验：association |
| 23 | 第2节 一对多映射_详细版.html | 实验：collection |
| 24 | 第3节 多对多映射_详细版.html | 实验：多对多 |
| 31 | 专项实验 MyBatis 关联映射综合实战_详细版.html | 专项：关联映射综合实战 |
| 34 | Dept.java | 部门实体（逻辑删除 + 一对多 emps） |
| 35 | Emp.java | 员工实体（逻辑删除 + 多对一 dept + 多对多 skills） |
| 36 | Skill.java | 技能实体（多对多 emps） |
| 44 | Chapter05Test.java | 8 种映射（XML+注解）及对比（`com.chapter05`） |
| 51 | Chapter05DeptMapper (1).xml | 一对多 collection + one2manyByXml（`com.chapter05`） |
| 52 | Chapter05EmpMapper.xml | 多对一 association + 多对多 collection（`com.chapter05`） |
| 65 | chapter05.rar | 第 05 章源码包（mapper 配置 + 接口 + 测试） |

---

## 七、MyBatis 缓存机制

| 编号 | 文件 | 内容 |
|------|------|------|
| 11 | mybatis06 MyBatis缓存机制.html | 讲义：一级/二级缓存、失效场景、CacheKey、两级对比 |
| 28 | 第1节 一级缓存：SqlSession 级别_详细版.html | 实验：一级缓存 |
| 29 | 第2节 二级缓存：Mapper 级别_详细版.html | 实验：二级缓存 |
| 30 | 第3节 缓存查询流程、CacheKey 与两级对比_详细版.html | 实验：缓存流程与对比 |
| 32 | 专项实验 MyBatis 缓存机制综合实战_详细版.html | 专项：缓存机制综合实战 |
| 63 | mybatis06知识点.md | 缓存机制知识点笔记 |

---

## 八、MyBatis-Plus

| 编号 | 文件 | 内容 |
|------|------|------|
| 12 | mybatis07 MyBatis-Plus快速开发.html | 讲义：BaseMapper 17 方法、核心注解、分页、Wrapper、ActiveRecord |
| 25 | 第1节 MyBatis-Plus 快速入门与 BaseMapper CRUD_详细版.html | 实验：快速入门 |
| 26 | 第2节 条件构造器与高级查询_详细版.html | 实验：Wrapper |
| 27 | 第3节 分页、自动填充、逻辑删除与乐观锁_详细版.html | 实验：分页/自动填充/逻辑删除/乐观锁 |
| 33 | 专项实验 MyBatis-Plus 综合实战_详细版.html | 专项：MyBatis-Plus 综合实战 |
| 37 | Student.java | Student 实体，演示 MP 核心注解 |
| 38 | StudentMapper.java | 继承 `BaseMapper<Student>` |
| 43 | MybatisPlusConfig.java | 分页 + 防全表删改 + 乐观锁插件 |
| 45 | StudentTest.java | MP：CRUD/批量/Wrapper/分页/自动填充/逻辑删除/乐观锁 |
| 57 | mybatis-plus-config.xml | MP 配置（关闭二级缓存） |
| 59 | pom-MyBatis-Plus版.xml | MP 独立版 Maven 依赖 |

---

## 九、Spring IoC

| 编号 | 文件 | 内容 |
|------|------|------|
| 13 | springioc Spring IoC与依赖注入.html | 讲义：IoC/DI、XML 七种注入、注解装配、Bean 作用域与生命周期 |

## 十、Spring AOP

| 编号 | 文件 | 内容 |
|------|------|------|
| 14 | springaop Spring AOP面向切面编程.html | 讲义：AOP 概念、五种通知、execution、JDK 代理 vs CGLIB |

## 十一、Spring 整合 MyBatis

| 编号 | 文件 | 内容 |
|------|------|------|
| 15 | springdao Spring整合MyBatis.html | 讲义：整合四件套、Mapper 代理、声明式事务与回滚 |
| 64 | Spring.rar | Spring 源码包（含 IoC / AOP / 整合 MyBatis 三部分源码） |

## 十二、Spring MVC

| 编号 | 文件 | 内容 |
|------|------|------|
| 16 | springmvc SpringMVC.html | 讲义：执行流程、Controller 写法、中文乱码、静态资源 |

## 十三、SSM 三层整合

| 编号 | 文件 | 内容 |
|------|------|------|
| 17 | ssm SSM三层整合.html | 讲义：父子容器、三层代码、@Transactional、易错点 |
| 58 | pom-SSM整合版.xml | SSM 整合版 Maven 依赖 |
| 67 | SpringSpringMVCMybatis (1).rar | SSM 三层整合项目完整包（40 MB） |

---

## 十四、Spring AI + Vue3 聊天助手

| 编号 | 文件 | 内容 |
|------|------|------|
| 06 | Spring AI + Vue3 智能聊天助手开发实践-张建军.pptx | PPT 课件：Spring AI + Vue3 聊天助手（DeepSeek / SSE / WebFlux） |
| 66 | AIAssistant_back.rar | Spring Boot AI 助手后端项目 |

---

## 十五、公共配置与工具

| 编号 | 文件 | 内容 |
|------|------|------|
| 55 | mybatis-config (1).xml | MyBatis 主配置（db.properties、LOG4J、驼峰、注册 Mapper） |
| 56 | mybatis-config-annotation.xml | MyBatis 注解方式主配置 |
| 60 | User_db.sql | user 表建表 + 10 条测试数据 |
| 61 | db.properties | 数据库连接（localhost:3306/test，root） |
| 62 | log4j-log4j.properties | Log4j 配置（org.mybatis，适配新版 MyBatis） |
