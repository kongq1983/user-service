package com.kq.uc.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kq.uc.dto.ResponseResult;
import com.kq.uc.entity.User;
import com.kq.uc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;

    /**
     * http://localhost:10000/api/users?page=1&limit=10
     * @param page
     * @param limit
     * @return
     */
    @GetMapping
    public ResponseResult<Page<User>> getUserList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit) {
        Page<User> userPage = userService.page(new Page<>(page, limit));
        return ResponseResult.success(userPage);
    }
    
    @GetMapping("/{id}")
    public ResponseResult<User> getUserById(@PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return ResponseResult.error("user.not.found");
        }
        return ResponseResult.success(user);
    }
    
    @PostMapping
    public ResponseResult<User> createUser(@RequestBody User user) {
        userService.save(user);
        return ResponseResult.success(user);
    }
    
    @PutMapping("/{id}")
    public ResponseResult<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        userService.updateById(user);
        return ResponseResult.success(user);
    }
    
    @DeleteMapping("/{id}")
    public ResponseResult<String> deleteUser(@PathVariable Long id) {
        userService.removeById(id);
        return ResponseResult.success("User deleted successfully");
    }
}