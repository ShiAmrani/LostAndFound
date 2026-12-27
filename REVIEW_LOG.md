# Review log

Things the agent got wrong, how we noticed, and how we fixed them.
Format from lecture 1, slide 33. Written by us; the agent only formats.

<!--
## 1 · Short title
Generated:  what the agent wrote
Why wrong:  why it is wrong
Found by:   how we noticed (review question, checklist item, test, running the app)
Fix:        what we changed
Rule:       the line added to CLAUDE.md so it does not happen again
-->

## 1 · The "Returned" label did not change the checkbox
Generated:  In the New item / Edit item form, the agent put a Checkbox in a Row next to a separate Text("Returned"). Only the small box itself reacted to a tap.
Why wrong:  Tapping the word "Returned" did nothing, so the item was saved as not returned even though we thought we had checked it.
Found by:   Running the app on the emulator: we added "Red scarf", tapped the word "Returned" and saved. The list showed the item unchecked, and a screenshot of the form shows the box was still empty.
Fix:        The whole Row is one toggleable(role = Role.Checkbox), and the Checkbox gets onCheckedChange = null, so tapping the label or the box changes the value. In the retest on the emulator, "Red scarf" was saved as returned.
Rule:       A checkbox with a text label is one toggleable row: tapping the label also changes it.
