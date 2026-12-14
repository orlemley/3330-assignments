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

## 2026-12-06 — Notification adapter and DeliveryPlan

### Exact user prompt

```text
For notification adapter test, make LegacyOwlScroll'. s dispatch() do the correct string formatting. Make all of the invalid scrolls throw illegal argument exception (not null pointer). Make channel.send() plan to call something in the thing its connecting to and return its result. The method in the interface will be called send(). And the adapters will implement NotificationChannel I think. The adapter implementation can use whatever information it needs from the whole delivery plan. Make the implementation's constructor reject null and make its send() reject null too, both with null pointer exception
```

### Exact assistant progress messages

```text
I’ll inspect the notification tests and delivery plan expectations, implement the adapter behavior, and append your exact prompt and my changes to the AI use documentation.
```

```text
The tests call the legacy method `dispatchScroll()`. I’ll have `send(DeliveryPlan)` pass it the destination’s display name and the plan’s summary, then return its result. `DeliveryPlan` is also missing, so I’ll add it with the getters, summary format, and validation its tests expect.
```

### Work performed by AI

- Read NotificationAdapterTest.java, DeliveryPlanTest.java, and PackageSealTest.java and listed existing source files. Package seal code was not implemented or changed.
- Created src/main/java/edu/oop/guild/notification/LegacyOwlScroll.java. dispatchScroll(String recipient, String inscription) throws IllegalArgumentException for null or blank recipient or inscription. Valid inputs return exactly: Owl scroll sent to {recipient}: {inscription}.
- Used the method name dispatchScroll rather than dispatch because the supplied tests call dispatchScroll.
- Created notification/NotificationChannel.java with String send(DeliveryPlan plan).
- Created notification/OwlScrollNotificationAdapter.java implementing NotificationChannel. Its constructor uses Objects.requireNonNull on the legacy service. send first uses Objects.requireNonNull on the plan, then calls the wrapped service's dispatchScroll with the destination realm display name and plan.summary(), returning the service result directly.
- Created model/DeliveryPlan.java as a required missing dependency under src/main/java/edu/oop/guild/. The immutable final class stores a DeliveryRequest, Creature, sealed label, and integer price. Its constructor rejects null request, courier, or label with NullPointerException and negative price with IllegalArgumentException. Added getRequest(), getCourier(), getSealedLabel(), getPriceInCoins(), and summary(). Summary format: {courier name} delivers {sealed label} for {price} coins.
- Read back the four new source files to inspect the implementation. No tests were modified or executed, consistent with the requested implement-first sequence.
- Appended this documentation using Add-Content without replacing previous entries.

### Exact assistant final response

```text
Implemented `LegacyOwlScroll`, `NotificationChannel`, and `OwlScrollNotificationAdapter`, plus the required `DeliveryPlan` class.

Invalid scroll inputs throw `IllegalArgumentException`; null adapter dependencies and plans throw `NullPointerException`. `send()` delegates to `dispatchScroll()` and returns its result.

Appended your exact prompt, my responses, and changes to `AI_USE_DOCUMENTATION.md`. Tests have not been run yet.
```

## 2026-12-06 — PackageSeal

### Exact user prompt

```text
for PackageSeal, this should be pretty simple. Basically, I'm pretty sure that a PackageSeal actually literally has a method called apply() that is separate from Function's apply(), and when that apply method is called on a string, it returns a modified string. Seals cannot be applied to null strings and should throw a null pointer exception. And there are two specific implementations of PackageSeal that we need and they just put a certain symbol around the text of the original string.
```

### Exact assistant progress message

```text
I’ll check the seal tests, add `PackageSeal` and its two implementations, and append your exact prompt and my work to the AI use documentation.
```

### Work performed by AI

- Read PackageSealTest.java, listed existing source files, and checked the end of the existing AI documentation.
- Created src/main/java/edu/oop/guild/seal/PackageSeal.java as an interface declaring String apply(String label) and int durability(). It does not extend java.util.function.Function; apply is declared directly on PackageSeal. The tests use Function separately to select operations to check.
- Created SkyRibbonSeal.java implementing PackageSeal. apply first calls Objects.requireNonNull(label), then returns the label surrounded by cloud symbols and spaces: ☁ {label} ☁. durability() returns 7, as expected by the supplied tests.
- Created GlowStoneSeal.java implementing PackageSeal. apply first calls Objects.requireNonNull(label), then returns the label surrounded by diamond symbols and spaces: ◆ {label} ◆. durability() returns 12, as expected by the supplied tests.
- Both implementations throw NullPointerException for a null label. No existing source or test files were changed, and tests were not run, following the implement-first sequence.
- Appended this entry using Add-Content, preserving all previous documentation.

### Exact assistant final response

```text
Implemented `PackageSeal` with its own `apply(String)` method and both seals:

- `SkyRibbonSeal`: `☁ text ☁`, durability 7.
- `GlowStoneSeal`: `◆ text ◆`, durability 12.

Both reject null with `NullPointerException`. Appended your exact prompt, my response, and changes to `AI_USE_DOCUMENTATION.md`. Tests have not been run yet.
```

