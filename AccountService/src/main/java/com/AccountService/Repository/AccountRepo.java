package com.AccountService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AccountService.Entity.Account;

@Repository
public interface AccountRepo extends JpaRepository<Account, Long> {

}
