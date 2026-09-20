package com.huungan.shopapp.services;

import com.huungan.shopapp.dtos.UpdateUserDTO;
import com.huungan.shopapp.dtos.UserDTO;
import com.huungan.shopapp.exceptions.DataNotFoundException;
import com.huungan.shopapp.models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IUserService {
    User createUser(UserDTO userDTO) throws Exception;

    String login(String phoneNumber, String password, Long roleId) throws Exception;

    User getUserDetailsFromToken(String token) throws Exception;
    User getUserDetailsFromRefreshToken(String refreshToken) throws Exception;
    Page<User> findAll(String keyword, Pageable pageable) throws Exception;

    User updateUser(long id ,UpdateUserDTO updateUserDTO) throws Exception;

    void resetPassword(Long id, String newPassword) throws DataNotFoundException;

    void enableOrBlock(Long userId, Boolean active) throws DataNotFoundException;
}
