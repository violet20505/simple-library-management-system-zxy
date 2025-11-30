package com.itzxy.controller;

import com.itzxy.pojo.Result;
import com.itzxy.pojo.User;
import com.itzxy.pojo.UserBorrowingBooks;
import com.itzxy.service.BandRService;
import com.itzxy.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class BorrowAndReturnController {
    private static Logger logger = LoggerFactory.getLogger(BorrowAndReturnController.class);

    @Autowired
    private BandRService bandRService;

    @GetMapping("/api/checks")
    public Result checks(String userName) {
        List<UserBorrowingBooks> check = bandRService.check(userName);
        Result result = Result.success(check);
        return result;
    }

    @PutMapping("/api/user/borrow")
    public Result borrow(String userName, Integer id) {
        int stock = bandRService.checkstock(id);
        if (stock > 0) {
            bandRService.borrow(userName, id);
            return Result.success();
        } else {
            return Result.error("Not enough stock");
        }
    }

    @PutMapping("/api/user/return")
    public Result returnBook(@RequestBody List<UserBorrowingBooks> userBorrowingBooks, Integer id) {
        String bookId = null;
        for (int i = 0; i < userBorrowingBooks.size(); i++) {
            if (userBorrowingBooks.get(i).getId() == id) {
                bookId = userBorrowingBooks.get(i).getBookId();
            }
        }
//         boolean flag=true;//ture：没有借一本书多次/false：借一本书多次
        String userId = userBorrowingBooks.get(0).getUserId();
//        String bookId=userBorrowingBooks.get(0).getBookId();
//        String creatime1=null;
//        String creatime2=null;
//        for (int i = 0; i < userBorrowingBooks.size(); i++) {
//            UserBorrowingBooks itemI = userBorrowingBooks.get(i);
//
//            if (itemI == null || itemI.getBookId() == null) {
//                continue;
//            }
//            // 从i+1开始对比，避免重复检查（如i=0和j=1，不再检查i=1和j=0）
//            for (int j = i + 1; j < userBorrowingBooks.size(); j++) {
//                UserBorrowingBooks itemJ = userBorrowingBooks.get(j);
//                if (itemJ == null || itemJ.getBookId() == null) {
//                    continue;
//                }
//                // 对比bookId是否相等
//                if (itemI.getBookId().equals(itemJ.getBookId())) {
//                     creatime1=itemI.getCreateTime();
//                     creatime2=itemJ.getCreateTime();
//                   flag= false;
//                }
//            }
//        }
        bandRService.borrowOne(userId, bookId);
        Result result = Result.success();
        return result;
    }

    @GetMapping("/api/manager/check")
    public List<UserBorrowingBooks> checkAll() {
        List<UserBorrowingBooks> userBorrowingBooks = bandRService.checkAll();
        return userBorrowingBooks;
    }

}
