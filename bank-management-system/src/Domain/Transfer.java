package Domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transfer {
    private int transferId;
    private int senderAccount;
    private int receiverAccount;
    private BigDecimal transferAmount;
    private String status;
    private LocalDateTime transferredAt;

    public Transfer(int transferId, int senderAccount, int receiverAccount, BigDecimal transferAmount, String status,
            LocalDateTime transferredAt) {
        this.transferId = transferId;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
        this.transferAmount = transferAmount;
        this.status = status;
        this.transferredAt = transferredAt;
    }

    public int getTransferId() {
        return transferId;
    }

    public void setTransferId(int transferId) {
        this.transferId = transferId;
    }

    public int getSenderAccount() {
        return senderAccount;
    }

    public void setSenderAccount(int senderAccount) {
        this.senderAccount = senderAccount;
    }

    public int getReceiverAccount() {
        return receiverAccount;
    }

    public void setReceiverAccount(int receiverAccount) {
        this.receiverAccount = receiverAccount;
    }

    public BigDecimal getTransferAmount() {
        return transferAmount;
    }

    public void setTransferAmount(BigDecimal transferAmount) {
        this.transferAmount = transferAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTransferredAt() {
        return transferredAt;
    }

    public void setTransferredAt(LocalDateTime transferredAt) {
        this.transferredAt = transferredAt;
    }

}