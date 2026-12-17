# Defect root-cause analysis

Copy into the Jira Bug or a linked Quality Task for every Critical/High defect.

## Incident

- **Jira key:** SCRUM-___
- **Severity / priority:**
- **Affected release/build:**
- **Detected in:** development / QA / staging / production
- **Environment:**
- **Customer impact and time window:**
- **Detection and mitigation times:**
- **Evidence links:**

## Five Whys

1. Why did the user-visible failure occur?
2. Why was the contributing condition present?
3. Why did design or implementation allow it?
4. Why did tests or review fail to detect it?
5. What process or system condition allowed the earlier gaps?

## Root cause and contributors

- **Primary technical cause:**
- **Contributing factors:** requirement / design / code / test coverage / review / environment / dependency / monitoring / other
- **Why existing controls did not prevent or detect it:**
- **Fishbone link (if used):**

## Corrective and preventive actions

| Action | Type (containment/correction/prevention) | Jira key | Owner | Due date | Verification evidence | Status |
| --- | --- | --- | --- | --- | --- | --- |
|  |  |  |  |  |  |  |

## Closure review

- [ ] Fix reviewed and merged through protected PR.
- [ ] Original reproduction now passes.
- [ ] Related regression cases pass.
- [ ] Monitoring/documentation/process control updated where needed.
- [ ] SQA reviewer accepts the corrective actions.
