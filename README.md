# 《JAVA框架技术（一）》课程资料

本仓库收录《JAVA框架技术（一）》课程的全部资料，共 **71 个文件**，按 `01–71` 编号归档。

内容覆盖：MyBatis（含缓存、关联映射、动态 SQL）、MyBatis-Plus、Spring（IoC / AOP / MVC）、SSM 三层整合、Spring AI 聊天助手。

> 更新时间：2026-11-29

## 目录总览

| 编号 | 分类 | 数量 |
|------|------|------|
| 01–06 | 课程文档（docx / pptx） | 6 |
| 07–17 | HTML 讲义（mybatis + spring / ssm 系列） | 11 |
| 18–33 | HTML 详细版实验与专项实验 | 16 |
| 34–51 | Java 源码 | 18 |
| 52–63 | XML 配置 | 12 |
| 64–67 | SQL / properties / md | 4 |
| 68–71 | 压缩包 | 4 |
|  | **合计** | **71** |

---

## 一、课程文档（01–06）

| 编号 | 文件 | 内容 |
|------|------|------|
| 01 | 《JAVA框架技术(一)》（AI赋能版）课程实验指导书.docx | 实验指导书，含课程代码、学分、学时、实验安排 |
| 02 | 《JAVA框架技术(一)》（AI赋能版）实验报告评分标准.docx | 报告评分标准，含成绩折算公式（实验一/二按 6:10 学时权重） |
| 03 | SSM实训案例任务书.docx | 实训任务书：基于 SSM 的资料上传下载系统（V2.0 简化版） |
| 04 | 《JAVA框架技术(一)》课程项目设计评分表.docx | 企业级 CMS 项目评分表（总分 20 分） |
| 05 | 《JAVA框架技术(一)》课程项目设计评分表 (1).docx | 同名评分表另一版（总分 100 分） |
| 06 | Spring AI + Vue3 智能聊天助手开发实践-张建军.pptx | PPT 课件：Spring AI + Vue3 聊天助手（DeepSeek / SSE / WebFlux） |

---

## 二、HTML 讲义（07–17）

| 编号 | 文件 | 内容 |
|------|------|------|
| 07 | mybatis01 MyBatis基础入门.html | 核心流程、四大核心对象、XML/注解 CRUD、主键回填、事务、Log4j |
| 08 | mybatis02 MyBatis进阶.html | resultType / resultMap 自定义映射、Vo 类、多参数、`#{}` vs `${}` |
| 09 | mybatis03 动态SQL与ResultMap.html | 动态 SQL 6 大标签 + ResultMap 注解方式 |
| 10 | mybatis04-05 多表查询与关联映射.html | association / collection、@One / @Many、延迟加载、N+1 vs JOIN |
| 11 | mybatis06 MyBatis缓存机制.html | 一级/二级缓存、失效场景、CacheKey、两级对比 |
| 12 | mybatis07 MyBatis-Plus快速开发.html | BaseMapper 17 方法、核心注解、分页、Wrapper、ActiveRecord |
| 13 | springioc Spring IoC与依赖注入.html | IoC/DI、XML 七种注入、注解装配、Bean 作用域与生命周期 |
| 14 | springaop Spring AOP面向切面编程.html | AOP 概念、五种通知、execution、JDK 代理 vs CGLIB |
| 15 | springdao Spring整合MyBatis.html | 整合四件套、Mapper 代理、声明式事务与回滚 |
| 16 | springmvc SpringMVC.html | 执行流程、Controller 写法、中文乱码、静态资源 |
| 17 | ssm SSM三层整合.html | 父子容器、三层代码、@Transactional、易错点 |

---

## 三、HTML 详细版实验与专项实验（18–33）

**第 01 章（MyBatis 基础）**

| 编号 | 文件 | 内容 |
|------|------|------|
| 18 | 第1节 Mybatis的组件_详细版.html | 组件与环境配置（6 学时） |
| 19 | 第2节 Mybatis的日志的使用_详细版.html | 日志、Junit、ApiFox、AI 辅助测试 |
| 20 | 第3节 Mybatis映射器的使用与注解开发_详细版.html | 注解、@Param、`#{}` vs `${}`、混合开发 |

**第 02 / 05 / 08 / 09 章**

| 编号 | 文件 | 内容 |
|------|------|------|
| 21 | 第1节 MyBatis注解基础与CRUD_详细版.html | 第 02 章：@Select/@Insert/@Update/@Delete |
| 22 | 第1节 一对一与多对一映射_详细版.html | 第 05 章：association |
| 23 | 第2节 一对多映射_详细版.html | 第 05 章：collection |
| 24 | 第3节 多对多映射_详细版.html | 第 05 章：多对多 |
| 25 | 第1节 MyBatis-Plus 快速入门与 BaseMapper CRUD_详细版.html | 第 08 章第 1 节 |
| 26 | 第2节 条件构造器与高级查询_详细版.html | 第 08 章第 2 节：Wrapper |
| 27 | 第3节 分页、自动填充、逻辑删除与乐观锁_详细版.html | 第 08 章第 3 节 |
| 28 | 第1节 一级缓存：SqlSession 级别_详细版.html | 第 09 章第 1 节 |
| 29 | 第2节 二级缓存：Mapper 级别_详细版.html | 第 09 章第 2 节 |
| 30 | 第3节 缓存查询流程、CacheKey 与两级对比_详细版.html | 第 09 章第 3 节 |

