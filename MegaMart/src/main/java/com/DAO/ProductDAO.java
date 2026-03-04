package com.DAO;

import java.util.List;
import com.model.ProductModel;

public interface ProductDAO {

	public String insertProduct(ProductModel p);

	public String updateProduct(ProductModel p);

	public String deleteProduct(int id);

	public ProductModel getProductById(int id);

	public List<ProductModel> getAllProducts();

}