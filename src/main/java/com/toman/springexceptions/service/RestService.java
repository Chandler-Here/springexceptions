package com.toman.springexceptions.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.toman.springexceptions.Repository.RequestRepo;
import com.toman.springexceptions.dto.ReqDto;
import com.toman.springexceptions.dto.ResDto;
import com.toman.springexceptions.exceptions.ResourceNotFoundException;
import com.toman.springexceptions.model.RestModel;

@Service
public class RestService {

    @Autowired
    private RequestRepo repo;

    public ResDto sendRequest(ReqDto reqDto){

        RestModel model = convertToEntity(reqDto);

        repo.save(model);

        return convertToResDto(model);   
    }


    public ResDto getUser(Long id){
        RestModel model = repo.findById(id).orElseThrow(() -> 
                                            new ResourceNotFoundException("user not found"));

        return convertToResDto(model);
    }

    public RestModel convertToEntity(ReqDto reqDto){

        RestModel restModel = new RestModel();

        restModel.setName(reqDto.getName());
        restModel.setAge(reqDto.getAge());
        restModel.setEmail(reqDto.getEmail());

        return restModel;
    }

    public ResDto convertToResDto(RestModel resModel){
        ResDto resDto = new ResDto();

        resDto.setAge(resModel.getAge());
        resDto.setEmail(resModel.getEmail());
        resDto.setId(resModel.getId());
        resDto.setName(resModel.getName());

        return resDto;
    }
    
}
