package com.shopping.mallzymanagement.service;
	import java.util.List;

import com.shopping.mallzymanagement.entity.MallAdmin;

	public interface MallAdminService {

	    MallAdmin saveAdmin(MallAdmin admin);

	    List<MallAdmin> getAllAdmins();

	    MallAdmin getAdminById(Long id);

	    MallAdmin updateAdmin(Long id, MallAdmin admin);

	    void deleteAdmin(Long id);
	}
