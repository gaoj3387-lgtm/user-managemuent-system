package co.jp.netwisdom.utils;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import cn.key.dao.BookInfoDAO;
import cn.key.dbManager.JdbcTemplate;

public class Test3 {
	public static void main(String[] args) {
		//Spring的调用方式 
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
		BookInfoDAO helloWorld = (BookInfoDAO) ctx.getBean("bookInfoDAO");
		System.out.println(helloWorld.getClass());
		System.out.println(helloWorld.getName());
		System.out.println(helloWorld.getTemplate().getClass());
		//dao.save(new BookInfo());
	}
}
