package com.book.manager.controller;

import com.book.manager.IService.BookIService;
import com.book.manager.dto.BookDto;
import com.book.manager.entity.Book;
import com.book.manager.entity.Users;
import com.book.manager.service.BookService;
import com.book.manager.util.R;
import com.book.manager.util.http.CodeEnum;
import com.book.manager.util.ro.PageIn;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @Description 用户管理
 * @Date 2020/7/14 16:35
 * @Author by 尘心
 */
@Api(tags = "图书管理")
@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookIService bookIService;

    @ApiOperation("图书搜索列表")
    @PostMapping("/list")
    public R getBookList(@RequestBody PageIn pageIn) {
        if (pageIn == null) {
            return R.fail(CodeEnum.PARAM_ERROR);
        }

        return R.success(CodeEnum.SUCCESS,bookService.getBookList(pageIn));
    }

    @ApiOperation("图书搜索列表")
    @GetMapping("/getBookList")
    public List<Book> getAllBook() {
        return bookIService.list();
    }

    @ApiOperation("图书搜索列表")
    @GetMapping("/findAllBook")
    public List<Book> findAllBook() {
        List<Book> bookList = bookService.findAllBook();
        return bookList;
    }

    @ApiOperation("MyBatis-Plus按照size范围搜索图书")
    @GetMapping("/getBookBySize")
    public R getBookBySize() {
        return R.success(CodeEnum.SUCCESS, bookIService.getBookBySize());
    }

    @ApiOperation("MyBatis-Plus添加图书")
    @PostMapping("/save")
    public R saveBook(@RequestBody Book book) {
        return R.success(CodeEnum.SUCCESS, bookService.saveBook(book));
    }

    @ApiOperation("MyBatis-Plus使用Dto接收前端参数添加图书")
    @PostMapping("/saveBookByDto")
    public R saveBookByDto(@RequestBody BookDto bookDto) {
        return R.success(CodeEnum.SUCCESS, bookIService.saveBookByDto(bookDto));
    }

    @ApiOperation("MyBatis-Plus通过selectMaps方法查询图书")
    @GetMapping("/getBookByMaps")
    public R getBookByMaps() {
        List<Map<String, Object>> maps = bookIService.getBookByMaps();

        return R.success(CodeEnum.SUCCESS, maps);
    }

    @ApiOperation("在BookMapper中实验根据用户id查询用户")
    @GetMapping("/findUserById")
    public Users findUserById(@RequestParam Integer id) {
        return bookService.findUserById(id);
    }


    @ApiOperation("查找图书作者")
    @GetMapping("/findBookAuthorById")
    public String findBookAuthorById(@RequestParam Long id) {
        return bookService.findBookAuthorById(id);
    }

    @ApiOperation("添加图书")
    @PostMapping("/add")
    public R addBook(@RequestBody Book book) {
        return R.success(CodeEnum.SUCCESS,bookService.addBook(book));
    }

    /*@ApiOperation("添加图书")
    @PostMapping("/add")
    public R addBook(@RequestBody Book book) {
        R r = new R();
        r.setCode(200);
        r.setMsg("我真牛");
        Date currentDate = new Date();

        Book booker = new Book();
        booker.setId(111);
        booker.setName("斗破苍穹");
        booker.setIsbn("222");
        booker.setSize(1);
        booker.setAuthor("zjh");
        booker.setPages(111);
        booker.setPublish("无");
        booker.setPrice(123.0);
        booker.setPublishTime(currentDate);
        booker.setType("文化");
        booker.setTranslate("123");
        r.setData(booker);
        bookService.addBook(booker);
        return r;
    }*/

    @ApiOperation("编辑图书")
    @PostMapping("/update")
    public R modifyBook(@RequestBody Book book) {
        return R.success(CodeEnum.SUCCESS,bookService.updateBook(book));
    }


    @ApiOperation("图书详情")
    @GetMapping("/detail")
    public R bookDetail(Integer id) {
        return R.success(CodeEnum.SUCCESS,bookService.findBookById(id));
    }

    @ApiOperation("图书详情 根据ISBN获取")
    @GetMapping("/detailByIsbn")
    public R bookDetailByIsbn(String isbn) {
        return R.success(CodeEnum.SUCCESS,bookService.findBookByIsbn(isbn));
    }

    @ApiOperation("删除图书")
    @GetMapping("/delete")
    public R delBook(Integer id) {
        bookService.deleteBook(id);
        return R.success(CodeEnum.SUCCESS);
    }

}
