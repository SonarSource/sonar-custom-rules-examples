package com.mycompany.cobol.sample.checks;

import com.sonar.sslr.api.AstNode;
import com.sonarsource.cobol.api.ast.CobolCheck;
import org.sonar.check.Priority;
import org.sonar.check.Rule;

@Rule(
  key = "AvoidDateWrittenStatement",
  name = "DATE-WRITTEN paragraphs should not be used in COBOL programs",
  priority = Priority.MINOR,
  tags = {"convention", "obsolete"})
public class AvoidDateWrittenStatementRule extends CobolCheck {

  @Override
  public void init() {
    subscribeTo(getCobolGrammar().dateWrittenParagraph);
  }

  @Override
  public void visitNode(AstNode dateWrittenParagraph) {
    reportIssue("Remove this DATE-WRITTEN paragraph.").on(dateWrittenParagraph);
  }

}
