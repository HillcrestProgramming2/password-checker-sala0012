package org.hillcrest.chapter6.password;

import static org.junit.jupiter.api.Assertions.*;

public class FeedbackGeneratorTest {
  @Test
  public void testFeedbackWeakPassword() {
    String feedback = FeedbackGenerator.generateFeedback("12345");
    assertTrue(feedback.contains("Increase the length"));
    assertTrue(feedback.contains("Add at least one uppercase"));
    assertTrue(feedback.contains("Add at least one lowercase"));
    assertTrue(feedback.contains("Include at least one special character"));
  }
  @Test
  public void testFeedbackStrongPassword() {
    String feedback = FeedbackGenerator.generateFeedback("Secure@2026");
    assertEquals("", feedback.trim());
  }

}
