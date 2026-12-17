# Software Quality Assurance Plan

**Project:** Airport Management System
**Jira project:** [SCRUM](https://hasssaomar50.atlassian.net/jira/software/projects/SCRUM/boards/1)
**GitHub repository:** [3umrhassan/Airport-management-system-](https://github.com/3umrhassan/Airport-management-system-)
**Plan owner:** SQA team
**Review cadence:** Every sprint and after a major incident

## 1. Purpose and quality objectives

This plan defines how the team prevents, detects, records, and audits defects in the airport web application. Quality is demonstrated through traceable Jira work, peer-reviewed pull requests, repeatable CI checks, actionable static-analysis results, and recorded test evidence. A green local build is not evidence that a production-quality gate is active; merge protection and external SonarCloud settings must also be configured.

The product scope includes passenger registration and terminal access; Domestic, International, and Cargo terminal behavior; flight schedules, status and gate management; itineraries; check-in pricing; unique boarding passes; and passenger notifications. Real biometric scanning and a real payment gateway are outside the stated scope.

## 2. Roles and independence

- **Author:** owns a Jira item, implementation, tests, evidence, and follow-up fixes.
- **Peer reviewer:** reviews correctness, security, maintainability, and tests; must not be the author.
- **QA/SQA reviewer:** checks acceptance evidence, defect classification, and QA Gate exit criteria.
- **Repository/Jira administrator:** enables required branch protection, Jira workflow and field settings, SonarCloud credentials, and integrations. The administrator must record configuration evidence; credentials stay in GitHub secrets.

Each student must author and transition their assigned Jira work and author or review GitHub pull requests under their own account. Shared accounts do not establish individual contribution.

## 3. Branch, issue, and review rules

- Start each branch from the current `main` branch.
- Name branches `SCRUM-<number>/<short-kebab-case-description>`.
- Include the same Jira key in every commit message and the pull request title, for example `SCRUM-123: reject invalid itinerary flight`.
- One Jira issue per pull request unless the issues are explicitly linked and the scope remains reviewable.
- Do not commit directly to `main`. Merge only through an approved pull request after the required review and status checks pass.
- Keep pull requests small, focused, and linked to acceptance criteria. Use the repository PR template and resolve review comments before merge.

## 4. Coding and security standards

- Use Java 21 and the existing `javax.servlet`/Tomcat 9 application contract until a migration is separately planned.
- Follow standard Java naming, four-space indentation, explicit error handling, validation at request boundaries, and single-purpose methods.
- Use prepared statements for database values. Never concatenate untrusted input into SQL.
- Keep secrets and machine-specific configuration out of source control. Use environment variables or managed secrets; provide safe local examples without real credentials.
- Avoid logging passwords, tokens, passenger personal data, or full database connection strings.
- New or changed behavior must include automated tests where practical; otherwise provide exact manual steps and evidence in Jira/PR.
- Fix new critical/high security findings before merge. Findings accepted temporarily require a Jira risk exception with owner, rationale, mitigation, and expiry.

## 5. Definition of Ready

A Jira issue is ready when it has a clear goal, acceptance criteria, issue type, priority, and (for defects) severity, root-cause category, environment, and reproducible steps. Dependencies and out-of-scope behavior are called out. The issue has an owner and an estimate appropriate to the team's planning method.

## 6. Definition of Done

A Jira issue is done only when:

1. Acceptance criteria are met and linked to code or test evidence.
2. The change is committed on a Jira-key branch and represented by a Jira-key PR.
3. A non-author peer review is complete and all blocking feedback is addressed.
4. Build, automated tests, SpotBugs, dependency vulnerability scan, and configured SonarCloud quality gate pass.
5. No unresolved Critical/High defect or unapproved security finding remains.
6. User-facing and operational documentation is updated where behavior changed.
7. Jira status, resolution, fix version (if used), and evidence are current.
8. The PR is merged through the protected workflow; QA work passes the Jira QA Gate before Done.

## 7. Defect severity and response

| Severity | Definition | Handling |
| --- | --- | --- |
| Critical | Data loss/corruption, account compromise, unsafe boarding/check-in decision, or core service unavailable for all users | Stop release; immediate triage; RCA required; retest fix and related areas |
| High | Major user journey fails for many users with no reasonable workaround, or serious security/privacy exposure | Prioritize in current sprint; RCA required; regression evidence required |
| Medium | Important feature has a reproducible failure but a workaround exists | Plan fix with owner and target sprint; test affected path |
| Low | Cosmetic, low-impact, or narrow usability issue | Prioritize with product owner; document accepted deferral |

Severity is impact, not urgency. Priority and severity are recorded separately. The QA lead may raise severity with evidence; reductions require a rationale in Jira.

## 8. Jira workflow and required data

Target flow: **To Do → In Progress → In Review → QA Gate → Done**. Reopened work returns to In Progress with a reason. A Jira administrator should configure Bug, User Story, Technical Debt, Quality Task, and Test Case issue types and require Severity, Root Cause Category, and Environment for bugs. Add transitions/validators so review and QA evidence are present before Done. If the project’s simplified board cannot expose the required workflow/fields, document the limitation and use a Jira company-managed workflow or equivalent supported configuration.

## 9. Quality checks and merge gate

The pull request workflow runs on every PR targeting `main` and on pushes to `main`. The required check is `SQA quality gate`. It builds the WAR with Java 21, runs Maven tests, runs SpotBugs at Medium threshold, scans dependencies and fails at CVSS 7 or higher, and waits for the SonarCloud quality gate. SonarCloud must enforce the team's agreed thresholds for new-code reliability, security, maintainability, and coverage. Missing required Sonar configuration fails closed so a PR cannot be mistaken for a fully gated change.

Repository administrators must protect `main` by requiring at least one approval from someone other than the author, dismissing stale approvals after new commits, requiring the `SQA quality gate` status, requiring conversation resolution, and disabling force-push and branch deletion. Configure SonarCloud project variables and secret as described in `docs/REPOSITORY_ADMIN_SETUP.md`.

## 10. Verification and defect lifecycle

Test design covers unit/service behavior, servlet request validation, database boundaries, integration behavior where a test database is available, and end-to-end passenger journeys. Use positive, negative, boundary, and regression cases. Test data must be synthetic. Record each execution's tester, date, build/commit, actual result, and evidence link. A failed case creates or links a Jira Bug with severity and environment; retest the fix and run affected regression cases.

For Critical and High defects, record a Five Whys or Fishbone RCA in Jira before closure. Include contributing process/system causes, corrective actions with owners/dates, and prevention checks. A fix alone is not a complete RCA.

## 11. Audit and metrics

At sprint end, sample all merged PRs and verify issue-key traceability, reviewer independence, check results, review resolution, and lack of direct `main` commits. Record exceptions and evidence in `docs/PROCESS_COMPLIANCE_AUDIT.md`.

Report metrics with a defined period and denominator: defect density (confirmed defects per KLOC or per story-point release, using one consistent denominator); defect removal efficiency (pre-release defects / all pre-release plus escaped defects); escaped defects (post-release defects by severity); MTTR (median time from confirmed report to verified fix); cycle time (In Progress to Done); lead time (To Do/Ready to Done); code smells and technical-debt ratio from SonarCloud. Do not compare metrics when definitions, scope, or release windows differ. Metrics identify process improvement opportunities and do not rank individual students.

## 12. Records and exceptions

Retain Jira issue history, PR reviews, CI/Sonar results, test evidence, audit logs, and RCA links with each release. An exception must identify the control, risk, approver, mitigation, owner, and expiry date. Expired exceptions return to the normal gate. Never suppress a failed check solely to make the dashboard green.
