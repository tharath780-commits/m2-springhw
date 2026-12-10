package kh.edu.istad.m2testapi.init;

import ch.qos.logback.classic.Logger;
import jakarta.annotation.PostConstruct;
import kh.edu.istad.m2testapi.model.User;
import kh.edu.istad.m2testapi.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Component
@Slf4j
public class UserInitialization {
    private final UserRepository userRepository;

    public UserInitialization(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    void init(){
        log.info("initializing user data");
        //1 create entity object
        User user1 = new User();
        user1.setName("Administrator");
        user1.setUsername("admin");
        user1.setPassword("8848");
        user1.setIsActive(true);
        User user2 = new User();
        user2.setName("Desiner");
        user2.setUsername("designery");
        user2.setPassword("8848");
        user2.setIsActive(true);
        User user3 = new User();
        user3.setName("Adminr");
        user3.setUsername("adminr");
        user3.setPassword("8848");
        user3.setIsActive(true);
        User user4 = new User();
        user4.setName("Coder");
        user4.setUsername("code");
        user4.setPassword("8848");
        user4.setIsActive(true);
        User user5 = new User();
        user5.setName("doctor");
        user5.setUsername("health");
        user5.setPassword("8848");
        user5.setIsActive(true);
        User user6 = new User();
        user6.setName("mlbb");
        user6.setUsername("ml");
        user6.setPassword("8848");
        user6.setIsActive(true);
        User user7 = new User();
        user7.setName("Docker");
        user7.setUsername("container");
        user7.setPassword("8848");
        user7.setIsActive(true);


        //2 Start saving user into database table
        if (userRepository.count() == 0
        ) {
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);
            userRepository.save(user4);
            userRepository.save(user5);
            userRepository.save(user6);
            userRepository.save(user7);

        }

    }
}
