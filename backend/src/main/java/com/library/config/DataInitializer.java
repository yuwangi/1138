package com.library.config;

import com.library.model.Book;
import com.library.model.User;
import com.library.repository.BookRepository;
import com.library.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, BookRepository bookRepository) {
        return args -> {
            // Init Admin
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("123456"); // Plain text as requested
                admin.setRole("ADMIN");
                userRepository.save(admin);
                System.out.println("Admin user created: admin / 123456");
            }

            // Init Books
            if (bookRepository.count() == 0) {
                Book b1 = new Book();
                b1.setTitle("三体");
                b1.setAuthor("刘慈欣");
                b1.setIsbn("9787536692930");
                b1.setPublishDate(LocalDate.of(2008, 1, 15));
                b1.setDescription("地球往事三部曲的第一部");
                bookRepository.save(b1);

                Book b2 = new Book();
                b2.setTitle("活着");
                b2.setAuthor("余华");
                b2.setIsbn("9787503306920");
                b2.setPublishDate(LocalDate.of(1993, 11, 1));
                b2.setDescription("讲述了福贵的一生");
                bookRepository.save(b2);

                Book b3 = new Book();
                b3.setTitle("百年孤独");
                b3.setAuthor("加西亚·马尔克斯");
                b3.setIsbn("9787544253994");
                b3.setPublishDate(LocalDate.of(2011, 6, 1));
                b3.setDescription("魔幻现实主义文学代表作");
                bookRepository.save(b3);
                
                System.out.println("Sample books initialized.");
            }
        };
    }
}
