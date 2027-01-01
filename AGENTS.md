# TameAll

Fabric mod that turns living creatures into persistent companions. Public repository:
keep private or machine-specific details out of committed files.

## Version policy

- Support **only the latest Minecraft release**. Porting replaces the old target; no
  multi-version code, compatibility shims, or maintenance branches.
- Releases are stable SemVer (`1.2.3`), not alpha or beta.
  - Patch: fixes. Minor: features, or a port to a new Minecraft version.
  - Major: breaks existing worlds, saved companions, or configuration.
- `gradle.properties` pins the toolchain and mod version. `fabric.mod.json` pins the
  Minecraft range (`~26.4`) and minimum loader.

## Build and test

Java 25, Gradle wrapper.

```sh
./gradlew build                  # server GameTests, then the jar in build/libs/
./gradlew runClientGameTest      # client tests; screenshots in build/run/clientGameTest/
```

Headless client tests:
`SDL_AUDIODRIVER=dummy xvfb-run -a ./gradlew runClientGameTest --no-daemon`.

Compiling is not enough. Mixin targets, data files, and screen behavior only fail at
runtime, so run both commands before calling a change done. Look at the screenshots
after any UI change.

## Layout

- `src/main/java/dev/riqvip/tameall/`: common and server code (`companion/` behavior,
  `menu/`, `network/`, `mixin/`).
- `src/client/java/`: screens, client networking, client mixins.
- `src/gametest/java/`: server and client tests in their own test mod, never shipped.

## Design invariants

- Bonding keeps the original entity. A companion is never cloned or recreated, and a
  missing record is never assumed dead.
- The owner, bonded companions, and friendly summons can never be targeted or hurt by a
  companion, whichever vanilla goal or Brain behavior picks the target.
- Routine behavior never force-loads chunks. Only whistle recall may.
- Survival-changing adaptations are off by default and need permission level 2 to enable.

## Rules that are easy to break

- The server is authoritative. Client requests are rechecked for ownership, liveness,
  revision, bounds, and permissions.
- Saved data (attachments, codecs, the bond journal) must keep loading existing worlds.
- In GameTests, position entities with the `place(...)` helper. Fixed world coordinates
  land in chunks that do not tick, and non-persistent mobs despawn, so tests can fail
  at random or pass without testing anything.
- Compare input with `isLeftMouse()`, `isSelection()`, `isEscape()` and the
  `InputConstants` names, never raw numbers.
- In container screens, each `Slot.Section` group takes clicks across its whole bounding
  box. Add any widget inside that box before `super.init()`.

## Porting to a new Minecraft release

1. Read Fabric's post for that version on fabricmc.net.
2. Update `gradle.properties`, the Gradle wrapper, and `fabric.mod.json`.
3. Fix compile errors, then check that every mixin target still exists.
4. Run both commands and check for new mobs that need riding profiles or target groups.
5. Update the version mentions in `README.md` and this file.

## Releasing

Only when the user asks for a release.

1. Set `version` in `gradle.properties` and merge to `main` with CI passing.
2. Tag that commit `vX.Y.Z` and push the tag.
3. `.github/workflows/release.yml` tests the tag, then publishes the GitHub release with
   the jar and `SHA256SUMS`.
