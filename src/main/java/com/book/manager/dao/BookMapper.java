package com.book.manager.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.book.manager.entity.Book;
import com.book.manager.entity.Users;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * @Description 图书
 * @Date 2020/7/14 19:57
 * @Author by 尘心
 */
@Mapper
@Component
public interface BookMapper extends BaseMapper<Book> {

    /**
     * 模糊分页查询用户
     * @param keyword 关键字
     * @return
     */
    List<Book> findBookListByLike(String keyword);

    /**
     * 编辑用户
     * @param map
     * @return
     */
    int updateBook(Map<String, Object> map);

    /**
     * 根据图书id查找作者
     * @param id
     * @return
     */
    String findBookAuthorById(@Param("id") Long id);

    /*
     * 实验在BookMapper中查询User实体数据并返回
     */
    Users findUserById(@Param("id") Integer id);

    List<Book> findAllBook();
}
