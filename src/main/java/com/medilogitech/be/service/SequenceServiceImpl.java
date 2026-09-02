package com.medilogitech.be.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.medilogitech.be.domain.SequenceDto;
import com.medilogitech.be.mapper.CustomerMapper;
import com.medilogitech.be.mapper.SequenceMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SequenceServiceImpl implements SequenceService {

    
    private final SequenceMapper mapper;
	
	
	public SequenceServiceImpl(SequenceMapper mapper) {
        this.mapper = mapper;
    }
	
	

    public String generate(String seqName) throws Exception {

        // ① 해당 행 잠금
    	SequenceDto seq =
    			mapper.selectForUpdate(seqName);

        // ② 코드 생성
        String code =
                seq.getPrefix()
                + String.format("%06d", seq.getNextVal());

        // ③ 번호 증가
        mapper.increaseSequence(seqName);

        // ④ 코드 반환
        return code;

    }

}