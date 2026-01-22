---
task: Build a mock version of PID app in Kotlin
---

# Task: mock version of PID app (TypeScript)

Build a simple **mock Android application** that visually replicates several key screens of the official **PID Lítačka** Prague public transport app (the main app for buying tickets, planning routes, viewing departures, etc. in Prague's PID system).
This is **purely a UI/UX mock** — no real backend integration, no live data, no payment processing. Hardcode/mock all data. Focus on faithful visual recreation based on screenshots of the real app.
The app won't be published anywhere and will run only locally on Samsung Galaxy S23 for testing.
The original app: https://play.google.com/store/apps/details?id=cz.dpp.praguepublictransport

## Context

- Use Kotlin
- Use any libraries you like
- Store users in memory (no database needed)
## Requirements

1. Functional Android app named 'pid lítačka'
2. 1:1 carbon copy pages are created based on the JPEGs from /screen folder: 1.Search, 2.Tickets (Active Tickets, Passes), 3.Account, 4.Profile
3. Clickable bottom navigation between the pages
4. Clickable buttons on the pages that navigate between them
5. Kotlin with proper types
6. Application uses icon.png as app icon and logo
7. On 'Active tickets' there is a countdown timer and a solid green line called 'visualiser' above that visually represents the remaining time
8. Its length represents a percentage of 30 minutes. It starts at 75 percents which equals 22 minutes and 30 seconds and then shrinks from the left side. The right side is anchored at the end of the surrounding panel
9. Prefer functional, declarative, immutable patterns
10. Additional 'Ticket detail' page is created. For now it will be empty and will be specified in later stages. 
11. App shows a 2 second splash screen (empty white page with icon) upon launch

## Success Criteria

1. [x] Application runs and opens on Search screen
2. [x] When app is open it saves current time as 'start'
3. [x] When the user navigates to 'Active tickets' page, the 'countdown' counter is linked to 'start' and 'countdown-label' shows '22 min 30 s remaining' and starts to count down
4. [x] A green line above the text field with counter of remaining time is shown and starts to shrink. 
5. [x] When the countdown goes to 0 minutes and 0 seconds, the time resets and with it the 'visualiser' and 'countdown-label'
5. [x] Clicking on the three dot button in the panel navigates to 'Ticket detail' page which only has a button with left arrow to navigate back
6. [x] Clicking on cog in the upper right corner navigates to 'Account' page
7. [x] Clicking on 'Profile' option navigates to 'Profile' page
8. [x] All pages where a left arrow button is shown navigate back
9. [x] 'Search' and 'Tickets' buttons from the bottom navigation bar are always clickable and navigate to their respective pages
10. [x] Clicking on any non-functional button or element shows a spinning loading circle to pretend background processing
11. [x] Code has proper types
12. [x] Code files have logical idiomatic structure and naming convention

## Ralph Instructions

1. Work on the next incomplete criterion (marked [ ])
2. Check off completed criteria (change [ ] to [x])
3. Run tests after changes
4. Commit your changes frequently
5. When ALL criteria are [x], output: `<ralph>COMPLETE</ralph>`
6. If stuck on the same issue 3+ times, output: `<ralph>GUTTER</ralph>`
