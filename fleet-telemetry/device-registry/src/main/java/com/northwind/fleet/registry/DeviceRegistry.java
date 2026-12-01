package com.northwind.fleet.registry;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.io.InputStream;
import java.time.Duration;
import java.util.Map;
import org.yaml.snakeyaml.Yaml;

public class DeviceRegistry {
  private final Cache<String, Map<String, Object>> devices =
      CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(30)).build();

  public void load(InputStream manifest) {
    Map<String, Map<String, Object>> parsed = new Yaml().load(manifest);
    parsed.forEach(devices::put);
  }

  public Map<String, Object> lookup(String deviceId) {
    return devices.getIfPresent(deviceId);
  }
}
