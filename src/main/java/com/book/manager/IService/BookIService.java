package com.book.manager.IService;

import com.baomidou.mybatisplus.extension.service.IService;
import com.book.manager.dto.BookDto;
import com.book.manager.entity.Book;

import java.util.List;
import java.util.Map;

public interface BookIService extends IService<Book> {
    List<Book> getBookBySize();

    List<Map<String, Object>> getBookByMaps();

    Book saveBookByDto(BookDto bookDto);
}
