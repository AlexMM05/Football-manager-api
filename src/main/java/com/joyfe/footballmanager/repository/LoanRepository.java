package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Loan;

import java.util.List;

public interface LoanRepository extends Repository<Loan, Long> {

    Long nextId();

    List<Loan> findActiveByMember(String memberId);
}
