package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bean.ProductBean;
import com.example.dao.ProductDAOWrapper;
import com.example.entity.ProductEntity;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductDAOWrapper productDAOWrapper;

	@Override
	public List<ProductBean> getAllProducts() { 
		return productDAOWrapper.getAllProducts();
	}
 
	@Override
	public ProductBean addProduct(ProductBean bean) {
		return productDAOWrapper.addProduct(bean); 
	}

	@Override
	public ProductBean getProductById(Integer id) {
		return productDAOWrapper.getProductById(id);
	}

	@Override
	public ProductBean updateProduct(ProductBean bean) {
		return productDAOWrapper.updateProduct(bean);
	}

	@Override
	public boolean deleteProduct(Integer id) {
		return productDAOWrapper.deleteProduct(id);
	}    
	
}