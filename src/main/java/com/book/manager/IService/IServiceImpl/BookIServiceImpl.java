package com.book.manager.IService.IServiceImpl;

import com.baomidou.mybatisplus.core.conditions.AbstractWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.book.manager.IService.BookIService;
import com.book.manager.dao.BookMapper;
import com.book.manager.dao.UsersMapper;
import com.book.manager.dto.BookDto;
import com.book.manager.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BookIServiceImpl extends ServiceImpl<BookMapper, Book> implements BookIService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public List<Book> getBookBySize() {
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.between("size", 1, 20);

        List<Book> bookList = bookMapper.selectList(queryWrapper);
        return bookList;
    }


    @Override
    public List<Map<String,Object>> getBookByMaps() {
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("author","isbn","name");
        List<Map<String, Object>> maps = bookMapper.selectMaps(queryWrapper);

        return maps;
    }

    @Override
    public Book saveBookByDto(BookDto bookDto) {
        Book book = bookDto.getBook();
        bookMapper.insert(book);
        return book;
    }
}
