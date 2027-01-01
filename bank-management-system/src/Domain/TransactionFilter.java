package Domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionFilter {
    private Integer accountId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String category;
    private String status;
    private String type;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;

    public TransactionFilter(Integer accountId, LocalDateTime startDate, LocalDateTime endDate, String category,
            String status,
            String type, BigDecimal minAmount, BigDecimal maxAmount) {
        this.accountId = accountId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.category = category;
        this.status = status;
        this.type = type;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String getCatogery() {
        return category;
    }

    public void setCatogery(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }

    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }

}
