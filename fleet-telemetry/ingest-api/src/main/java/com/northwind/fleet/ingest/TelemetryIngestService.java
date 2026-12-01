package com.northwind.fleet.ingest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.hibernate.SessionFactory;

public class TelemetryIngestService {
  private final SessionFactory sessionFactory;
  private final ObjectMapper mapper = new ObjectMapper();
  private final CloseableHttpClient http = HttpClients.createDefault();

  public TelemetryIngestService(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  public void ingest(String rawEvent) throws IOException {
    JsonNode event = mapper.readTree(rawEvent);
    sessionFactory.inTransaction(session -> session.persist(TelemetryEvent.from(event)));
    HttpPost forward = new HttpPost("https://fleet-analytics.internal.example/events");
    forward.setEntity(new StringEntity(rawEvent));
    http.execute(forward, response -> null);
  }
}
