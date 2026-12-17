# Airport Management System

Java 21 web application for passenger airport access, terminal operations, flight information, itinerary management, check-in, boarding passes, and notifications.

## Build

The application targets Tomcat 9 and the `javax.servlet` API. Build the WAR with:

```sh
mvn --batch-mode clean verify
```

The Maven build runs unit tests, SpotBugs, and the OWASP Dependency-Check scan. It packages `target/airport-management-system.war`. Set `AIRPORT_DB_URL`, `AIRPORT_DB_USERNAME`, `AIRPORT_DB_PASSWORD`, `AIRPORT_ADMIN_PIN`, and `AIRPORT_ADMIN_PASSWORD` in the runtime environment before starting the application. Never commit real credentials; `.env.example` lists the variable names without values.

## SQA process

- Use Jira project [SCRUM](https://hasssaomar50.atlassian.net/jira/software/projects/SCRUM/boards/1).
- Use branches named `SCRUM-<number>/<short-description>` and include the issue key in commits and PR titles.
- Open a pull request to `main`, complete the checklist, and request a review from a different contributor.
- The [SQA Plan](docs/SQA_PLAN.md) defines coding standards, severity, DoD, workflow, and metrics.
- The [repository administrator setup](docs/REPOSITORY_ADMIN_SETUP.md) documents SonarCloud and branch protection requirements.
- See [RCA](docs/DEFECT_RCA_TEMPLATE.md), [process audit log](docs/PROCESS_COMPLIANCE_AUDIT.md), and [metrics/reporting](docs/QUALITY_METRICS.md).

CI is not considered enforced until the SQA status check is required by `main` branch protection and SonarCloud credentials/configuration are present. See [administrator setup](docs/REPOSITORY_ADMIN_SETUP.md).
