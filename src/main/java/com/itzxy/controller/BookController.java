package com.itzxy.controller;

import com.itzxy.pojo.Book;
import com.itzxy.pojo.PageBean;
import com.itzxy.pojo.Result;
import com.itzxy.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 书籍管理controller
 */
@RestController
public class BookController {


    @Autowired
    private BookService bookService;

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    /**
     * 书籍条件查询
     * @param page
     * @param pageSize
     * @param bookName
     * @param category
     * @param author
     * @return
     */
    @GetMapping("/api/books")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String bookName,String category,String author) {
        logger.info("分页查询，参数：{}，{},{},{},{}", page, pageSize, bookName, category, author);

        //service查询
        PageBean pageBean=bookService.page(page,pageSize,bookName,category,author);

        return Result.success(pageBean);
    }

    /**
     * 删除书籍
     * @param ids
     * @return
     */
    @DeleteMapping("api/manager/books/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        logger.info("批量删除，ids{}",ids);
        bookService.delete(ids);
        return Result.success();
    }

    /**
     * 增加书籍
     * @param book
     * @return
     */
    @PostMapping("api/manager/books")
    public Result add(@RequestBody Book book){
        logger.info("新增书籍{}",book);
        bookService.add(book);
        return Result.success();
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    @GetMapping("api/manager/books/{id}")
    public Result getById(@PathVariable Integer id){
        Book book = bookService.seletById(id);
        return Result.success(book);
    }

    /**
     * 修改书籍
     * @param book
     * @return
     */
    @PutMapping("api/manager/books")
    public Result update(@RequestBody Book book){
        logger.info("修改信息{}",book);
        Book book1 =bookService.update(book);
        return Result.success();
    }
















}
