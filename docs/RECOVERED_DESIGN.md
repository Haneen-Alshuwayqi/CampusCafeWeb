# Recovered design (original version, tag v3.0-baseline)

`recovered_design.png` shows the classes of the original system and how they depend on each other.
It was recovered from the 32 Java source files (class declarations, fields, imports and method calls), not from the old documents.
Classes with the same role are shown in one box (for example Coffee, Tea, Sandwich). `recovered_design.dot` is the Graphviz source.

Arrows:
- solid line with a hollow triangle: extends
- dashed line with a hollow triangle: implements
- solid line with an open arrow: has a reference to (field)
- dashed line with an open arrow: creates or uses
- `ItemList` (added by CR-4) is not in this diagram because it did not exist in the original.
