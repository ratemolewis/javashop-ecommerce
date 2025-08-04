package com.shopme.admin.user;

import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.data.domain.Pageable;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.annotation.Rollback;

import com.shopme.common.entity.Role;
import com.shopme.common.entity.User;

import java.util.List;


@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
public class UserRepositoryTests {
	
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private TestEntityManager entityManager;
	
	@Test
	public void testCreateNewUserWithOneRole() {
		Role roleAdmin = entityManager.find(Role.class, 1);
		User ratemo = new User("ratemo@gmail.com","    ","ratemo","lewis");
		ratemo.addRole(roleAdmin);
		
		User savedUser = repo.save(ratemo);
		assertThat(savedUser.getId()).isGreaterThan(0);
		
	}
	
	@Test
	public void testCreateNewUserWithTwoRoles() {
		User userMike = new User("mike@gmail.com","mike123","mike","obiria");
		Role roleEditor =  new Role(1);
		Role roleAssistant = new Role(5);
		
		userMike.addRole(roleEditor);
		userMike.addRole(roleAssistant);
		
		User savedUser = repo.save(userMike);
		
		assertThat(savedUser.getId()).isGreaterThan(0);
	}
	
	@Test
	public void testListAllUsers() {
		Iterable<User> listUsers = repo.findAll();
		listUsers.forEach(user -> System.out.println(user));
	}
	
	@Test
	public void testGetUserById() {
		User userName = repo.findById(1).get();
		System.out.println(userName);
		assertThat(userName).isNotNull();
	}
	
	@Test
	public void testUpdateUserDetails() {
		User userName = repo.findById(1).get();
		userName.setEnabled(true);
		userName.setEmail("javaprogrammer@gmail.com");
		
		repo.save(userName);
	}
	
	@Test
	public void testUpdateuserRoles() {
		User userMike = repo.findById(2).get();
		Role roleAdmin = new Role(1);
		Role roleEditor = new Role(4);
		
		userMike.getRoles().remove(roleAdmin);
		userMike.addRole(roleEditor);
		
		repo.save(userMike);
		
	}
	
	@Test
	public void testDeleteUser() {
		Integer userId = 2;
		repo.deleteById(userId);
		
	}
	
	@Test
	public void testGetUserByEmail() {
		String email = "abc@def.com";
		User user = repo.getUserByEmail(email);
		
		assertThat(user).isNotNull();
	}
	
	@Test
	public void testCountById() {
		Integer id = 100;
		Long countById = repo.countById(id);
		
		assertThat(countById).isNotNull().isGreaterThan(0);
	}
	
	@Test
	public void testUpdatDisabledStatus() {
		Integer id = 5;
		
		repo.updateEnabledStatus(id, false);
	}
	
	@Test
	public void testUpdatEnabledStatus() {
		Integer id = 5;
				
		repo.updateEnabledStatus(id, true);
	}
	
	@Test
	public void testListFirstPage() {
		int pageNumber = 0;
		int pageSise = 4;
		//Pageable pageable = (Pageable) PageRequest.of(pageNumber, pageSise);
		//Page<User> page = repo.findAll(pageable);
		Page<User> page = repo.findAll(PageRequest.of(pageNumber, pageSise));
		
		List<User> listUsers = page.getContent();
		
		listUsers.forEach(user -> System.out.println(user));
		
		assertThat(listUsers.size()).isEqualTo(pageSise);
		

		
	}
	
	@Test
	public void testSearchUsers() {
		String keyword = "bruce";
		
		int pageNumber = 0;
		int pageSise = 4;
	    Pageable pageable = (Pageable) PageRequest.of(pageNumber, pageSise);
		
		//Page<User> pageable = repo.findAll(PageRequest.of(pageNumber, pageSise));
		Page<User> page = repo.findAll(keyword, pageable);
		
		List<User> listUsers = page.getContent();
		
		listUsers.forEach(user -> System.out.println(user));
		
		assertThat(listUsers.size()).isGreaterThan(0);
	}
}
