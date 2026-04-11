package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.model.UserDTO;

public interface IUserService {
	 public UserDTO getUserById(int id);
	 public UserDTO storeUser(UserDTO userDTO);

}
