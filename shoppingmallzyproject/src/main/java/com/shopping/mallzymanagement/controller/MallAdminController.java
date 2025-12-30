package com.shopping.mallzymanagement.controller;
	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

import com.shopping.mallzymanagement.entity.MallAdmin;
import com.shopping.mallzymanagement.service.MallAdminService;

	@RestController
	@RequestMapping("/api/admins")
	@CrossOrigin(origins = "*")
	public class MallAdminController {

	    @Autowired
	    private MallAdminService service;

	    // POST
	    @PostMapping
	    public MallAdmin createAdmin(@RequestBody MallAdmin admin) {
	    	System.out.print("POST API HIT");
	        return service.saveAdmin(admin);
	    }

	    // GET All
	    @GetMapping
	    public List<MallAdmin> getAllAdmins() {
	        return service.getAllAdmins();
	    }

	    // GET By ID
	    @GetMapping("/{id}")
	    public MallAdmin getAdminById(@PathVariable Long id) {
	        return service.getAdminById(id);
	    }

	    // PUT
	    @PutMapping("/{id}")
	    public MallAdmin updateAdmin(@PathVariable Long id, @RequestBody MallAdmin admin) {
	        return service.updateAdmin(id, admin);
	    }

	    // DELETE
	    @DeleteMapping("/{id}")
	    public String deleteAdmin(@PathVariable Long id) {
	        service.deleteAdmin(id);
	        return "Mall Admin deleted successfully";
	    }
	    @GetMapping("/test")
	    public String test() {
	        return "MallAdmin Controller Working";
	    }
	}



