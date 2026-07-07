package com.nt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.model.Mobile;
import com.nt.repository.MobileRepository;

@Service
public class MobileService {

	@Autowired
	private MobileRepository mobileRepo;
	
	
	public Mobile addMobile(Mobile mobile){
		return mobileRepo.save(mobile);
	}
	
	public Optional<Mobile> showMobile(Integer id) {
		return mobileRepo.findById(id);
	}
	
	public Mobile updateMobile(Integer id,Mobile  mobile) {
		boolean existsById = mobileRepo.existsById(id);
		if(existsById)
		return mobileRepo.save(mobile);
			throw new RuntimeException("Id not matched");
	}
	
	public void deleteMobile(Integer id) {
		mobileRepo.deleteById(id);
	}
}
