package com.itzxy.service;

import com.itzxy.pojo.Book;
import com.itzxy.pojo.PageBean;
import com.itzxy.pojo.Result;
import com.itzxy.pojo.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface BookService {
    /**
     * 分页查询service层
     * @param page
     * @param pageSize
     * @return
     */
    PageBean page(Integer page, Integer pageSize,  String bookName,String category,String author);

    /**
     * 批量删除（管理员）
     * @param ids
     */
    void delete(List<Integer> ids);

    void add(Book book);

    Book seletById(Integer id);

    Book update(Book book);


}










