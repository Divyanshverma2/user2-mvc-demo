package com.user2.sevice;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user2.model.User2;
import com.user2.repository.User2Repository;

@Service
public class User2Service {
@Autowired
private User2Repository user2Repository;

public User2 save(User2 user2) {
User2 suser2=user2Repository.save(user2);
return suser2;
}

public List<User2> showuser2Datials() {
	List<User2> nuser2=user2Repository.findAll();	
	return nuser2;
}

public User2 getUser2ById(Long id) {
Optional<User2> opUser2=user2Repository.findById(id);
User2 user2=opUser2.get();
	return user2;
}

public User2 updateUser2(User2 user2) {
User2 suser2=user2Repository.save(user2);
return suser2;
	
}

public User2 deleteUser2(Long id) {
user2Repository.deleteById(id);
return null;
	
}

public User2 getUser2ByEmailAndPassword(String email, String password) {

	return user2Repository.getUserByEmailAndPassword(email,password);
}

public void saveUser2(User2 user2) {
	user2Repository.save(user2);
	
}

public User2 findByEmail(String email) {
return user2Repository.findByEmail(email);
}

public void updatePassword(Object user2) {
}
}