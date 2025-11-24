package se.yrgo.assignment.models;

import org.junit.jupiter.api.Test;
import se.yrgo.assignment.models.Book;
import se.yrgo.assignment.models.Customer;
import se.yrgo.assignment.models.Loan;
import se.yrgo.assignment.utilities.GenderType;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoanTest {
    //VG
    @Test
    public void testDueDate() {
        Book book = new Book(1, "Svenska 1", "A", "12345678", "", 200);
        Customer customer = new Customer("Mr", "Michael", "Smith", "1 The High Street",
                "1234","a@b.com",1, GenderType.MALE);
        Loan loan = new Loan(1, customer, book);
        LocalDate today =  LocalDate.now();
        LocalDate due = loan.getDueDate();

        assertTrue(!due.isBefore(today) && !due.isAfter(today.plusDays(14)));
    }
}
