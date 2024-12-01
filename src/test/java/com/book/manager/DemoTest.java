package com.book.manager;

import com.book.manager.dao.BookMapper;
import com.book.manager.dao.UsersMapper;
import com.book.manager.entity.Book;
import com.book.manager.service.BookService;
import org.junit.Test;
//import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;

@RunWith(SpringRunner.class)
@SpringBootTest
public class DemoTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private UsersMapper usersMapper;


    @Test
    public void testDemo1() throws InterruptedException {
        printForOne();
        //Thread.sleep(5000);
        printForTwo();
    }

    @Async("taskExecutor")
    public void printForOne() {
        for (int i = 0; i < 10000; i++) {
            System.out.println("i = " + i);
        }
    }

    @Async("taskExecutor")
    public void printForTwo() {
        for (int j = 0; j < 10000; j++) {
            System.out.println("j = " + j);
        }
    }


    @Test
    public void contextLoads() {
        for (int i = 43; i < 46; i++) {
            Book book = new Book();
            book.setIsbn("121312" + i);
            book.setAuthor("Jason" + i);
            book.setName("《高等数学必修》" + i);
            book.setPages(150 + i);
            book.setPrice(15d + i);
            book.setPublish("北京邮电出版社分社" + i);
            book.setSize(i);
            book.setTranslate("翻译者" + i);
            book.setType("文化");
            book.setPublishTime(new Date());
            bookService.addBook(book);
        }
    }
}
