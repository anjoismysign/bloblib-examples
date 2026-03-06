***

# Agent Guide: Building Plugins with BlobLib

## Overview
BlobLib is a framework for Bukkit/Spigot/Paper plugins that emphasizes a **Director/Manager pattern**, built-in localization, translatable items, and a streamlined UI API.

## 1. Project Architecture
All BlobLib plugins should follow this structural hierarchy:

- **The Main Class**: Extends `BlobPlugin`.
- **The Director**: Extends `GenericManagerDirector<PluginClass>`. It acts as the central hub for all managers.
- **Managers**: Extend `GenericManager<PluginClass, DirectorClass>`. Each manager handles a specific domain (Configuration, Listeners, Data, etc.).
- **Listeners**: Implement `BlobListener` and are registered via a `ListenerManager`.

## 2. Key APIs & Usage

### 2.1. Messaging & Localization (`BlobMessage`)
BlobLib uses a key-based messaging system.
- **Usage**: `BlobMessage.by("Key").localize(player.getLocale()).modder().replace("%var%", value).get().handle(player);`
- **Automatic Handling**: `.handle(player)` automatically determines if the message is a Chat, Title, or Action Bar based on the `_lang.yml` configuration.

### 2.2. Translatable Items (`TranslatableItem`)
Items are defined in YAML and retrieved by ID.
- **Retrieval**: `TranslatableItem.by("Item.ID").localize(player).getClone();`
- **Modification**: Use `ItemStackModder.mod(itemStack).replace("%placeholder%", "value");`
- **Giving Items**: Use `PlayerUtil.giveItemToInventoryOrDrop(player, item);`

### 2.3. Inventory API (`BlobLibInventoryAPI`)
The framework provides a `selector` for creating dynamic UIs from collections.
```java
BlobLibInventoryAPI.getInstance().selector(
    player, 
    "UI Title", 
    () -> collectionOfItems, 
    selected -> { /* Click Action */ }, 
    item -> { /* Transformer to ItemStack */ }
);
```

### 2.4. Commands (`SkeramidCommands`)
BlobLib integrates with SkeramidCommands for fluent command building.
- Commands are usually registered in `onEnable` within the main class.
- Use `BukkitCommandTarget` for argument parsing (e.g., `ONLINE_PLAYERS()`).

## 3. Resource Configuration
BlobLib automatically handles specific YAML files if present in `src/main/resources`:

1.  **`<plugin>_lang.yml`**: Defines messages. Supports `Type: CHAT`, `TITLE`, or `ACTION_BAR`.
2.  **`<plugin>_sounds.yml`**: Defines custom sound identifiers used in messages or UIs.
3.  **`<plugin>_translatable_items.yml`**: Defines `ItemStack` structures (Material, Name, Lore).
4.  **`config.yml`**: Standard plugin configuration.

## 4. Implementation Patterns

### 4.1. The Director/Manager Setup
The Director should initialize all sub-managers in its constructor. Sub-managers should call `super(director)`.

### 4.2. Listener Registration
Do not use standard Bukkit listener registration. Instead:
1. Create a `ListenerManager` (extending `ListenerManager`).
2. Add instances of `BlobListener` to it using `add(new MyListener(this))`.
3. Override `checkIfShouldRegister()` in listeners to provide conditional loading.

### 4.3. The "Poker" Entity Pattern
For complex interactions, use "Logic Entities" (records or classes) that wrap a `Player` and the `Director`. This keeps the listeners thin and the logic reusable.

## 5. Coding Standards for Agents
- **Java Version**: 21+ (utilize records).
- **Maven**: Ensure `bloblib` and `paper-api` are `provided` scope.
- **Boilerplate**: Always implement `getManagerDirector()` in the main `BlobPlugin` class.
- **Nullability**: Use `@Nullable` and `@NotNull` annotations for API consistency.

## 6. Example YAML Structure
```yaml
# poke_lang.yml
Key:
  Path:
    Type: TITLE
    Title: "Hello %player%"
    BlobSound: MyCustomSound # Defined in sounds.yml
```

```yaml
# poke_translatable_items.yml
Category:
  ItemID:
    ItemStack:
      Material: DIAMOND_SWORD
      ItemName: "&bSword of %player%"
```

***
*When generating code, always prioritize the use of `BlobLib` utility classes over raw Bukkit implementations for Inventory, Messaging, and Item Management.*