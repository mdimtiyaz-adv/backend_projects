package Domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Card {
    private int cardId;
    private int accountId;
    private String cardNumber;
    private LocalDateTime createdDate;
    private LocalDate expiryDate;
    private String cardStatus;

    public Card(int cardId, int accountId, String cardNumber, LocalDateTime createdDate, LocalDate expiryDate,
            String cardStatus) {
        this.cardId = cardId;
        this.accountId = accountId;
        this.cardNumber = cardNumber;
        this.createdDate = createdDate;
        this.expiryDate = expiryDate;
        this.cardStatus = cardStatus;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(String cardStatus) {
        this.cardStatus = cardStatus;
    }

}
