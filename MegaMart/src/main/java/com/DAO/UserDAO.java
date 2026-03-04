package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.LoginModel;
import com.model.UserModel;
import com.utility.DBConnection;

public class UserDAO implements UserDAOInterface {

	@Override
	public String insertUser(UserModel u) {

		String status = "fail";
		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = new DBConnection().getConnection();

			ps = con.prepareStatement(
			"INSERT INTO users(name,email,mobile,password,address) VALUES(?,?,?,?,?)");

			ps.setString(1, u.getName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getMobile());
			ps.setString(4, u.getPassword());
			ps.setString(5, u.getAddress());

			int n = ps.executeUpdate();

			if (n > 0) {
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	@Override
	public UserModel selectUser(LoginModel lm) {

		UserModel user = null;

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			con = new DBConnection().getConnection();

			ps = con.prepareStatement(
			"SELECT * FROM users WHERE email=? AND password=?");

			ps.setString(1, lm.getEmail());
			ps.setString(2, lm.getPassword());

			rs = ps.executeQuery();

			if (rs.next()) {

				user = new UserModel();

				user.setUserId(rs.getInt("user_id"));
				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email"));
				user.setRole(rs.getString("role"));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}
}