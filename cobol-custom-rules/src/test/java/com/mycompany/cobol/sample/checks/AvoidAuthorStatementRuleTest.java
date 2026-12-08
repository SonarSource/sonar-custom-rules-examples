package com.mycompany.cobol.sample.checks;

import com.sonarsource.cobol.testing.checks.CobolCheckVerifier;
import java.io.File;
import org.junit.Test;

public class AvoidAuthorStatementRuleTest {

  private static final String DIR = "src/test/resources/checks/SRC/";

  @Test
  public void noncompliant() {
    CobolCheckVerifier.verify(new File(DIR + "AvoidAuthorStatement.cbl"), new AvoidAuthorStatementRule());
  }

  @Test
  public void compliant() {
    CobolCheckVerifier.verifyNoIssue(new File(DIR + "AvoidAuthorStatementCompliant.cbl"), new AvoidAuthorStatementRule());
  }

}
