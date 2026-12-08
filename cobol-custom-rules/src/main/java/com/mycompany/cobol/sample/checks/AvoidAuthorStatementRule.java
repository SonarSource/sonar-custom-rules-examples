package com.mycompany.cobol.sample.checks;

import com.sonar.sslr.api.AstNode;
import com.sonarsource.cobol.api.ast.CobolCheck;
import org.sonar.check.Priority;
import org.sonar.check.Rule;

@Rule(
  key = "AvoidAuthorStatement",
  name = "AUTHOR statements should not be used in COBOL programs",
  priority = Priority.MINOR,
  tags = {"convention", "obsolete"})
public class AvoidAuthorStatementRule extends CobolCheck {

  @Override
  public void init() {
    subscribeTo(getCobolGrammar().authorParagraph);
  }

  @Override
  public void visitNode(AstNode authorParagraph) {
    reportIssue("Remove this AUTHOR paragraph.").on(authorParagraph);
  }

}
