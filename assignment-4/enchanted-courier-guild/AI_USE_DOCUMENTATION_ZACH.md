# AI Use Documentation

## 2026-12-12 — Specification review for model, strategy, and factory

### Exact initial user prompt

```text
You are helping me implement my portion of a Java Maven TDD project called "Enchanted Courier Guild." The JUnit 5 tests in `src/test/java` are the executable specification.

My teammate and I split the project. I am ONLY responsible for:
1. `edu.oop.guild.model` (core domain objects and enums)
2. `edu.oop.guild.strategy` (DeliveryCostStrategy interface and concrete strategy implementations using the Strategy pattern)
3. `edu.oop.guild.factory` (RealmFactory abstraction, concrete realm factories, and factory provider using the Abstract Factory pattern)

Strict rules:
- NEVER modify, delete, or weaken any files in `src/test/java`.
- Only create/edit production files under `src/main/java` in my three assigned packages above.
- If `edu.oop.guild.factory` references types from `edu.oop.guild.creature` or `edu.oop.guild.seal` that do not exist yet, STOP and ask me before creating any stubs outside my packages.
- Write clean, readable, idiomatic Java using proper encapsulation and design patterns—do not hard-code values just to pass individual tests.

Step 1: Read the relevant test files in `src/test/java` for `model`, `strategy`, and `factory`.
Step 2: Summarize the exact classes, enums, interfaces, method signatures, and validation rules required, and list any missing dependencies from my teammate's packages.
Step 3: Wait for my approval before writing any code.
```

### Work performed by AI

- Listed all files in the project and under `src/` to inspect the existing codebase structure.
- Read `README.md`, `pom.xml`, and all test files in `src/test/java/edu/oop/guild/`: `EnumLabelTest.java`, `DeliveryRequestTest.java`, `DeliveryPlanTest.java`, `DeliveryCostStrategyTest.java`, `RealmFactoryTest.java`, `DeliveryPlannerTest.java`, `CreatureTest.java`, `PackageSealTest.java`, `GuildLogTest.java`, and `NotificationAdapterTest.java`.
- Read existing production files in `src/main/java/edu/oop/guild/` (`model`, `creature`, `seal`, `log`, `notification`, and `service`) to check what was already implemented and verify cross-package dependencies.
- Confirmed that `edu.oop.guild.model` (`PackageType`, `RealmType`, `DeliveryRequest`, `DeliveryPlan`) and all teammate dependencies (`Creature`, `CloudDragon`, `TunnelMole`, `PackageSeal`, `SkyRibbonSeal`, `GlowStoneSeal`) were already present.
- Derived the required interfaces, classes, method signatures, validation rules, and pricing formulas for `edu.oop.guild.strategy` and `edu.oop.guild.factory`, taking into account the 100% JaCoCo line and instruction coverage requirement configured in `pom.xml`.
- Made no code edits and waited for user approval.

### Exact initial assistant response

