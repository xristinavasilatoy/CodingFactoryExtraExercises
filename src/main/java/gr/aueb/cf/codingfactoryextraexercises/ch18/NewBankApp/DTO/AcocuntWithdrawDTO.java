package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO;

import java.math.BigDecimal;

public record AcocuntWithdrawDTO(String IBAN, BigDecimal amount) {
}
