package com.northwind.ledger.core;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class LedgerEntry {
  @Id private String id;
  private String accountId;
  private BigDecimal amount;
  private Instant postedAt;

  public String getId() { return id; }
  public String getAccountId() { return accountId; }
  public BigDecimal getAmount() { return amount; }
  public Instant getPostedAt() { return postedAt; }
}