## 2026-12-06 — DeliveryPlanner integration

### Exact user prompt

```text
For delivery planner, i think that the planner is supposed to turn a request into an entire plan that contains that request and also extra information gotten from the other things that the planner stores.. I guess that the reason it is a cloud dragon for the first one is that that is what a sky realm factory makes. Similarly, the cloud package seal and the fact that sky kingdom is mentioned must also come from that factory. I am not sure where snack crate comes from. THe price in coins maybe comes from the standard delivery strategy, but I am not sure. Some of this is my teammates responsibility, so just make it work with what he ends up making. Clearly, during planner.plan, the guild log instance is used, and thats why its size gets to 1, and it should log the correct thing, which in this case is "Nimbus the Cloud Dragon delivers ☁ Snack crate to Sky Kingdom ☁ for 22 coins". Do the same thing for the underground ones but with their variants, or let my teammate implement those parts. Make sure that all of the invariants are handles
```

### Exact assistant progress messages

```text
I’ll check the planner tests and the factory and pricing interfaces they expect, then implement the planner to use those components. I’ll also append your exact prompt and my work to the AI use documentation.
```

```text
`Snack crate` comes from `PackageType.FOOD.label()`, and `Sky Kingdom` comes from the request’s destination realm. The factory supplies the courier and seal; the strategy supplies the price through `estimateCoins(request)`.

I’ll add the missing `RealmFactory` and `DeliveryCostStrategy` interfaces and leave their concrete implementations to your teammate. The planner will reject null dependencies or requests, reject requests the courier cannot carry, and log the summary only after it creates a valid plan.
```

```text
The planner implementation is in place, including logging only after a valid plan is created. A Java 17 compilation check is still running without output; the tests remain pending the factory and strategy implementations.
```

### Work performed by AI

- Read DeliveryPlannerTest.java, RealmFactoryTest.java, and DeliveryCostStrategyTest.java. Listed current main sources and searched for AGENTS.md instructions; none were found.
- Created src/main/java/edu/oop/guild/factory/RealmFactory.java declaring Creature createCourier() and PackageSeal createSeal(), matching the tests' factory API.
- Created src/main/java/edu/oop/guild/strategy/DeliveryCostStrategy.java declaring int estimateCoins(DeliveryRequest request), matching the tests' pricing API.
- Created src/main/java/edu/oop/guild/service/DeliveryPlanner.java. Its constructor stores the factory, strategy, and supplied GuildLog instance in private final fields, rejecting each null dependency with NullPointerException.
- plan() rejects a null request immediately. It obtains a courier from the factory and uses canCarry() to check capacity and destination compatibility; failure throws IllegalStateException before any log write.
- Builds the label from request.getPackageType().label(), " to ", and request.getDestinationRealm().displayName(). The factory's seal decorates this label, and the supplied strategy estimates its price. No concrete realm or pricing formulas are hardcoded into the planner.
- Creates a DeliveryPlan retaining the original request, courier, sealed label, and price. DeliveryPlan's existing validation rejects invalid plan fields or negative pricing before logging. Records plan.summary() exactly once in the injected log after successful plan creation, then returns the plan. Failures during courier checks, sealing, pricing, or plan creation do not write a log entry.
- Left concrete factories, factory provider, and pricing strategies for the teammate. This implementation supports either realm through those interfaces; exact prices depend on the teammate's strategies.
- Read back DeliveryPlanner.java. Attempted to compile all current main sources with javac -encoding UTF-8 --release 17 into a new temporary directory. The command produced no output after repeated checks and was interrupted with Ctrl+C; compilation success is unconfirmed. No tests were executed or changed.
- Appended this documentation with Add-Content, preserving prior entries.

### Exact assistant final response

```text
Implemented `DeliveryPlanner` using factory-provided couriers and seals, strategy pricing, and the supplied guild log. It rejects null inputs and uncarryable requests, and logs only successfully created plans.

Added the missing factory and strategy interfaces; concrete implementations remain for your teammate. Updated `AI_USE_DOCUMENTATION.md` with your exact prompt and my work.

Tests have not been run. The compilation check stalled and was stopped, so compilation is unconfirmed.
```

## 2026-12-13 — Git pull diagnosis

### Exact user prompt

```text
Why am I unable to git pull right now?
```

### Exact assistant progress message

```text
I’ll check the repository setup and Git status to find what’s blocking `git pull`.
```

### Work performed by AI

- Ran read-only Git status, remote, repository-root, command-location, and incoming-file comparisons. Initial sandbox checks failed to access the parent repository. Repeated read-only inspection outside the sandbox with approval; Git worked there.
- The repository root is C:/Projects/CMP_SC 3330/3330-assignments. main is one commit behind the locally known origin/main and can fast-forward.
- Found untracked local factory and strategy interfaces and target build outputs. The incoming commit adds the same interface paths and target files, so a pull would overwrite untracked files and Git protects them by refusing the update.
- Also observed modified documentation in this project and assignment 3; no files were discarded, stashed, committed, or pulled. Did not contact the remote, so comparison uses the existing origin/main reference.
- Running summary tool was unavailable; its attempted invocation failed before work began. No source code was changed. Appended this documentation only.

