package com.medilogitech.be.mapper;

import java.util.List;

import com.medilogitech.be.domain.CustomerDto;
import com.medilogitech.be.domain.SequenceDto;

public interface SequenceMapper {

	public  SequenceDto selectForUpdate(String seqName) throws Exception;

	public  int increaseSequence(String seqName) throws Exception;
	    
	    
	
}
