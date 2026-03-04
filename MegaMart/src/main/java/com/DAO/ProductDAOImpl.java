package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.ProductModel;
import com.utility.DBConnection;

public class ProductDAOImpl implements ProductDAO {

	@Override
	public String insertProduct(ProductModel p) {

		String status = "fail";

		try {

			Connection con = new DBConnection().getConnection();

			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO products(name,price,quantity) VALUES(?,?,?)");

			ps.setString(1, p.getName());
			ps.setDouble(2, p.getPrice());
			ps.setInt(3, p.getQuantity());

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
	public String updateProduct(ProductModel p) {

		String status = "fail";

		try {

			Connection con = new DBConnection().getConnection();

			PreparedStatement ps = con.prepareStatement(
					"UPDATE products SET name=?, price=?, quantity=? WHERE product_id=?");

			ps.setString(1, p.getName());
			ps.setDouble(2, p.getPrice());
			ps.setInt(3, p.getQuantity());
			ps.setInt(4, p.getProductId());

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
	public String deleteProduct(int id) {

		String status = "fail";

		try {

			Connection con = new DBConnection().getConnection();

			PreparedStatement ps = con.prepareStatement(
					"DELETE FROM products WHERE product_id=?");

			ps.setInt(1, id);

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
	public ProductModel getProductById(int id) {

		ProductModel p = null;

		try {

			Connection con = new DBConnection().getConnection();

			PreparedStatement ps = con.prepareStatement(
					"SELECT * FROM products WHERE product_id=?");

			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				p = new ProductModel();

				p.setProductId(rs.getInt("product_id"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getDouble("price"));
				p.setQuantity(rs.getInt("quantity"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return p;
	}

	@Override
	public List<ProductModel> getAllProducts() {

		List<ProductModel> list = new ArrayList<>();

		try {

			Connection con = new DBConnection().getConnection();

			PreparedStatement ps = con.prepareStatement(
					"SELECT * FROM products");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				ProductModel p = new ProductModel();

				p.setProductId(rs.getInt("product_id"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getDouble("price"));
				p.setQuantity(rs.getInt("quantity"));

				list.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
}