### Exact assistant final response

```text
Your local files overlap with files in the incoming commit. Git refuses to overwrite those untracked files:

- `factory/RealmFactory.java`
- `strategy/DeliveryCostStrategy.java`
- Files under `target/`

The two interfaces are ones I added earlier; your teammate’s commit now includes them too. Your branch is one commit behind `origin/main`.

The safe fix is to back up those local files, compare the interfaces, then pull. Your modified documentation should also be preserved. I haven’t changed or removed anything except appending this diagnosis to `AI_USE_DOCUMENTATION.md`.
```

## 2026-12-13 — Generated build files and duplicate interfaces

### Exact user prompt

```text
why are there target/ files on github? Also I dont need either of those java files theyre basically empty or should be empty
```

### Exact assistant progress message

```text
I’ll check how `target/` ended up in the incoming commit and remove the two local interfaces you said you don’t need.
```

### Work performed by AI

- Read the two local interfaces and searched this project for .gitignore files. Found only .idea/.gitignore, with no project .gitignore excluding target/.
- The previous incoming-commit inspection showed target/ build outputs added in origin/main. These are Maven-generated outputs that were staged and committed; the exact staging command and author's intent are unknown.
- Deleted only the two untracked local source files, src/main/java/edu/oop/guild/factory/RealmFactory.java and src/main/java/edu/oop/guild/strategy/DeliveryCostStrategy.java, as authorized. They contained interface method declarations, not implementation bodies; the teammate's incoming commit supplies replacements.
- Did not delete target/, alter Git tracking, or pull. No tests run. Running-summary tool remains unavailable. Appended this entry without overwriting prior documentation.

### Exact assistant final response

```text
`target/` contains generated Maven build files. Someone included them in a commit; they normally belong in `.gitignore`. Adding an ignore rule now won’t remove files already tracked on GitHub—those also need to be untracked in a later commit.

I removed your two local interface files so your teammate’s versions can replace them. Interfaces normally contain method declarations without bodies, so their small size is expected.

The `target/` overlap still needs resolving before pulling. Documented this exchange in `AI_USE_DOCUMENTATION.md`.
```

## 2026-12-13 — Instructions for resolving target overlap

### Exact user prompt

```text
how do I fix the target overlap?
```

### Exact assistant progress message

```text
You can move the generated `target/` folder to a temporary backup, then pull. I’ll document these instructions without moving files or running the pull.
```

### Work performed by AI

- Provided PowerShell instructions to move the local Maven target directory into a uniquely named temporary backup and then run git pull. Moving preserves existing build files while allowing Git to check out incoming tracked target files.
- Explained that preventing recurrence requires ignoring target/ and removing already tracked outputs from the Git index in a subsequent commit.
- Did not move files, change Git tracking, or run git pull. Appended documentation only.

### Exact assistant final response

Run this in PowerShell from the project folder:

```powershell
$targetBackup = Join-Path $env:TEMP ("guild-target-backup-" + [guid]::NewGuid())
Move-Item -LiteralPath .\target -Destination $targetBackup
git pull
```

This preserves your local build files in a temporary backup and clears the overlap.

To prevent it happening again, the project should add `/target/` to `.gitignore`, then run `git rm -r --cached -- target` and commit that cleanup. That removes build outputs from Git tracking while keeping local copies.

## 2026-12-13 — Pull and target cleanup

### Exact user prompt

```text
Can you do that, add target to the gitignore, commit the cleanup, and pull from github?
```

### Exact assistant progress message

```text
I’ll back up `target/`, pull the incoming changes, then add the ignore rule and commit the removal of build files from Git tracking. I’ll preserve your other changes and document the work.
```

### Work performed by AI

- Inspected Git status with approved access to the parent repository; unrelated assignment-3 documentation changes were present and left untouched.
- Moved the local generated target directory to C:/Users/blank/AppData/Local/Temp/guild-target-backup-9341a0f2-7355-4c29-8331-97f91a067f6b.
- Successfully ran git pull --ff-only, fast-forwarding from c9a22a7 to 63a6b22 and obtaining the teammate's factories, pricing strategies, and committed build outputs.
- Added project .gitignore with /target/ and prepared removal of target files from the Git index using git rm --cached; local build outputs are retained.
- Cleanup commit includes .gitignore, target index removals, and the append-only AI documentation (including previously pending documentation entries). Unrelated assignment-3 changes are excluded. No push requested or performed; no source or tests changed and no tests run for this Git-only cleanup.

### Exact assistant final response

```text
Pulled the GitHub changes, added `/target/` to `.gitignore`, and committed the cleanup. Build files remain locally but are no longer tracked.

Your original `target/` folder is backed up in the temporary directory. AI documentation was updated; unrelated changes were preserved. The cleanup commit is local and hasn’t been pushed.
```
