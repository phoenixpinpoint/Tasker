package com.example.tasker.Tasks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AbstractTaskTests {

  @Test
  public void testAbstractTask() {
    AbstractTask task = new AbstractTask("Test Task", "This is a test task") {
    };
    assertEquals("Test Task", task.getName());
    assertEquals("This is a test task", task.getDescription());

    task.setName("Updated Task");
    task.setDescription("This is an updated test task");
    assertEquals("Updated Task", task.getName());
    assertEquals("This is an updated test task", task.getDescription());
  }
}
