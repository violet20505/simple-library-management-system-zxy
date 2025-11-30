package com.itzxy.mapper;

import com.itzxy.pojo.Book;
import com.itzxy.pojo.Result;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface BookMapper {

    /**
     * 书籍总数
     * @return
     */
/*
    @Select("select count(*) from library.book")
    public long count();
*/

    /**
     * 分页条件查询获取数据
     * @param start
     * @param pageSize
     * @return
     */

    public List<Book> select(Integer start, Integer pageSize,String bookName,String category,String author);
    public long count(String bookName,String category,String author);


    void delete(List<Integer> ids);

    void add(Book book);

    Book selectById(Integer id);

    void update(Book book);
}












