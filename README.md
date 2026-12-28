# Hospital Management System - Test Results

| Test Scenario | Input | Expected Result | Actual Result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | Create 3 patients and 3 doctors in Main | Unique IDs across both subclasses (1 to 6) | IDs assigned 1, 2, 3 for patients and 4, 5, 6 for doctors |
| Invalid name, age or salary | `new Patient("", -5, "Flu", -100)` and `setAge(150)` | Safe constructor default (`Unknown`, `0`) or unchanged existing value | Constructor set `Unknown` and `0`; invalid `setAge` kept existing age |
| Charge 2000 to balance 5000 | Menu `6`, ID `1`, amount `2000` (on balance `5000`) | Balance becomes `7000` | Charge added; new balance displayed as `7000.0` |
| Pay 3000 from balance 7000 | Menu `7`, ID `1`, amount `3000` (on balance `7000`) | Balance becomes `4000` | Payment successful; new balance displayed as `4000.0` |
| Pay 5000 from balance 4000 | Menu `7`, ID `1`, amount `5000` (on balance `4000`) | Rejected; balance unchanged | Printed "Payment failed."; balance stayed `4000.0` |
| Zero, negative or nonfinite amount | Menu `6` with `0`, `-50`, and `addCharge(Double.POSITIVE_INFINITY)` | Rejected; balance unchanged | Printed "Failed to add charge."; balance unchanged |
| Update a doctor specialization | Menu `8`, ID `6`, new specialization `"Surgery"`, then Menu `4` | Appointment displays updated value | Appointment 3 displayed `"Surgery"` instead of `"Oncology"` |
| Display department / appointment | Menu `3` and Menu `4` | Correct linked objects and owned details | Departments listed their doctors; appointments listed patient, doctor, date, time, and room |
| Unknown ID or invalid menu input | Menu `99`, `"abc"`, and Menu `5` with ID `999` | Error message; menu continues | Printed error message ("Invalid menu option." / "Person not found.") and looped back to menu |
| Select Exit | Menu `0` | Application terminates normally | Printed "Exiting." and program finished with exit code 0 |