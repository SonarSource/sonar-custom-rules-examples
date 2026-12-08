This example demonstrates how to write **Custom Rules** for the SonarQube Server COBOL analyzer (2026.1+).

It assumes that the JAR file of the COBOL analyzer (e.g. sonar-cobol-plugin-5.11.0.10062.jar) is available in the "lib" directory.
Copy it from `<SONARQUBE_HOME>/lib/extensions` of your server, or download it from
https://binaries.sonarsource.com/CommercialDistribution/sonar-cobol-plugin/ . Keep the version in `pom.xml` (`sonarcobol.version`) aligned.

Build with `mvn clean package`, then copy the resulting JAR of this project to `extensions/plugins` of your server and restart it.
Do not copy the analyzer jar there: the server already ships it. Then activate the rules from repository "My Custom Cobol Analyzer"
in a COBOL quality profile.

Rules included: `ForbiddenCall`, `IssueOnEachFile`, `TrivialEvaluate`, `AvoidAuthorStatement`, `AvoidDateWrittenStatement`,
`SinglePeriodPerParagraph`.

See the documentation:
- https://docs.sonarsource.com/sonarqube-server/analyzing-source-code/languages/cobol#custom-rules
- https://docs.sonarsource.com/sonarqube-server/extension-guide/adding-coding-rules
