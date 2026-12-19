package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO;

import java.math.BigDecimal;

public record AccountDepositDTO(String IBAN, BigDecimal amount) {
}
