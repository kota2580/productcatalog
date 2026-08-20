package com.example.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.bean.ProductBean;
import com.example.entity.ProductEntity;

@Repository
public class ProductDAOWrapper{
	
	@Autowired 
	private ProductDAO productDAO;
	
	public List<ProductBean> getAllProducts()
	{ 
		List<ProductEntity> entityList=productDAO.findAll();
		List<ProductBean> beanList=new ArrayList<>();
		
		if(entityList==null || entityList.isEmpty())
		{ 
			return beanList;
		}
		
		for(ProductEntity entity:entityList)
		{
			ProductBean bean=new ProductBean();
			BeanUtils.copyProperties(entity,bean);
			beanList.add(bean);
		}
		return beanList;
	}
	
	public ProductBean addProduct(ProductBean bean)
	{
		ProductEntity entity=new ProductEntity();
		BeanUtils.copyProperties(bean, entity);
		ProductEntity savedEntity=productDAO.save(entity);
		ProductBean retBean=new ProductBean();
		BeanUtils.copyProperties(savedEntity, retBean);
		return retBean; 
	}
	
	public ProductBean getProductById(Integer id)
	{
		Optional<ProductEntity> optional=productDAO.findById(id);
		if(optional.isPresent())
		{
			ProductBean bean=new ProductBean();
			BeanUtils.copyProperties(optional.get(), bean);
			return bean;
		}
		return null;
	}
	
	public ProductBean updateProduct(ProductBean bean)
	{
		Optional<ProductEntity> optional=productDAO.findById(bean.getProductId());
		if(optional.isPresent())
		{
			ProductEntity entityToBeUpdated= optional.get();
			BeanUtils.copyProperties(bean, entityToBeUpdated);
			ProductEntity updatedEntity=productDAO.save(entityToBeUpdated);
			ProductBean updatedBean=new ProductBean();
			BeanUtils.copyProperties(updatedEntity, updatedBean);
			return updatedBean; 
		}
		else
		{
			return null;
		}
	}
	
	public boolean deleteProduct(Integer id)
	{
	    Optional<ProductEntity> optional = productDAO.findById(id);

	    if(optional.isPresent())
	    {
	        productDAO.deleteById(id);
	        return true;
	    }

	    return false;
	}
}
