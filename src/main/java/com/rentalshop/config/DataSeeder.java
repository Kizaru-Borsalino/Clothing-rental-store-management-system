package com.rentalshop.config;

import com.rentalshop.entity.Account;
import com.rentalshop.entity.AccountRole;
import com.rentalshop.entity.Category;
import com.rentalshop.entity.Clothing;
import com.rentalshop.entity.Customer;
import com.rentalshop.entity.Employee;
import com.rentalshop.entity.RecordStatus;
import com.rentalshop.repository.AccountRepository;
import com.rentalshop.repository.CategoryRepository;
import com.rentalshop.repository.ClothingRepository;
import com.rentalshop.repository.CustomerRepository;
import com.rentalshop.repository.EmployeeRepository;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(AccountRepository accountRepository,
                               EmployeeRepository employeeRepository,
                               CustomerRepository customerRepository,
                               CategoryRepository categoryRepository,
                               ClothingRepository clothingRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            seedStaffIfMissing(accountRepository, employeeRepository, passwordEncoder,
                    "staff", "Nhân viên demo 1", "0900000001");
            seedStaffIfMissing(accountRepository, employeeRepository, passwordEncoder,
                    "staff2", "Nhân viên demo 2", "0900000003");

            if (!accountRepository.existsByUsername("customer")) {
                Account customerAccount = new Account();
                customerAccount.setUsername("customer");
                customerAccount.setPassword(passwordEncoder.encode("123456"));
                customerAccount.setRole(AccountRole.ROLE_CUSTOMER);
                customerAccount.setStatus(RecordStatus.ACTIVE);
                customerAccount = accountRepository.save(customerAccount);

                Customer customer = new Customer();
                customer.setAccount(customerAccount);
                customer.setFullName("Khách hàng demo");
                customer.setPhone("0900000002");
                customer.setCitizenId("079999999999");
                customer.setAddress("Bình Dương");
                customerRepository.save(customer);
            }

            Map<String, Category> categories = new HashMap<>();
            if (categoryRepository.count() == 0) {
                categories.put("Áo dài", saveCategory(categoryRepository, "Áo dài", "Trang phục truyền thống cho thuê"));
                categories.put("Đồ du lịch", saveCategory(categoryRepository, "Đồ du lịch", "Trang phục đi chơi, chụp ảnh, picnic"));
                categories.put("Đồ trang trọng", saveCategory(categoryRepository, "Đồ trang trọng", "Trang phục dự tiệc, sự kiện, lễ cưới"));
            } else {
                for (Category category : categoryRepository.findAll()) {
                    categories.put(category.getName(), category);
                }
            }

            if (clothingRepository.count() == 0 && !categories.isEmpty()) {
                saveClothing(clothingRepository, categories.get("Áo dài"), "Áo dài đỏ", "M", "Đỏ",
                        "250000", "1200000", "900000", 5, "Mới 95%");
                saveClothing(clothingRepository, categories.get("Áo dài"), "Áo dài lục", "L", "Lục",
                        "260000", "1250000", "920000", 6, "Mới 97%");
                saveClothing(clothingRepository, categories.get("Áo dài"), "Áo dài đen", "L", "Đen",
                        "90000", "950000", "900000", 6, "97%");
                saveClothing(clothingRepository, categories.get("Đồ du lịch"), "Váy cưới", "M", "Trắng",
                        "300000", "1800000", "1300000", 2, "Sẵn sàng cho thuê");
            }
        };
    }

    private void seedStaffIfMissing(AccountRepository accountRepository,
                                    EmployeeRepository employeeRepository,
                                    PasswordEncoder passwordEncoder,
                                    String username,
                                    String fullName,
                                    String phone) {
        if (accountRepository.existsByUsername(username)) {
            return;
        }
        Account account = new Account();
        account.setUsername(username);
        account.setPassword(passwordEncoder.encode("123456"));
        account.setRole(AccountRole.ROLE_STAFF);
        account.setStatus(RecordStatus.ACTIVE);
        account = accountRepository.save(account);

        Employee employee = new Employee();
        employee.setAccount(account);
        employee.setFullName(fullName);
        employee.setGender("Nam");
        employee.setPhone(phone);
        employee.setAddress("TP.HCM");
        employee.setPosition("Nhân viên cửa hàng");
        employeeRepository.save(employee);
    }

    private Category saveCategory(CategoryRepository categoryRepository, String name, String description) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        category.setStatus(RecordStatus.ACTIVE);
        return categoryRepository.save(category);
    }

    private void saveClothing(ClothingRepository clothingRepository,
                              Category category,
                              String name,
                              String size,
                              String color,
                              String rentalPrice,
                              String originalValue,
                              String compensationValue,
                              int quantity,
                              String condition) {
        if (category == null) {
            return;
        }
        Clothing clothing = new Clothing();
        clothing.setCategory(category);
        clothing.setName(name);
        clothing.setSize(size);
        clothing.setColor(color);
        clothing.setRentalPrice(new BigDecimal(rentalPrice));
        clothing.setOriginalValue(new BigDecimal(originalValue));
        clothing.setCompensationValue(new BigDecimal(compensationValue));
        clothing.setTotalQuantity(quantity);
        clothing.setCondition(condition);
        clothing.setStatus(RecordStatus.ACTIVE);
        clothingRepository.save(clothing);
    }
}
