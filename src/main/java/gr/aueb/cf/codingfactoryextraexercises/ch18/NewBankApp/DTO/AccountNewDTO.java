package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO;

import java.math.BigDecimal;

public record AccountNewDTO(String IBAN, BigDecimal balance) {
}
