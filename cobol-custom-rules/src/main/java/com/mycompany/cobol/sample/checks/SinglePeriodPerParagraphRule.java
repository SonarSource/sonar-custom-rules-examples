package com.mycompany.cobol.sample.checks;

import com.sonar.sslr.api.AstNode;
import com.sonarsource.cobol.api.CobolSpecialCharacter;
import com.sonarsource.cobol.api.ast.CobolCheck;
import java.util.ArrayList;
import java.util.List;
import org.sonar.check.Priority;
import org.sonar.check.Rule;

/**
 * AST shape of a paragraph (verified on analyzer 5.11):
 * <pre>
 * paragraph
 *   paragraphName
 *   DOTCHAR            &lt;- ends the paragraph header ("MAIN-PARA.")
 *   statement DOTCHAR  &lt;- one DOTCHAR per sentence, repeated
 *   statement DOTCHAR
 * </pre>
 * A consecutive period ("STOP RUN..") shows up as two adjacent DOTCHAR children.
 * The rule allows exactly one period in the paragraph body, at its very end.
 */
@Rule(
  key = "SinglePeriodPerParagraph",
  name = "Only one period should be used at the end of each COBOL paragraph",
  priority = Priority.MINOR,
  tags = {"convention"})
public class SinglePeriodPerParagraphRule extends CobolCheck {

  @Override
  public void init() {
    subscribeTo(getCobolGrammar().paragraph);
  }

  @Override
  public void visitNode(AstNode paragraph) {
    List<AstNode> periods = new ArrayList<>();
    boolean headerPeriodSkipped = false;
    for (AstNode child : paragraph.getChildren()) {
      if (!child.is(CobolSpecialCharacter.DOTCHAR)) {
        continue;
      }
      if (headerPeriodSkipped) {
        periods.add(child);
      } else {
        headerPeriodSkipped = true;
      }
    }
    if (periods.size() < 2) {
      return;
    }

    AstNode last = periods.get(periods.size() - 1);
    for (AstNode period : periods.subList(0, periods.size() - 1)) {
      AstNode next = period.getNextSibling();
      String message = next != null && next.is(CobolSpecialCharacter.DOTCHAR)
        ? "Remove this duplicate period."
        : "Remove this period: only one period is allowed, at the end of the paragraph.";
      reportIssue(message).on(period).addSecondary("Paragraph ends here").on(last);
    }
  }

}
