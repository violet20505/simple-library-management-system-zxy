package com.itzxy.service.impl;

import com.itzxy.mapper.BandRMapper;
import com.itzxy.pojo.UserBorrowingBooks;
import com.itzxy.service.BandRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BandRServicelmpl implements BandRService {

    @Autowired
    private BandRMapper bandRMapper;

    @Override
    public List<UserBorrowingBooks> check(String userName) {
        List<UserBorrowingBooks> userBorrowingBooks =bandRMapper.check(userName);
        return userBorrowingBooks;
    }

    @Override
    public void borrow(String userName, Integer id) {
        bandRMapper.borrow(userName,id);
    }

    @Override
    public void borrowOne(String userId, String bookId) {
        bandRMapper.returnOne(userId,bookId);
    }

    @Override
    public int checkstock(Integer id) {
        int checkstock = bandRMapper.checkstock(id);
        return checkstock;
    }

    @Override
    public List<UserBorrowingBooks> checkAll() {
        List<UserBorrowingBooks> userBorrowingBooks = bandRMapper.checkAll();
        return userBorrowingBooks;
    }
}