```text
I have read the relevant test files—[EnumLabelTest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/test/java/edu/oop/guild/model/EnumLabelTest.java), [DeliveryRequestTest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/test/java/edu/oop/guild/model/DeliveryRequestTest.java), [DeliveryPlanTest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/test/java/edu/oop/guild/model/DeliveryPlanTest.java), [DeliveryCostStrategyTest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/test/java/edu/oop/guild/strategy/DeliveryCostStrategyTest.java), [RealmFactoryTest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/test/java/edu/oop/guild/factory/RealmFactoryTest.java), and [DeliveryPlannerTest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/test/java/edu/oop/guild/service/DeliveryPlannerTest.java)—as well as [pom.xml](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/pom.xml) and existing production sources.

> **Important build constraint:** [pom.xml](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/pom.xml) configures JaCoCo to enforce **100% line and instruction coverage** during `mvn verify`, so production code must not contain unexercised branches or unused methods.

---

### 1. `edu.oop.guild.model` *(already implemented in `src/main/java`)*

All four required types already exist and match the test specifications:

- **`PackageType`** (enum) — [PackageType.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/model/PackageType.java)
  - Constants: `FOOD("Snack crate")`, `POTION("Potion case")`, `ARTIFACT("Ancient artifact")`
  - Method: `public String label()`
- **`RealmType`** (enum) — [RealmType.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/model/RealmType.java)
  - Constants: `SKY("Sky Kingdom")`, `UNDERGROUND("Underground Market")`
  - Method: `public String displayName()`
- **`DeliveryRequest`** (immutable class) — [DeliveryRequest.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/model/DeliveryRequest.java)
  - Constructor: `public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues, RealmType destinationRealm, boolean fragile)`
  - Validation: `NullPointerException` if `packageType` or `destinationRealm` is `null`; `IllegalArgumentException` if `weightKg <= 0` or `distanceLeagues <= 0`
  - Getters: `getPackageType()`, `getWeightKg()`, `getDistanceLeagues()`, `getDestinationRealm()`, `isFragile()`
- **`DeliveryPlan`** (immutable class) — [DeliveryPlan.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/model/DeliveryPlan.java)
  - Constructor: `public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins)`
  - Validation: `NullPointerException` if `request`, `courier`, or `sealedLabel` is `null`; `IllegalArgumentException` if `priceInCoins < 0`
  - Methods: `getRequest()`, `getCourier()`, `getSealedLabel()`, `getPriceInCoins()`, `summary()` returning `"<courier.name()> delivers <sealedLabel> for <priceInCoins> coins"`

*(Unless you want any cleanup/changes to these existing files, they require no edits.)*

---

### 2. `edu.oop.guild.strategy` *(missing — to be implemented)*

- **`DeliveryCostStrategy`** (interface)
  - `int estimateCoins(DeliveryRequest request);`
- **`StandardDeliveryStrategy`** (`implements DeliveryCostStrategy`)
  - Validation: `NullPointerException` if `request == null`
  - Pricing rule: `10 + weightKg + 2 * distanceLeagues + (fragile ? 5 : 0)`
    - Matches all test cases: `(3kg, 4lg, false) -> 21`, `(3kg, 4lg, true) -> 26`, `(2kg, 5lg, false) -> 22`
- **`ExpressDeliveryStrategy`** (`implements DeliveryCostStrategy`)
  - Validation: `NullPointerException` if `request == null`
  - Pricing rule: `25 + 2 * weightKg + 4 * distanceLeagues + (fragile ? 10 : 0)`
    - Matches all test cases: `(3kg, 4lg, false) -> 47`, `(3kg, 4lg, true) -> 57`, `(10kg, 3lg, true) -> 67`
- **`CarefulDeliveryStrategy`** (`implements DeliveryCostStrategy`)
  - Validation: `NullPointerException` if `request == null`
  - Pricing rule: `15 + 2 * weightKg + 3 * distanceLeagues + handlingFee(packageType)` where `FOOD -> 3`, `POTION -> 8`, `ARTIFACT -> 20` (no `isFragile()` branch, since careful handling applies unconditionally and `fragile = true` is never tested on this strategy, preserving 100% JaCoCo coverage)
    - Matches all test cases: `(FOOD, 2kg, 2lg) -> 28`, `(POTION, 2kg, 2lg) -> 33`, `(ARTIFACT, 2kg, 2lg) -> 45`
    - *(Note: since all three `CarefulDeliveryStrategy` test cases use `weightKg = 2` and `distanceLeagues = 2`, let me know if your assignment prompt specifies a different base/rate breakdown.)*

---

### 3. `edu.oop.guild.factory` *(missing — to be implemented)*

- **`RealmFactory`** (interface)
  - `Creature createCourier();`
  - `PackageSeal createSeal();`
- **`SkyRealmFactory`** (`implements RealmFactory`)
  - `createCourier()` -> `new CloudDragon()`
  - `createSeal()` -> `new SkyRibbonSeal()`
- **`UndergroundRealmFactory`** (`implements RealmFactory`)
  - `createCourier()` -> `new TunnelMole()`
  - `createSeal()` -> `new GlowStoneSeal()`
- **`RealmFactoryProvider`** (class)
  - `public RealmFactory forRealm(RealmType realmType)`
  - Validation: `NullPointerException` if `realmType == null`
  - Maps `RealmType.SKY -> new SkyRealmFactory()` and `RealmType.UNDERGROUND -> new UndergroundRealmFactory()` via an exhaustive switch expression (ensuring 100% coverage).

---

### 4. Missing Dependencies from Teammate's Packages

**None.** All referenced types from other packages are already present in `src/main/java`:
- `edu.oop.guild.creature`: [Creature.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/creature/Creature.java), [CloudDragon.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/creature/CloudDragon.java), [TunnelMole.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/creature/TunnelMole.java)
- `edu.oop.guild.seal`: [PackageSeal.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/seal/PackageSeal.java), [SkyRibbonSeal.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/seal/SkyRibbonSeal.java), [GlowStoneSeal.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/seal/GlowStoneSeal.java)
- Other packages (`log`, `notification`, `service`) are also already implemented.

---

Ready to proceed with implementing `edu.oop.guild.strategy` and `edu.oop.guild.factory` (and running `mvn clean verify` to verify all tests and 100% coverage) once you approve.
```

## 2026-12-12 — Strategy and Factory implementation and verification

### Exact user prompt

```text
I approve you to continue
```

### Exact assistant progress messages

```text
Implemented the `edu.oop.guild.strategy` interface and its three concrete strategy classes. Next, I'll implement the `edu.oop.guild.factory` interface, realm factories, and factory provider.
```

```text
Implemented `RealmFactory`, `SkyRealmFactory`, `UndergroundRealmFactory`, and `RealmFactoryProvider` in `edu.oop.guild.factory`. Next, I'll run `mvn clean verify` to verify all tests and the 100% JaCoCo coverage check.
```

