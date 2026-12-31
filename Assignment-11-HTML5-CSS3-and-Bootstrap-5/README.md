# Assignment 11 — HTML5, CSS3, and Bootstrap 5

## 1. Assignment Title
**Assignment 11 — Semantic HTML5, CSS3 Box Model, Flexbox/Grid & Bootstrap 5**

## 2. Objective
Build a responsive, accessible student profile and course registration page using semantic HTML5 landmarks, CSS3 box model styling, Flexbox navigation, CSS Grid + Bootstrap 5 responsive grid layout, and media queries tested at mobile and desktop viewports.

## 3. Original Problem Statement
1. Build a semantic student profile page using `header`, `nav`, `main`, `section`, `article`, and `footer` where appropriate.
2. Create a registration form with labels and suitable input types.
3. Style the page using the CSS box model and responsive media queries.
4. Use Flexbox for navigation and Grid or Bootstrap grid for the main layout.
5. Test the page at mobile and desktop viewport widths and correct layout problems.

*Submission:* Submit HTML/CSS files and screenshots at two viewport sizes. Include a short accessibility checklist.

## 4. Concepts Covered
- **Semantic HTML5:** `<header>`, `<nav>`, `<main>`, `<section>`, `<article>`, `<footer>`, `<dl>/<dt>/<dd>`.
- **Form Semantics:** Explicit `<label for="...">`, `text`, `email`, `select`, `number` (`min`/`max`/`step`), `date`, `url`, `checkbox`.
- **CSS3 Box Model:** `box-sizing: border-box`, `padding`, `border`, `margin`, `border-radius`.
- **Layout:** Flexbox (`.header-inner`, `.nav-list`), CSS Grid (`.profile-stats`, `.course-grid`), and Bootstrap 5 12-column grid (`.row`, `.col-12 col-lg-5`, `.col-12 col-lg-7`).
- **Responsive Design:** `@media (max-width: 768px)` stacking header/nav and collapsing multi-column grids to single column.

## 5. Technologies Used
- **Markup & Styling:** HTML5, CSS3, Bootstrap `5.3.3` (CDN)

## 6. Folder Structure
```text
Assignment-11-HTML5-CSS3-and-Bootstrap-5/
├── README.md
├── accessibility-checklist.md
├── index.html
├── styles.css
└── evidence/
    ├── desktop-1280px.png
    └── mobile-375px.png
```

## 7. Implementation Details
- **[`index.html`](index.html):** Semantic student portal with skip-to-content link, profile summary, enrolled courses, and registration form.
- **[`styles.css`](styles.css):** Custom box-model cards, Flexbox header/nav, CSS Grid sub-layouts, and mobile media queries (`<= 768px`).
- **[`accessibility-checklist.md`](accessibility-checklist.md):** WCAG-aligned semantic and keyboard accessibility checklist.

## 8. How to Execute the Project
Open [`index.html`](index.html) directly in any modern browser, or serve the folder locally:

```powershell
python -m http.server 8080
```

## 9. Sample Input and Output
Screenshots captured with headless Chrome at both viewports:

- **Desktop (`1280px`):** [`evidence/desktop-1280px.png`](evidence/desktop-1280px.png)
- **Mobile (`375px`):** [`evidence/mobile-375px.png`](evidence/mobile-375px.png)

## 10. Testing Details
- Verified desktop (`1280x900`) renders a clean 2-column Bootstrap grid (`5/7` split) with 3-column stats and 2-column course grid.
- Verified mobile (`375px`) stacks header/navigation, collapses stats and courses to 1-column, and added `min-width: 0` + `overflow-wrap: break-word` on `.profile-header` to ensure long subtitle text wraps cleanly.

## 11. Learning Outcomes
- Combining Bootstrap's responsive grid for macro page layout with CSS Grid/Flexbox for micro components gives clean, maintainable responsiveness.
- Testing at real mobile widths catches flex-child text-wrapping issues (`min-width: 0`) early.
