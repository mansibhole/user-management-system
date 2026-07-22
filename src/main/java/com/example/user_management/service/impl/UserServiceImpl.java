package com.example.user_management.service.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.user_management.entity.Role;
import com.example.user_management.entity.User;
import com.example.user_management.repository.UserRepository;
import com.example.user_management.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User updateUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // =============================
    // BULK UPLOAD
    // =============================

    @Override
    public void uploadUsers(MultipartFile file) throws IOException {

        String fileName = file.getOriginalFilename().toLowerCase();

        if (fileName.endsWith(".csv") || fileName.endsWith(".txt")) {

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(file.getInputStream()));

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("firstName"))
                    continue;

                String[] data = line.split(",");

                User user = new User();

                user.setFirstName(data[0]);
                user.setLastName(data[1]);
                user.setEmail(data[2]);

                user.setPassword(
                        passwordEncoder.encode(data[3]));

                user.setRole(
                        Role.valueOf(data[4].toUpperCase()));

                if (userRepository.findByEmail(user.getEmail()).isEmpty()) {
                    userRepository.save(user);
                }
            }

            reader.close();

        }

        else if (fileName.endsWith(".xlsx")) {

            Workbook workbook =
                    new XSSFWorkbook(file.getInputStream());

            Sheet sheet = workbook.getSheetAt(0);

            boolean firstRow = true;

            for (Row row : sheet) {

                if (firstRow) {
                    firstRow = false;
                    continue;
                }

                User user = new User();

                user.setFirstName(
                        row.getCell(0).getStringCellValue());

                user.setLastName(
                        row.getCell(1).getStringCellValue());

                user.setEmail(
                        row.getCell(2).getStringCellValue());

                user.setPassword(
                        passwordEncoder.encode(
                                row.getCell(3).getStringCellValue()));

                user.setRole(
                        Role.valueOf(
                                row.getCell(4)
                                        .getStringCellValue()
                                        .toUpperCase()));

                if (userRepository.findByEmail(user.getEmail()).isEmpty()) {
    userRepository.save(user);
}

            workbook.close();
        }
    }
    }
}