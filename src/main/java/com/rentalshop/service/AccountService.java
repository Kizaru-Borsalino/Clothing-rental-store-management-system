package com.rentalshop.service;

import com.rentalshop.dto.RegisterRequest;
import com.rentalshop.entity.*;
import com.rentalshop.repository.AccountRepository;
import com.rentalshop.repository.CustomerRepository;
import java.math.BigDecimal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository,
                          CustomerRepository customerRepository,
                          PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void registerCustomer(RegisterRequest request) {
        if (accountRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username đã tồn tại");
        }
        if (customerRepository.existsByPhone(request.getPhone())) {
            throw new IllegalArgumentException("Số điện thoại đã tồn tại");
        }
        if (customerRepository.existsByCitizenId(request.getCitizenId())) {
            throw new IllegalArgumentException("CCCD đã tồn tại");
        }

        Account account = new Account();
        account.setUsername(request.getUsername());
        account.setPassword(passwordEncoder.encode(request.getPassword()));
        account.setRole(AccountRole.ROLE_CUSTOMER);
        account.setStatus(RecordStatus.ACTIVE);
        account = accountRepository.save(account);

        Customer customer = new Customer();
        customer.setAccount(account);
        customer.setFullName(request.getFullName());
        customer.setPhone(request.getPhone());
        customer.setCitizenId(request.getCitizenId());
        customer.setAddress(request.getAddress());
        customer.setLoyaltyPoints(BigDecimal.ZERO);
        customer.setRank(CustomerRank.NORMAL);
        customer.setStatus(RecordStatus.ACTIVE);
        customerRepository.save(customer);
    }
}
