# Accessibility Checklist — Assignment 11

- [x] **Document Language & Title:** `<html lang="en">` and descriptive `<title>` set for screen readers.
- [x] **Semantic Landmarks:** Page structured with `<header>`, `<nav aria-label="Primary Navigation">`, `<main id="main-content">`, `<section aria-labelledby="...">`, `<article>`, and `<footer>`.
- [x] **Skip Navigation Link:** `.skip-link` allows keyboard users to jump straight to `#main-content`.
- [x] **Heading Hierarchy:** Single `<h1>` in header, followed by `<h2>` section headings (no skipped levels).
- [x] **Form Labels & Input Types:** Every `<input>` and `<select>` has an explicit `<label for="...">` and semantic HTML5 `type` (`email`, `number`, `date`, `url`, `checkbox`).
- [x] **Keyboard Focus Visibility:** `:focus-visible` outline styled on navigation links and Bootstrap focus rings preserved on form controls and buttons.
- [x] **Decorative Elements Hidden:** Initials badges (`SP`, `AS`) and asterisks use `aria-hidden="true"` so screen readers do not announce redundant characters.
- [x] **Responsive Viewport:** `<meta name="viewport" content="width=device-width, initial-scale=1.0">` and media queries prevent zoomed/clipped layouts on mobile.