**专项实验**

| 编号 | 文件 | 内容 |
|------|------|------|
| 31 | 专项实验 MyBatis 关联映射综合实战_详细版.html | 关联映射综合实战（第 05 章） |
| 32 | 专项实验 MyBatis 缓存机制综合实战_详细版.html | 缓存机制综合实战（第 09 章） |
| 33 | 专项实验 MyBatis-Plus 综合实战_详细版.html | MyBatis-Plus 综合实战（第 08 章） |

---

## 四、Java 源码（34–51）

**实体类**

| 编号 | 文件 | 内容 |
|------|------|------|
| 34 | Dept.java | 部门实体（逻辑删除 + 一对多 emps） |
| 35 | Emp.java | 员工实体（逻辑删除 + 多对一 dept + 多对多 skills） |
| 36 | Skill.java | 技能实体（多对多 emps） |
| 37 | Student.java | Student 实体，演示 MP 核心注解（@TableName/@TableId/@TableField/@TableLogic/@Version/自动填充） |

**Mapper 接口与配置**

| 编号 | 文件 | 内容 |
|------|------|------|
| 38 | StudentMapper.java | 继承 `BaseMapper<Student>` |
| 39 | UserMapper.java | chapter03：ResultMap 四种方式 + 动态 SQL |
| 40 | UserMapper (1).java | chapter02：日志使用，继承 BaseUserMapper |
| 41 | UserMapper (3).java | chapter01：组件、CRUD、`${}` 模糊查询 |
| 42 | UserMapperAnnotation.java | chapter01 注解方式 CRUD |
| 43 | MybatisPlusConfig.java | 分页 + 防全表删改 + 乐观锁插件 |

**测试类**

| 编号 | 文件 | 内容 |
|------|------|------|
| 44 | Chapter05Test.java | 第 05 章 8 种映射（XML+注解）及对比 |
| 45 | StudentTest.java | MP：CRUD/批量/Wrapper/分页/自动填充/逻辑删除/乐观锁 |
| 46 | UserMapperTest.java | chapter01 基础 CRUD 测试 |
| 47 | UserMapperTest (3).java | chapter03：ResultMap + 动态 SQL 测试 |
| 48 | UserMapperTest (4).java | chapter01 基础 CRUD（含 destroy） |
| 49 | UserMapperTest (5).java | chapter01 XML 与注解混合 CRUD |
| 50 | UserMapperAnnotationTest.java | chapter02 注解 + resultType/Vo |
| 51 | UserMapperAnnotationTest (2).java | chapter01 注解 CRUD + 注册 Mapper |

---

## 五、XML 配置（52–63）

**Mapper 映射文件**

| 编号 | 文件 | 内容 |
|------|------|------|
| 52 | Chapter05DeptMapper (1).xml | 一对多 collection + one2manyByXml |
| 53 | Chapter05EmpMapper.xml | 多对一 association + 多对多 collection（one2one/many2one/many2many） |
| 54 | UserMapper (1).xml | chapter01 基础 CRUD |
| 55 | UserMapper (2).xml | chapter03：resultMap + 动态 SQL + sql 片段 |
| 56 | UserMapper (3).xml | chapter03 动态 SQL（少 sql 片段） |
| 57 | UserMapper (4).xml | chapter03 动态 SQL（另一版） |
| 58 | UserMapper (5).xml | chapter01 XML + 注解混合 CRUD |

**MyBatis 配置**

| 编号 | 文件 | 内容 |
|------|------|------|
| 59 | mybatis-config (1).xml | 主配置（db.properties、LOG4J、驼峰、注册 Mapper） |
| 60 | mybatis-config-annotation.xml | 注解方式主配置 |
| 61 | mybatis-plus-config.xml | MP 配置（关闭二级缓存） |

**Maven 配置**

| 编号 | 文件 | 内容 |
|------|------|------|
| 62 | pom-SSM整合版.xml | SSM 整合版：Spring 4.3.30 + MyBatis 3.5.13 + mybatis-spring + druid + HikariCP |
| 63 | pom-MyBatis-Plus版.xml | MP 独立版：MyBatis 3.5.15 + mybatis-plus-extension + junit-vintage-engine |

---

## 六、SQL / properties / md（64–67）

| 编号 | 文件 | 内容 |
|------|------|------|
| 64 | User_db.sql | user 表建表 + 10 条测试数据 |
| 65 | db.properties | 数据库连接（localhost:3306/test，root） |
| 66 | log4j-log4j.properties | Log4j 配置（org.mybatis，适配新版 MyBatis） |
| 67 | mybatis06知识点.md | 缓存机制知识点笔记 |

---

## 七、压缩包（68–71）

| 编号 | 文件 | 内容 |
|------|------|------|
| 68 | Spring.rar | Spring 源码包（IoC / AOP / 整合 MyBatis） |
| 69 | chapter05.rar | 第 05 章源码包（mapper 配置 + 接口 + 测试） |
| 70 | AIAssistant_back.rar | Spring Boot AI 助手后端项目 |
| 71 | SpringSpringMVCMybatis (1).rar | SSM 三层整合项目完整包（含 target 编译产物 + git + 文档，40 MB） |
