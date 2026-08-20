package com.example.service;

import java.util.List;
import com.example.bean.ProductBean;
import com.example.entity.ProductEntity;

public interface ProductService {
	public List<ProductBean> getAllProducts();
    public ProductBean addProduct(ProductBean bean);
    public ProductBean getProductById(Integer id);
    public ProductBean updateProduct(ProductBean bean);
    public boolean deleteProduct(Integer id);
}
