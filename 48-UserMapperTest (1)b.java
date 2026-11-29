package com.chapter01;


import com.entity.User;
import com.chapter01.UserMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStream;
import java.util.Date;
import java.util.List;

public class UserMapperTest { //创建一个测试类
    /*
    * mybatis中的核心类
    * SqlSessionFactory：数据库连接工厂
    * SqlSession：数据库连接session 类似connection对象
    * */

    private SqlSessionFactory sqlSessionFactory;  //定义一个Mybatis的连接工厂

    @Before  // 这是一个注解的书写 在测试方法执行前执行
    public void init() throws Exception {
        InputStream is = Resources.getResourceAsStream("chapter01/mybatis-config.xml");
        //读取当前项目的数据库的连接文件mybatis-config.xml
        //该文件中包含数据库的连接和该项目的执行sqlMapper文件
        sqlSessionFactory = new SqlSessionFactoryBuilder().build(is);
        //创建一个Mybatis的连接工厂
    }

    @Test //测试方法的注解
    public void testFindAll() {
        System.out.println("========== 测试查询所有用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession(); //打开一个数据库连接session 等同于connection

        //注解方式的sql方法
        //UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
       // List<User> users = userMapper.findAll();
        

        //直接读取Mapper文件中的xml声明的sql方法
        List<User> users =sqlSession.selectList("com.chapter01.UserMapper.findAllByxml");

        for (User user : users) {
            System.out.println(user);
        }
        sqlSession.close();
    }

    @Test
    public void testFindByIdByXml() {
        System.out.println("========== 测试根据ID查询用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        User user = sqlSession.selectOne("com.chapter01.UserMapper.findById", 5); //按照ID的主键查询用户
        System.out.println(user);
        sqlSession.close();
    }

        @Test
        public void testFindByUsernameByXml() {
            System.out.println("========== 测试根据姓名查询用户 ==========");
            SqlSession sqlSession = sqlSessionFactory.openSession();
            List<User> users =sqlSession.selectList("com.chapter01.UserMapper.findByUsernameXML", "123456");
            System.out.println(users);
            sqlSession.close();
        }
    /**
     * selectOne：，返回一个用户对象 唯一值的查询 ,聚合函数的查询
     * selectList : 返回的结果有可能是一个集合
     */

    @Test
    public void testinsertByXml() {
        System.out.println("========== 测试添加用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();

        User user = new User();
        user.setUsername("1234-123");
        user.setPassword("123456");
        user.setEmail("test@qq.com");

        int rows = sqlSession.insert("com.chapter01.UserMapper.addUserxml", user);
        System.out.println("影响行数：" + rows);
        sqlSession.commit();//需要提交事务
        sqlSession.close();
        /**
         * parameterType="com.entity.User" 此时参数是一个对象
         *  VALUES(#{username}, #{password}, #{email})  使用#{对象的属性名称}} 获取具体的参数值
         */

    }
//多参数的查询
    @Test
    public void testfindByNameAndPass() {
        System.out.println("========== 测试多条件 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        User user = new User();
        user.setUsername("zhangsan");
        user.setPassword("pass111");
        List<User> users =sqlSession.selectList("com.chapter01.UserMapper.findByNameAndPass", user);
        System.out.println(users);

        sqlSession.close();
    }





/*
    @Test
    public void testFindById() {
        System.out.println("========== 测试根据ID查询用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        User user = userMapper.findById(1);
        System.out.println(user);
        sqlSession.close();
    }

    @Test
    public void testAddUser() {
        System.out.println("========== 测试添加用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        User user = new User();
        user.setUsername("测试用户");
        user.setPassword("123456");
        user.setEmail("test@qq.com");
        user.setCreateTime(new Date());
        int rows = userMapper.addUser(user);
        System.out.println("影响行数：" + rows);
        System.out.println("自增主键：" + user.getId());
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testUpdateUser() {
        System.out.println("========== 测试更新用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        User user = userMapper.findById(1);
        user.setUsername("更新后的用户名");
        user.setEmail("update@qq.com");
        user.setUpdateTime(new Date());
        int rows = userMapper.updateUser(user);
        System.out.println("影响行数：" + rows);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testDeleteUser() {
        System.out.println("========== 测试删除用户 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        int rows = userMapper.deleteUser(1);
        System.out.println("影响行数：" + rows);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testFindByUsernameLike() {
        System.out.println("========== 测试根据用户名模糊查询 ==========");
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        List<User> users = userMapper.findByUsernameLike("测");
        for (User user : users) {
            System.out.println(user);
        }
        sqlSession.close();
    }
    */

}