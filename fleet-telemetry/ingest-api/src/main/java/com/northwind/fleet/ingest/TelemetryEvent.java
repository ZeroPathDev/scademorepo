package com.northwind.fleet.ingest;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class TelemetryEvent {
  @Id private String id;
  private String deviceId;
  private String payload;

  public static TelemetryEvent from(JsonNode node) {
    TelemetryEvent event = new TelemetryEvent();
    event.id = node.path("id").asText();
    event.deviceId = node.path("deviceId").asText();
    event.payload = node.toString();
    return event;
  }
}
