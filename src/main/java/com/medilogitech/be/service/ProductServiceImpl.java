package com.medilogitech.be.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.ProductCategoryDto;
import com.medilogitech.be.domain.ProductDto;
import com.medilogitech.be.mapper.ProductMapper;




@Service
public class ProductServiceImpl implements  ProductService  {

	private final ProductMapper mapper;
	
	private  SequenceService sequenceService;
	
	
	 public ProductServiceImpl(
	            ProductMapper mapper,
	            SequenceService sequenceService
	    ) {
	        this.mapper = mapper;
	        this.sequenceService = sequenceService;
	    }

	
	
	/**
	 * 상품 카테고리 조회
	 *
	 * @param word
	 * @return
	 */
	public List<ProductCategoryDto> listProductCategory(String custCd)  throws Exception {
		
	
		        // 1. DB에서 평면 구조로 조회
		        List<ProductCategoryDto> list =
		        		mapper.listProductCategory(custCd);


		        // 2. 평면 구조 → Tree 구조 변환
		        return makeTree(list);
		    }


		    private List<ProductCategoryDto> makeTree(
		            List<ProductCategoryDto> list
		    ) {

		        // categoryCd를 key로 사용하는 Map
		        Map<String, ProductCategoryDto> map =
		                new HashMap<>();


		        // 모든 노드를 Map에 등록
		        for (ProductCategoryDto item : list) {

		            // children 초기화
		            item.setChildren(new ArrayList<>());

		            map.put(
		                item.getCategoryCd(),
		                item
		            );
		        }


		        // 최상위 노드
		        List<ProductCategoryDto> roots =
		                new ArrayList<>();


		        // 부모-자식 관계 연결
		        for (ProductCategoryDto item : list) {

		            String parentCd =
		                    item.getParentCd();


		            // 부모가 없으면 최상위
		            if (parentCd == null
		                    || parentCd.isBlank()) {

		                roots.add(item);

		            }
		            else {

		                // 부모 찾기
		                ProductCategoryDto parent =
		                        map.get(parentCd);


		                // 부모가 존재하면
		                if (parent != null) {

		                    parent.getChildren()
		                          .add(item);
		                }
		            }
		        }


		        return roots;
		    }
		
	
		    
    /**
	 * PRODUCT CATEGORY  신규추가, 수정, 삭제 및 저장 
	 *
	 * @param 
	 * @return
	 */
	@Transactional
	public void saveProductCategory( @RequestBody List<ProductCategoryDto> rows) throws Exception {

		
		
	    for (ProductCategoryDto row : rows) {
	    	
	    	
	        switch (row.getRowStatus()) {

		        case "I":
		        	
		        	// 거래처 일련번호 생성
					String categoryCd = sequenceService.generate("PRODUCTCATEGORY");
					row.setCategoryCd(categoryCd); 
					
	                mapper.insertProductCategory(row);
	                break;  
	        
	            case "U":
	                mapper.updateProductCategory(row);
	                break;

	            case "D":
	                mapper.deleteProductCategory(row);
	                break;
	        }
	    }
	}	    
	
	
	/**
	 * PRODUCT 조회
	 *
	 * @param word
	 * @return
	 */
	public List<ProductDto> listProduct(String categoryCd)  throws Exception {
		
		return mapper.listProduct(categoryCd);
		
	}
	
	
	/**
	 * 제품 저장 CRUD
	 *
	 * @param word
	 * @return
	 */
	@Transactional
	public void saveProduct( @RequestBody ProductDto row) throws Exception {

	     mapper.saveProduct(row);
	               
	}
	
	
	/**
	 * 제품  수정 및 삭제
	 *
	 * @param 
	 * @return
	 */
	@Transactional
	public void saveProducts( @RequestBody List<ProductDto> rows) throws Exception {

		
		
	    for (ProductDto row : rows) {
	    	
	    	
	        switch (row.getRowStatus()) {

	            case "U":
	                mapper.updateProducts(row);
	                break;

	            case "D":
	                mapper.deleteProducts(row);
	                break;
	        }
	    }
	}
	
	
	
	
	
		    
	}
	
	
	
	
 
	
	
	
	
	

