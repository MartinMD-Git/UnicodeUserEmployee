package org.example.useremployee1.config;

import org.example.useremployee1.model.Employee;
import org.example.useremployee1.model.Gender;
import org.example.useremployee1.model.Unicode;
import org.example.useremployee1.model.User;
import org.example.useremployee1.repositories.EmployeeRepository;
import org.example.useremployee1.repositories.UnicodeRepository;
import org.example.useremployee1.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
public class InitData implements CommandLineRunner {

    @Autowired
    UserRepository userRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    private UnicodeRepository unicodeRepository;


    @Override
    public void run(String... args) {
        Set<Character> chars = Set.of('A', 'B', 'C', 'Æ', 'Ø', 'Å');
        for (char c : chars) {
            int code = (int) c;
            Unicode u = new Unicode(code, c, "Favorit bogstav: " + c);
            repository.save(u);
        }
    }



    }

}
