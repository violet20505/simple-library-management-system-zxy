package com.itzxy.service.impl;

import com.itzxy.mapper.BookMapper;
import com.itzxy.mapper.LoginMapper;
import com.itzxy.pojo.Book;
import com.itzxy.pojo.PageBean;
import com.itzxy.pojo.Result;
import com.itzxy.pojo.User;
import com.itzxy.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServicelmpl implements BookService {

    @Autowired
    private BookMapper bookMapper;
    @Autowired
    private LoginMapper loginMapper;

    /**
     * 查询书籍/管理即用户都可访问
     * @param page
     * @param pageSize
     * @param bookName
     * @param category
     * @param author
     * @return
     */
    @Override
    public PageBean page(Integer page, Integer pageSize,  String bookName,String category,String author) {
        //获取数据总数
        long count=bookMapper.count(bookName,category,author);//
        //pageSize的数据
        Integer start=(page-1)*pageSize;
        List<Book> bookList = bookMapper.select(start,pageSize,bookName,category,author);//
        //封装后返回总数和pageSize的数据
        PageBean pageBean=new PageBean(count,bookList);//
        return pageBean;
    }


    /**
     * 批量删除p
     * @param ids
     */
    @Override
    public void delete(List<Integer> ids) {
        bookMapper.delete(ids);
    }

    /**
     * 增加书籍
     * @param book
     */
    @Override
    public void add(Book book) {
        bookMapper.add(book);
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    @Override
    public Book seletById(Integer id) {
        Book book = bookMapper.selectById(id);
        return book;
    }

    /**
     * 修改书籍
     * @param book
     * @return
     */
    @Override
    public Book update(Book book) {
        bookMapper.update(book);
        return null;
    }


}












