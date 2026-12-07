# AI Use Documentation

## 2026-12-06 — Initial instructions and GuildLog

### Exact initial user prompt

```text
For this project, we need to make the actual source code based on what it looks like the tests expect. I need to make the ones for Creature, GuildLog, NotificationAdapter, PackageSeal, and DeliveryTest. Importantly, all AI use must be completely documented, so you need to document my exact prompt and what you did in the code and told me. You can make a file called AI_USE_DOCUMENTATION.md for this and only append to this file without overwriting previous documentation. I will tell you what to make for each of the classes we need to make, and then we can run the tests and fix any remaining issues. Don't start writing the code yet.
```

### Exact initial assistant response

```text
Understood. I won’t write code yet. Send your instructions for the first class when you’re ready.

When work begins, I’ll record your exact prompts, my code changes, and my responses in `AI_USE_DOCUMENTATION.md`, appending to any existing documentation without overwriting it. We’ll implement the requested classes first, then run the tests and fix remaining issues.
```

### Exact GuildLog user prompt

```text
for GuildLog, we need a static method that returns a static instance guildLog. GuildLog must contain an ArrayList of Strings and we need to be able to use the guildLog instance to record(String string) and have that string appended to the array list. The ArrayList should be accessible from .entries(), and you should not be able to modify the array directly (So we return a copy). Adding to the array list should not accept null and should throw a null pointer exception at the start of the method. GuildLog should have a clear() method that just calls clear() on the arraylist
```

### Exact assistant progress messages

```text
I’ll check the project instructions and GuildLog tests, implement the class, and append your exact prompts and a record of my changes and responses to `AI_USE_DOCUMENTATION.md`.
```

```text
The tests expect `getInstance()` and `size()`, and require `entries()` to return an unmodifiable list. I’ll return an unmodifiable copy to meet both that expectation and your requirement. I’ll leave test execution until the requested classes are ready.
```

### Work performed by AI

- Inspected the project layout, pom.xml, and src/test/java/edu/oop/guild/log/GuildLogTest.java; searched for applicable AGENTS.md instructions and existing AI documentation. None were found.
- Attempted a read-only git status check, which failed because Git could not change to the configured parent directory. No Git changes were made.
- Created src/main/java/edu/oop/guild/log/GuildLog.java in package edu.oop.guild.log.
- Implemented a final singleton class with a private constructor, a private static final GuildLog named guildLog, and public static getInstance().
- Added a private final ArrayList<String>. record(String string) first calls Objects.requireNonNull(string), then appends the string.
- entries() returns List.copyOf(entries), an unmodifiable snapshot that protects the internal list and satisfies the supplied test's UnsupportedOperationException expectation.
- Added size() because the supplied tests require it, and clear() that calls entries.clear().
- Did not modify tests or implement the other requested classes. Tests were not run, following the user's sequence of implementing the classes first.
- Created this documentation using append-only Add-Content; future entries must also be appended.

### Exact assistant final response

```text
Implemented `GuildLog` with `getInstance()`, null rejection, an unmodifiable copy from `entries()`, `size()`, and `clear()`.

Appended your exact prompts, my responses, and implementation details to `AI_USE_DOCUMENTATION.md`. Tests have not been run yet.
```

## 2026-12-06 — Creature and DeliveryRequest

### Exact user prompt

```text
For creature, implement the correct names, carrying capacities, and realm types for the specified creatures. implement canCarry() and make it use the carrying capacity. Make canCarry throw a null pointer if null is passed instad of a DeliveryRequest. Also make the delivery request class exist. It looks right now like maybe its just a record, but it could be used in future classes beyond that so im not sure.
```

### Exact assistant progress messages

```text
I’ll inspect the creature and delivery request tests, implement the expected behavior, and append your exact prompt and my work to the AI use documentation.
```

```text
The tests specify Nimbus the Cloud Dragon (80 kg, SKY) and Grumble the Tunnel Mole (30 kg, UNDERGROUND). Carrying also requires the destination realm to match. I’ll use an immutable `DeliveryRequest` class with the getters and validation the tests expect; other classes can use it without needing inheritance.
```

### Work performed by AI

- Read CreatureTest.java, DeliveryRequestTest.java, EnumLabelTest.java, README.md, and existing AI documentation. Searched factory and delivery planner tests for related usages.
- Created creature/Creature.java as an interface with name(), carryingCapacityKg(), nativeRealm(), and a shared default canCarry(DeliveryRequest). The first statement rejects null using Objects.requireNonNull; carrying requires weight at or below capacity and matching destination/native realms.
- Created creature/CloudDragon.java with name Nimbus the Cloud Dragon, capacity 80 kg, and native realm SKY.
- Created creature/TunnelMole.java with name Grumble the Tunnel Mole, capacity 30 kg, and native realm UNDERGROUND.
- Created model/DeliveryRequest.java as a final immutable class with private final fields, a five-argument constructor, getPackageType(), getWeightKg(), getDistanceLeagues(), getDestinationRealm(), and isFragile(). Null package type or destination throws NullPointerException; nonpositive weight or distance throws IllegalArgumentException. A normal class provides the getter names expected by the tests. Records can also be used by future classes, but their generated accessor names would differ.
- Created the required model/PackageType.java and model/RealmType.java enum dependencies, including labels and display names specified by EnumLabelTest: FOOD (Snack crate), POTION (Potion case), ARTIFACT (Ancient artifact), SKY (Sky Kingdom), UNDERGROUND (Underground Market).
- All source paths above are under src/main/java/edu/oop/guild/. No existing source or test files were modified.
- Appended this entry using Add-Content, preserving previous documentation. Tests were not run, consistent with implementing the requested classes before running tests.

### Exact assistant final response

```text
Implemented `Creature`, `CloudDragon`, `TunnelMole`, and immutable `DeliveryRequest`, plus the required enums.

`canCarry()` checks capacity and realm, and rejects null. `DeliveryRequest` includes the expected getters and input validation.

Appended your exact prompt, my responses, and changes to `AI_USE_DOCUMENTATION.md`. Tests have not been run yet.
```
