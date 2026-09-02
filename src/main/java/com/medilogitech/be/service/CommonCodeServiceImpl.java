package com.medilogitech.be.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.medilogitech.be.common.Result;
import com.medilogitech.be.common.StateCode;
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;
import com.medilogitech.be.mapper.CommonCodeMapper;


import lombok.RequiredArgsConstructor;


@Service
public class CommonCodeServiceImpl implements  CommonCodeService  {

	private final CommonCodeMapper mapper;
	
	
	public CommonCodeServiceImpl(CommonCodeMapper mapper) {
        this.mapper = mapper;
    }

	
	
	/**
	 * 공통그룹코드 조회
	 *
	 * @param word
	 * @return
	 */
	public List<GrpCodeDto> list(String  codeNm)  throws Exception {
		
		return mapper.list(codeNm);
		
	}
	
	
	/**
	 * 공통그룹코드 CRUD
	 *
	 * @param word
	 * @return
	 */
	@Transactional
	public void saveGrpCode( @RequestBody List<GrpCodeDto> rows) throws Exception {

		
		
	    for (GrpCodeDto row : rows) {
	    	
	    	
	        switch (row.getRowStatus()) {

	            case "I":
	                mapper.insertGrpCode(row);
	                break;

	            case "U":
	                mapper.updateGrpCode(row);
	                break;

	            case "D":
	                mapper.deleteGrpCode(row.getCodeCd());
	                break;
	        }
	    }
	}
	
 
	
	/**
	 * Detail코드 조회
	 *
	 * @param word
	 * @return
	 */
	public List<DetailCodeDto> listDetail(String  codeCd)  throws Exception {
		
		return mapper.listDetail(codeCd);
		
	}
	
	
	/**
	 * Detail코드 CRUD
	 *
	 * @param word
	 * @return
	 */
	@Transactional
	public void saveDetail( @RequestBody List<DetailCodeDto> rows) throws Exception {

		
		
	    for (DetailCodeDto row : rows) {
	    	
	    	
	        switch (row.getRowStatus()) {

	            case "I":
	                mapper.insertDetailCode(row);
	                break;

	            case "U":
	                mapper.updateDetailCode(row);
	                break;

	            case "D":
	                mapper.deleteDetailCode(row);
	                break;
	        }
	    }
	}
   
	
}
