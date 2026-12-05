package com.joyfe.footballmanager.mapper;

import com.joyfe.footballmanager.dto.LoanResponse;
import com.joyfe.footballmanager.model.Book;
import com.joyfe.footballmanager.model.Loan;
import com.joyfe.footballmanager.model.Member;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan, Book book, Member member) {
        return new LoanResponse(loan.id(), loan.isbn(), book.getTitle(), member.id(), member.name(),
                loan.loanDate(), loan.dueDate(), loan.returnDate(), loan.status());
    }
}
