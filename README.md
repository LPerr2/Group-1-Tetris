# TCSS305 B Tetris Final Project (group1-tetris)
## Group Members
- Harman Singh
- Lucas Perry
- Windie Le
- Shuaib Ali
## Sprint 1 Contribution
- Harman Singh - Created file menu system and initially worked on figuring out how the gridBagLayout works for the JFrame. However, we ended up not using this layout.
- Lucas Perry - Created README.md and the text label on the gui panels. Managed github and merged several branches. Lots of bugfixing and refactoring of the view package.
- Windie Le - Created the color-coded gui layout with several classes that we ultimately used for Sprint 1.
- Shuaib Ali - Created the initial guiTest with a resizeable window but due to a bug, the group opted in for a different implementation. Worked on documentation.
## Comments
- The checkstyle warnings originating from any files in the archive package should be ignored. This package contains the old and unused code that we wrote to practice making UI elements and is not used for the actual project.
- We left any warnings in the model package untouched as we are not use if we are allowed to change that code. If we are allowed to change this code, we will fix these for the next sprint submission (Sprint 2).
- PMD says to avoid declaring local variables as final but CheckStyle says to declare them final. Ignore those PMD warnings, we're prioritizing CheckStyle's warnings first.
- Our archive package contains code that we ended up not using in the Sprint 1 submission. It's an alternate implementation of the gui.
