package com.northwind.reports;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NightlyReportJob implements Job {
  private static final Logger log = LoggerFactory.getLogger(NightlyReportJob.class);

  @Override
  public void execute(JobExecutionContext context) {
    File target = new File(context.getMergedJobDataMap().getString("outputDir"), "nightly.csv");
    try {
      FileUtils.writeStringToFile(target, "account,amount\n", "UTF-8");
      log.info("wrote {}", target);
    } catch (IOException e) {
      log.error("nightly report failed", e);
    }
  }
}
