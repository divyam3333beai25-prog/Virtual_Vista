# VIRTUALVISTA – TEST CASE EXECUTION REPORT
## Evaluation Phase 1 Testing
**Date:** November 23, 2026  
**Status:** ALL TESTS PASSED (17/17)

| Test ID | Test Scenario | Input Data | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|
| **TC01** | Display All Destinations | Menu option `1` | Shows 10 seeded destinations with rating, category, and budget | Displayed all 10 destinations in formatted table | **PASS** |
| **TC02** | Search Destination by Name | Keyword: `Jaipur` | Returns Jaipur destination card | Returned D107 Jaipur successfully | **PASS** |
| **TC03** | Search Destination by Country | Country: `France` | Returns Paris | Returned Paris (D101) | **PASS** |
| **TC04** | Search Non-existent Destination | Keyword: `Atlantis` | Shows empty message "No matching destinations found" | Displayed empty message properly | **PASS** |
| **TC05** | Filter by Category | Category: `Beach` | Returns Bali & Goa | Displayed Bali (D105) and Goa (D109) | **PASS** |
| **TC06** | Filter by Maximum Budget | Budget: `₹30000` | Returns budget-friendly destinations (Goa, Jaipur, Manali) | Displayed matching destinations | **PASS** |
| **TC07** | View Destination Details | Destination ID: `D101` | Displays Eiffel Tower, Louvre, budget, and user reviews | Displayed full profile and reviews | **PASS** |
| **TC08** | Valid User Registration | `arun` / `arun123` / `arun@gmail.com` | User added to `users.txt` | User registered and persisted | **PASS** |
| **TC09** | Invalid User Registration | Short password or duplicate username | Rejected with error prompt | Displayed appropriate validation error | **PASS** |
| **TC10** | Valid User Login | `rahul` / `rahul123` | Successful login, header updates | Logged in as rahul [USER] | **PASS** |
| **TC11** | Invalid User Login | `rahul` / `wrongpass` | Login rejected | Displayed error and preserved guest state | **PASS** |
| **TC12** | Add to Favourites | Destination: `D101` | Saved to `favourites.txt` | Bookmarked successfully | **PASS** |
| **TC13** | Prevent Duplicate Favourites | Destination: `D101` again | Informs user destination is already favourited | Duplicate prevented via `HashSet` | **PASS** |
| **TC14** | Submit Review and Rating | Rating: `5`, Comment: `Incredible place!` | Review saved to `reviews.txt`, avg rating updates | Review recorded and updated | **PASS** |
| **TC15** | Create Travel Plan | Start: `2026-12-10`, End: `2026-12-18`, Travelers: `2` | Plan saved to `travelplans.txt` | Created and listed under user plans | **PASS** |
| **TC16** | Take Cultural Quiz | 5 MCQs answered | Generates scorecard with percentage & badge | Calculated accurate score & explanations | **PASS** |
| **TC17** | Data Persistence on Restart | Exit and restart app | Data from `users.txt`, `destinations.txt`, etc. reloaded | Full state restored from files | **PASS** |
