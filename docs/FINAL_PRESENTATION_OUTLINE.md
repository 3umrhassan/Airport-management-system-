# Final presentation and live demo outline

Target: 15-minute presentation, 10-minute live demo, and 10-minute discussion.

## Presentation (15 minutes)

| Slide | Time | Content / evidence |
| --- | ---: | --- |
| 1. Product and quality goals | 1 min | Airport project scope, users, and out-of-scope items |
| 2. SQA plan | 2 min | DoR/DoD, coding standards, severity scale, branch rules |
| 3. Jira workflow | 2 min | To Do → In Progress → In Review → QA Gate → Done; required Bug fields |
| 4. GitHub traceability | 2 min | Jira-key branch, commit, PR, independent review, issue development panel |
| 5. CI and static analysis | 2 min | Pull request workflow, test/build result, dependency scan, Sonar quality gate |
| 6. Defect RCA | 2 min | One real high-impact defect, Five Whys/Fishbone, prevention action |
| 7. Audit and metrics | 2 min | Audit sample and metric definitions, period, denominators, dashboard exports |
| 8. Lessons and next steps | 2 min | Remaining admin dependencies, limitations, improvement plan |

## Live demo (10 minutes)

1. Open a Jira issue and show its acceptance criteria, severity/environment where relevant, and current status.
2. Create or select a branch containing the issue key; show a linked commit and PR.
3. Show the PR template, non-author review, resolved conversations, and required status check.
4. Demonstrate a failing CI check blocking merge, then use a passing run as evidence. Do not merge a deliberately broken change.
5. Show the Jira development panel with the branch/PR, issue transition to QA Gate/Done, and a test/RCA evidence link.
6. Open the SonarCloud dashboard and Jira metrics dashboard for the same reporting window.

## Q&A preparation

Be prepared to explain why severity differs from priority, how DRE is calculated, how an RCA prevents recurrence, how the quality gate fails closed when configuration is missing, and which team member authored/reviewed each linked change. Keep screenshots or saved run links available in case a live external service is unavailable.
