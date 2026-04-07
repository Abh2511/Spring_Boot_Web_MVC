package Abhirat_13.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Abhirat_13.Repo.AddrRepo;
import Abhirat_13.Repo.EmpRepo;
import Abhirat_13.entity.Address;
import Abhirat_13.entity.Emoloyee;

@Service
public class EmployeeService 
{
	@Autowired
	private EmpRepo empRepo;
	
	
	@Autowired
	private AddrRepo addrRepo;
	
	public void getEmp() {
		
		Optional<Emoloyee> findById = empRepo.findById(1);
		if(findById.isPresent()) {
			Emoloyee empEmoloyee = findById.get();
			List<Address> addrList = empEmoloyee.getAddrList();
			System.out.println(addrList);
		}
	}
	
	public void saveEmployee()
	{
	Emoloyee e = new Emoloyee();
	e.setEname("JACK");
	e.setEsal(12000.00);
	
	Address a1 = new Address();
	a1.setCity("HYD");
	a1.setState("TG");
	a1.setCountry("INDIA");
	a1.setType("Present");
	
	Address a2 = new Address();
	a2.setCity("GNT");
	a2.setState("AP");
	a2.setCountry("INDIA");
	a2.setType("Permananet");
	
	// Association 
	a1.setEmp(e); // setting parent to child 
	a2.setEmp(e); // setting parent to child
	
	
	e.setAddrList(Arrays.asList(a1,a2)); // setting childs to parent
	
	
	// e.setAddrList(addresses);
	
	// Save Parent Record
	empRepo.save(e);
	
	
	
	}
}
