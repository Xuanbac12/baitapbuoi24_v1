package crm_app10_v1.services;

import java.util.List;

import crm_app10_v1.repository.RoleRepository;
import entity.Role;

public class RoleServices {
   
	private RoleRepository roleRepository = new RoleRepository();
	public List<Role> getAllRole(){
		return roleRepository.findAll();
	}
}
