package com.example.transaction;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Service;

@Service
public class BankService {
    @Autowired
    private LocalSessionFactoryBean factory;

    public void transferMoney(int fromId, int toId, double amount) {
        Session session = factory.getObject().openSession();
        Transaction tx = session.beginTransaction();
        Account from = session.get(Account.class, fromId);
        Account to = session.get(Account.class, toId);
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        session.update(from);
        session.update(to);
        tx.commit();
        session.close();
    }
}
