# Repository and Jira administrator setup

This checklist is required before the SQA gate can be represented as enforced.

## GitHub

1. Add repository variable `SONAR_PROJECT_KEY` for the SonarCloud project key.
2. Add repository variable `SONAR_ORGANIZATION` for the SonarCloud organization key.
3. Add repository secret `SONAR_TOKEN` with the least-privileged SonarCloud analysis token.
4. Add `NVD_API_KEY` as a GitHub Actions secret to keep OWASP vulnerability data current without exposing the key in source.
5. Configure SonarCloud's new-code quality gate: reliability rating A, security rating A, maintainability rating A, at least 80% new-code coverage, no unreviewed security hotspots, and at most 3% duplicated new-code lines. Tune these thresholds only through a documented Jira decision.
6. Protect `main`: require a pull request, one approval from a non-author, dismiss stale approvals, require conversation resolution, and require status check `SQA quality gate`. Disable force-push and deletion.
7. Install/authorize GitHub for Atlassian for the `3umrhassan/Airport-management-system-` repository and confirm Jira development data is visible on a test issue. Use Jira keys in branch names, commits, and PR titles.
8. Verify the GitHub Actions workflow runs on a test PR. Verify a deliberately failing check blocks merge, then restore the passing version and retain the run links as evidence.

Do not paste secrets into Jira, source files, workflow YAML, chat, or PR comments. Use GitHub Settings → Secrets and variables → Actions.

## Jira

1. Confirm issue types: User Story, Bug, Technical Debt, Quality Task, and Test Case.
2. Configure Bug fields Severity, Root Cause Category, and Environment as required; make them available on create/edit/view screens.
3. Configure workflow order To Do → In Progress → In Review → QA Gate → Done, with review and QA evidence validators before Done.
4. Add the GitHub repository connection and verify development panels show linked branches, commits, and pull requests for SCRUM issues.
5. Enable the Jira MCP `delete_jira` permission only for the administrator workflow that requires cleanup; keep it off for normal users if not needed. Refresh/reconnect the agent connection and verify the delete capability before a cleanup run.
6. Create Jira/Sonar dashboards for defects by severity, RCA completion, escaped defects, DRE, MTTR, cycle/lead time, code smells, and technical debt ratio.

Record screenshots or export links for each setting in the Jira Quality Task or process audit log. Avoid recording secrets.
