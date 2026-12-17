# Quality metrics and dashboard specification

Use one reporting window per release or sprint. Publish the period, project scope, query/filter, numerator, denominator, exclusions, and data source with every metric. Do not compare unlike windows.

| Metric | Definition | Source / calculation | Review |
| --- | --- | --- | --- |
| Code smells | Maintainability issues reported by the analyzer | SonarCloud issues, grouped by severity and new/overall code | Each PR and sprint |
| Technical debt ratio | Estimated remediation effort divided by development effort (use Sonar's definition consistently) | SonarCloud maintainability rating/debt data | Each release |
| Defect density | Confirmed defects divided by one fixed size measure (KLOC or story points) | Jira Bugs / agreed release scope | Each release; record denominator and reopen policy |
| Defect removal efficiency | Pre-release defects ÷ (pre-release defects + escaped defects) × 100 | Jira created/detected stage fields and post-release defect filter | Each release |
| Escaped defects | Confirmed defects first detected after release, by severity | Jira Bugs with detected-in = production and release field | Weekly after release |
| MTTR | Median elapsed time from confirmed defect report to verified fix | Jira issue timestamps or changelog; report median and sample size | Each sprint/release |
| Cycle time | Elapsed time from In Progress to Done | Jira status history | Each sprint |
| Lead time | Elapsed time from Ready/To Do to Done | Jira status history; define start consistently | Each sprint |
| PR compliance | Merged PRs with Jira key, independent approval, passing required checks | GitHub PR and Actions metadata | Every sprint audit |

## Defect removal efficiency example

If a release has 18 confirmed defects found before release and 2 escaped afterward, DRE = 18 ÷ (18 + 2) × 100 = 90%. Exclude duplicates and non-defects using a documented Jira resolution policy. Do not count unresolved reports as confirmed defects.

## Dashboard panels

1. Jira open Bugs by severity, status, and age.
2. Jira Critical/High defects missing RCA or missing verification evidence.
3. Escaped defects by release and severity; MTTR trend.
4. Cycle time and lead time trend with median, range, and sample size.
5. SonarCloud code smells, technical debt ratio, new-code ratings, and coverage.
6. PR compliance: Jira-key coverage, independent review coverage, CI pass rate, and exceptions.

Jira dashboards and SonarCloud links must be added by an administrator and exported with the reporting period visible. Keep metric data anonymized for peer comparisons; individual contribution evidence remains in Git/Jira author history as required by the project.
