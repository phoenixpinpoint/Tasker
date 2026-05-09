package com.example.tasker.Tasks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Abstract Task Class for which to build upon.
 * 
 * @author Adam Guthrie
 */

abstract class AbstractTask {
  protected String name;
  protected String description;

  protected static final Logger LOGGER = LoggerFactory.getLogger(AbstractTask.class);

  public AbstractTask(String name, String description) {
    this.name = name;
    this.description = description;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public void setName(String name) {
    LOGGER.info("Setting task name to: {}", name);
    this.name = name;
  }

  public void setDescription(String description) {
    LOGGER.info("Setting task description to: {}", description);
    this.description = description;
  }
}
