## v2.3.5
* LDLib2 now requires Kotlin for Forge instead of bundling the Kotlin standard library
* Fixed menus without a modular UI reading and writing LDLib2's initial UI data when opened
* Fixed fluid slots putting the emptied or filled container into the inventory instead of keeping it on the cursor
* Fixed clicks on parts of a UI outside its main panel, such as floating windows, counting as clicks outside the GUI and throwing the held item
* Fixed EMI recipe and usage lookups missing slots a UI creates while shown in a recipe, such as a multiblock preview's block variants
* Fixed single-item recipe slots opening EMI's ingredient list instead of the item's recipes
* Fixed an unreadable entry in a UI sync packet corrupting the rest of the packet; the packet is now dropped there and the sync value logged
* Fixed a crash when an element had a server tick listener in only one event phase
* Fluid slot tooltips now format amounts with thousands separators
* Backported changes from upstream v2.2.49
  * Added copying and pasting graph nodes between graph views through the game's shared clipboard; nodes the target graph cannot hold are skipped with a notice, and pasted variables reuse one with the same id, or the same name and type, before a new one is made
  * Added a custom font setting to editors (Settings > Appearance) that overrides the theme's fonts everywhere but in code editors, and `StyleOrigin.USER` with `new Stylesheet(rules, StyleOrigin.USER)` for stylesheets of user preferences, which beat any theme rule but not values set from code
  * Added a draggable width and zoom buttons, styleable in LSS, to the item library's description panel
  * Added descriptions to graph variables, shown on their nodes
  * Added `TransformGizmo#setOnDragStart` and `setOnDragEnd`, which is told whether the drag was cancelled
  * Improved curve and gradient sampling to allocate nothing per sample
  * Fixed Paste missing from the graph and UI editor context menus once the copied node was deselected (#85)
  * Fixed switching an editor's theme after cancelling its settings leaving the old theme applied as well
  * Fixed a gizmo drag released outside the scene editor never ending
  * Fixed `ExplicitCubicBezierCurve2` sampling 2D curves at the wrong X whenever their handles are not evenly spaced, and 3D `PerlinNoise` offsetting its seed along X instead of Z
  * Fixed the item library popup opening under a dialog
  * Fixed missing Chinese translations and untranslated resource provider names
