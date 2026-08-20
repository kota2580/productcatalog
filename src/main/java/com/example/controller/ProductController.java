package com.example.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.bean.ProductBean;
import com.example.service.ProductServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins="*")
public class ProductController { 
	
	@Autowired
	private ProductServiceImpl productServiceImpl;
	
	 @RequestMapping(value="/getAllProducts",method=RequestMethod.GET,produces=MediaType.APPLICATION_JSON_VALUE)
	 public ResponseEntity<List<ProductBean>> getProducts()
	 {
		 List<ProductBean> returnList=productServiceImpl.getAllProducts(); 
		 
		 return new ResponseEntity<>(returnList,HttpStatus.OK);
	 }
	 
	 @RequestMapping(value="/addProduct",method=RequestMethod.POST,consumes=MediaType.APPLICATION_JSON_VALUE,produces=MediaType.APPLICATION_JSON_VALUE)
	 public ResponseEntity<?> addProduct(@Valid @RequestBody ProductBean bean, BindingResult bindingResult)
	 {
//		 if(result.hasErrors())
//		 {  
//			 StringBuilder errors=new StringBuilder();
//			 result.getAllErrors().forEach(error->errors.append(error.getDefaultMessage()).append("\n"));
//			 return new ResponseEntity<>(errors.toString(),HttpStatus.BAD_REQUEST);
//		 }
		 if (bindingResult.hasErrors()) {

		        Map<String, String> errors = new HashMap<>(); 

		        bindingResult.getFieldErrors().forEach(error -> {
		            errors.put(error.getField(), error.getDefaultMessage());
		        });

		        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		    }

		 ProductBean returnBean=productServiceImpl.addProduct(bean);
		 return new ResponseEntity<>(returnBean,HttpStatus.CREATED);
	 }
	 
	 @RequestMapping(value="/getProductById/{id}",method=RequestMethod.GET,produces=MediaType.APPLICATION_JSON_VALUE)
	 public ResponseEntity<?> getProductById(@PathVariable("id") Integer ProductId)
	 {
		 ProductBean returnBean=productServiceImpl.getProductById(ProductId);
		 if(returnBean==null)
		 {
			 return new ResponseEntity<>("Oops! product is not found!",HttpStatus.NOT_FOUND);
		 }
		 return new ResponseEntity<>(returnBean,HttpStatus.OK);
	 }
	 
	 @RequestMapping(
			    value="/updateProduct",
			    method=RequestMethod.PUT,
			    consumes=MediaType.APPLICATION_JSON_VALUE,
			    produces=MediaType.APPLICATION_JSON_VALUE
			)
			public ResponseEntity<?> updateProduct(@Valid @RequestBody ProductBean bean,
			                                       BindingResult bindingResult)
			{
			    if(bindingResult.hasErrors())
			    {
			        Map<String, String> errors = new HashMap<>();

			        bindingResult.getFieldErrors().forEach(error -> {
			            errors.put(error.getField(), error.getDefaultMessage());
			        });

			        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
			    }

			    ProductBean updatedBean = productServiceImpl.updateProduct(bean);

			    if(updatedBean == null)
			    {
			        return new ResponseEntity<>(
			            "Oops! product is not found!",
			            HttpStatus.NOT_FOUND
			        );
			    }

			    return new ResponseEntity<>(updatedBean, HttpStatus.OK);
			}
	 
	 @RequestMapping(value="/deleteProductById/{id}",method=RequestMethod.DELETE,produces=MediaType.TEXT_HTML_VALUE)
	 public ResponseEntity<String> deleteProductById(@PathVariable("id") Integer productId)
	 {
		 if(productServiceImpl.deleteProduct(productId))
		 {
			 return new ResponseEntity<>("Product Deleted Succedssfully!",HttpStatus.OK);
		 }
		 return new ResponseEntity<>("Invalid id!",HttpStatus.BAD_REQUEST);
	 }
	 	 
}

 