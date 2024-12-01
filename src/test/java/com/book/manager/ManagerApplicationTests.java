package com.book.manager;

import com.book.manager.dao.BookMapper;
import com.book.manager.dao.UsersMapper;
import com.book.manager.entity.Book;
import com.book.manager.entity.Users;
import com.book.manager.repos.BookRepository;
import com.book.manager.service.BookService;
import com.book.manager.service.UserService;
//import org.junit.Test;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;


@SpringBootTest
public class ManagerApplicationTests {

	@Autowired
	private BookService bookService;

	@Autowired
	private UsersMapper usersMapper;


	@Test
	public void contextLoads() {
		for (int i = 40; i < 42; i++) {
			Book book = new Book();
			book.setIsbn("121312"+i);
			book.setAuthor("Jason"+i);
			book.setName("《高等数学必修》"+i);
			book.setPages(150+i);
			book.setPrice(15d+i);
			book.setPublish("北京邮电出版社分社"+i);
			book.setSize(i);
			book.setTranslate("翻译者"+i);
			book.setType("文化");
			book.setPublishTime(new Date());
			bookService.addBook(book);
		}
	}
}
