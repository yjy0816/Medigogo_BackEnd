package com.medilogitech.be.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;



public interface CommonCodeMapper {

	
	public List<GrpCodeDto> list(String  codeNm) throws Exception;
	
	public  int insertGrpCode(GrpCodeDto row)  throws Exception; 
	
	public  int updateGrpCode( GrpCodeDto row) throws Exception;
	
	public  int deleteGrpCode(String GrpCodeCd) throws Exception;
	
	
    public  List<DetailCodeDto> listDetail(String  codeCd) throws Exception;
	
	public  int insertDetailCode(DetailCodeDto row)  throws Exception; 
	
	public  int updateDetailCode( DetailCodeDto row) throws Exception;
	
	public  int deleteDetailCode(DetailCodeDto row) throws Exception;
	
}
