# SPEC: Lost & Found (A2)

A simple lost and found board for campus. A2 is the list app; A3 and A4 build on it.

## Screens (4 separate Activities, opened with `Intent`)
1. **ItemsListActivity** (launcher): a `LazyColumn` of every item. Each row shows the picture, title, id and a checkbox for the returned status. Tapping the checkbox changes the status. Tapping a row opens Item details. A `+` button opens New item.
2. **NewItemActivity**: a form to report an item (title, id, phone, location, returned).
3. **ItemDetailsActivity**: shows the selected item, with an Edit button.
4. **EditItemActivity**: every field can be changed, **including the id**. Save updates the item; Delete removes it.

Flow: `ItemsList → NewItem`, `ItemsList → ItemDetails → EditItem`.

## Item
| Field | Type |
| --- | --- |
| title | String |
| id | String (shown to the user, editable) |
| phone | String (contact phone) |
| location | String (where it was lost or found) |
| returned | Boolean |

Every item uses the same static drawable picture (no camera or gallery in A2).

Title and id are required; phone and location can be empty.
Two items cannot have the same id: New and Edit show "This ID already exists." and Save is disabled.

## Data
- An in-memory repository (Kotlin `object`). No real database: data is gone when the app closes.
- Each item also has an internal key that never changes, so editing the visible id never loses or duplicates the item.

## Acceptance checks
- A new item appears in the list after Save.
- Tapping a checkbox changes the status, and the details screen shows the same status.
- Changing an item's id in Edit updates the same row; no duplicate, no lost item.
- Saving is blocked without a title or an id, or with an id that another item has. An edited item can keep its own id.
- Deleting an item removes it from the list and returns to the list.
- `./gradlew assembleDebug` passes.