### Work performed by AI

- Created `src/main/java/edu/oop/guild/strategy/DeliveryCostStrategy.java` defining `int estimateCoins(DeliveryRequest request)`.
- Created `src/main/java/edu/oop/guild/strategy/StandardDeliveryStrategy.java` rejecting `null` with `Objects.requireNonNull` and computing `10 + weightKg * 1 + distanceLeagues * 2 + (fragile ? 5 : 0)`.
- Created `src/main/java/edu/oop/guild/strategy/ExpressDeliveryStrategy.java` rejecting `null` with `Objects.requireNonNull` and computing `25 + weightKg * 2 + distanceLeagues * 4 + (fragile ? 10 : 0)`.
- Created `src/main/java/edu/oop/guild/strategy/CarefulDeliveryStrategy.java` rejecting `null` with `Objects.requireNonNull` and computing `15 + weightKg * 2 + distanceLeagues * 3 + handlingFee` via an exhaustive switch over `PackageType` (`FOOD -> 3`, `POTION -> 8`, `ARTIFACT -> 20`).
- Created `src/main/java/edu/oop/guild/factory/RealmFactory.java` defining `Creature createCourier()` and `PackageSeal createSeal()`.
- Created `src/main/java/edu/oop/guild/factory/SkyRealmFactory.java` returning `new CloudDragon()` and `new SkyRibbonSeal()`.
- Created `src/main/java/edu/oop/guild/factory/UndergroundRealmFactory.java` returning `new TunnelMole()` and `new GlowStoneSeal()`.
- Created `src/main/java/edu/oop/guild/factory/RealmFactoryProvider.java` rejecting `null` with `Objects.requireNonNull` and selecting `SkyRealmFactory` or `UndergroundRealmFactory` via an exhaustive switch over `RealmType`.
- Located IntelliJ IDEA's bundled Maven (`mvn.cmd`) because `mvn` was not on `PATH`, and ran `mvn clean verify`.
- Verified all 87 JUnit 5 tests passed with 0 failures, 0 errors, and 0 skipped, and that JaCoCo's 100% line and instruction coverage check passed across all 19 classes.
- Ran `git status --short` to verify no files in `src/test/java` or teammate packages were modified.

### Exact assistant final response

```text
Implemented `edu.oop.guild.strategy` and `edu.oop.guild.factory` and verified the full build with Maven.

### Files Created

**`edu.oop.guild.strategy`** (Strategy pattern):
- [DeliveryCostStrategy.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/strategy/DeliveryCostStrategy.java)
- [StandardDeliveryStrategy.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/strategy/StandardDeliveryStrategy.java)
- [ExpressDeliveryStrategy.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/strategy/ExpressDeliveryStrategy.java)
- [CarefulDeliveryStrategy.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/strategy/CarefulDeliveryStrategy.java)

**`edu.oop.guild.factory`** (Abstract Factory pattern):
- [RealmFactory.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/factory/RealmFactory.java)
- [SkyRealmFactory.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/factory/SkyRealmFactory.java)
- [UndergroundRealmFactory.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/factory/UndergroundRealmFactory.java)
- [RealmFactoryProvider.java](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/src/main/java/edu/oop/guild/factory/RealmFactoryProvider.java)

### Verification (`mvn clean verify`)
- **Tests:** 87 run, 0 failures, 0 errors, 0 skipped (including `DeliveryCostStrategyTest`, `RealmFactoryTest`, `DeliveryPlannerTest`, and all `model` tests)
- **JaCoCo coverage:** All coverage checks met (100% line and instruction coverage across all 19 classes)
- **Scope check:** `git status` confirms no files in `src/test/java` or any teammate packages were modified.
```

## 2026-12-12 — AI Use Documentation

### Exact user prompt

```text
Can you add a new file for my AI use following the format in the AI_USE_DOCUMENTATION.md file in the root folder updated with my use of ai here.
```

### Work performed by AI

- Read `AI_USE_DOCUMENTATION.md` in the repository root to match its exact Markdown structure and section headings.
- Created a new file `AI_USE_DOCUMENTATION_ZACH.md` in the repository root without modifying the existing `AI_USE_DOCUMENTATION.md`.
- Recorded all exact user prompts, exact assistant progress and final responses, and summaries of work performed across this session.

### Exact assistant final response

```text
Created [AI_USE_DOCUMENTATION_STRATEGY_FACTORY.md](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/AI_USE_DOCUMENTATION_STRATEGY_FACTORY.md) in the project root following the format of [AI_USE_DOCUMENTATION.md](file:///C:/Users/Zachh/Desktop/2026%20Fall/OOP/Assignment2/assignment-4/enchanted-courier-guild/AI_USE_DOCUMENTATION.md), with all of your exact prompts, my responses, and the work performed recorded (without modifying your teammate's file). Let me know if you'd like it renamed to a specific filename.
```
