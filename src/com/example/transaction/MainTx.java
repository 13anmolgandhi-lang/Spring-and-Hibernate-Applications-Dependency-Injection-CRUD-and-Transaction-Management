package com.example.transaction;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainTx {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(TxConfig.class);
        BankService bank = ctx.getBean(BankService.class);
        bank.transferMoney(1, 2, 500);
        ctx.close();
    }
}
