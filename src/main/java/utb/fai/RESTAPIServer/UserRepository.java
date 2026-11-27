package utb.fai.RESTAPIServer;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import utb.fai.RESTAPIServer.MyUser;

@Repository
public interface UserRepository extends JpaRepository<MyUser, Long> {
    List<MyUser> findUserByName(String name);
    List<MyUser> findUserByEmail(String email);
    List<MyUser> findUserByPhoneNumber(String phoneNumber);
}