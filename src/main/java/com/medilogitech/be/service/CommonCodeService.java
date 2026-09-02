package com.medilogitech.be.service;

import java.util.List;

import com.medilogitech.be.common.Result;
import com.medilogitech.be.domain.DetailCodeDto;
import com.medilogitech.be.domain.GrpCodeDto;



public interface CommonCodeService {

	public List<GrpCodeDto> list( String codeNm ) throws Exception;
	
	public void saveGrpCode( List<GrpCodeDto>  rows ) throws Exception;
	
    public List<DetailCodeDto> listDetail( String  codeCd ) throws Exception;
	
	public void saveDetail( List<DetailCodeDto>  rows ) throws Exception;
	
}
