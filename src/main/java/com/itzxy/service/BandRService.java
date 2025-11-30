package com.itzxy.service;

import com.itzxy.pojo.UserBorrowingBooks;

import java.util.List;

public interface BandRService {
    List<UserBorrowingBooks> check(String userName);

    void borrow(String userName, Integer bookName);

    void borrowOne(String userId, String bookId);

    int checkstock(Integer id);

    List<UserBorrowingBooks> checkAll();
}
