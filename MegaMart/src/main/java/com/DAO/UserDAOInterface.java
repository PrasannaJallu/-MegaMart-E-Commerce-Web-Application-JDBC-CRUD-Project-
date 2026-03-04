package com.DAO;

import com.model.LoginModel;
import com.model.UserModel;

public interface UserDAOInterface {

	public String insertUser(UserModel u);

	public UserModel selectUser(LoginModel lm);

}