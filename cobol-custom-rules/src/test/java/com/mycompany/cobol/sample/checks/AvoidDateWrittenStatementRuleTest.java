package com.mycompany.cobol.sample.checks;

import com.sonarsource.cobol.testing.checks.CobolCheckVerifier;
import java.io.File;
import org.junit.Test;

public class AvoidDateWrittenStatementRuleTest {

  private static final String DIR = "src/test/resources/checks/SRC/";

  @Test
  public void noncompliant() {
    CobolCheckVerifier.verify(new File(DIR + "AvoidDateWrittenStatement.cbl"), new AvoidDateWrittenStatementRule());
  }

  @Test
  public void compliant() {
    CobolCheckVerifier.verifyNoIssue(new File(DIR + "AvoidDateWrittenStatementCompliant.cbl"), new AvoidDateWrittenStatementRule());
  }

}
