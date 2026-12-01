package com.northwind.ledger.core;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LedgerEntryRepository {
  private static final Logger log = LoggerFactory.getLogger(LedgerEntryRepository.class);
  private final SessionFactory sessionFactory;
  private final ObjectMapper mapper = new ObjectMapper();

  public LedgerEntryRepository(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  public List<LedgerEntry> findByAccount(String accountId) {
    try (Session session = sessionFactory.openSession()) {
      return session
          .createQuery("from LedgerEntry e where e.accountId = :accountId order by e.postedAt", LedgerEntry.class)
          .setParameter("accountId", accountId)
          .list();
    }
  }

  public String toJson(LedgerEntry entry) throws Exception {
    log.debug("serialising entry {}", entry.getId());
    return mapper.writeValueAsString(entry);
  }
}
