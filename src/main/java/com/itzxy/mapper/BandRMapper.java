package com.itzxy.mapper;

import com.itzxy.pojo.UserBorrowingBooks;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface  BandRMapper {

    List<UserBorrowingBooks> check(String userName);

    void borrow(String userName, Integer id);

    void returnOne(String userId, String bookId);

    int checkstock(Integer id);

    List<UserBorrowingBooks> checkAll();
}
