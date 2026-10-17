# 1.1.8 free emote expansion — 17 October 2026

Local mod and launcher compilation passed. All 30 Node community/verifier tests passed, including authenticated transmission and stopping of all fifteen new IDs without changing equipment or another player's appearance. Three new Java tests cover flip landing/trip recovery, exclusive prop state and bubble inflation/pop, and non-finite clock inputs. All nine local social/animation tests passed after restoring network permission for Java HttpClient's loopback socket. Full Windows CI runs the complete suite independently.

Checked Minecraft 1.21.11 PlayerEntityModel bytecode to retain spectator visibility when restoring a dog-transformed model. The dog hides only copied render-state equipment and model parts; game inventory, hitboxes and movement are untouched. Source catalogs and translated keybind labels contain all 31 emotes. Flip, handstand, trip and bed poses use a render pivot above the feet.

Live visual acceptance remains pending: all fifteen animations in first/third person, dog exit into ordinary/spectator rendering, skin overlays, armor and held items, bed/pizza/shield/bubble attachment, floor clearance, and synchronized playback between two updated clients. Automated tests do not validate their visual quality. The previous executable malware-review concern remains separate.

# 1.1.7 demon horn redesign — 17 October 2026

Replaced upright segmented horns with a mirrored, four-section hooked model. Broad roots intersect the scalp; the taper sweeps outward and backward to narrow charcoal tips. Geometry is constructed once and follows the existing head transform. Local compilation passed against the Minecraft/Fabric API. An offline geometry preview checks front and angled silhouettes and attachment; it is not an in-game rendering test.

Live acceptance pending: inspect horns from front, side and back, including head rotation, crouching, slim/wide skins and hat-layer combinations. No changes to wings, capes, permissions or authentication. The earlier executable malware-review concern remains separate from this cosmetic change.

# 1.1.6 animated storm lightning cape — 17 October 2026

The deterministic 32-frame loop reveals a branched white bolt downward over drifting grayscale clouds, then fades it into a dark interval. Cosmetic validation checks the early upper strike, absence of an early lower strike, completed strike at the hem, reduced late brightness, dark interval, monochrome channels, opaque cape faces, mirrored UVs and loop endpoints. These checks passed. The phase contact sheet was inspected and the glow reduced to retain a sharp bolt. Local Minecraft mod compilation passed after adding full light coordinates for the lightning cape only; no world light is added.

Live acceptance pending: inspect cape playback at normal distance, nighttime brightness, frame pacing and shader compatibility. The larger wings, angel model and cape attachment are unchanged. The prior executable malware-review concern remains separate from these texture changes.

# 1.1.5 larger wings and angel remodel — 17 October 2026

The wing renderer scales X by 1.35 and Y by 1.25 around the artwork root at Y=3.5 model pixels after applying the existing attachment, preserving its placement. Angel wings render four hinged groups containing twelve tapered flight feathers per side, shorter overlying coverts, shafts and a rising upper edge. Mesh depth is behind the attachment; the innermost flight-feather width is clipped to the root plane. Demon/Fairy/Butterfly retain their artwork and flap parameters. Existing texture assets are unchanged; the old angel atlas is no longer drawn. Local mod compilation passed.

Live acceptance pending: inspect feather silhouette, shading, overlapping tapered segments, each flap phase, both sides, near-skin roots, slim/wide skins and armor/cape overlap. Rendering overhead with many angel-wing players needs a live frame-time check. Compilation and launcher tests do not establish these visual/performance results.

# 1.1.4 wing placement — 17 October 2026

The shared anchor for all four wing styles changes from X=+/-4.2, Y=2, Z=3.2 to X=+/-2, Y=1, Z=2.4 model pixels. This moves each root 2.2 pixels inward, 0.8 pixels toward the skin and 1 pixel upward. The jacket back is Z=2.25, leaving a small gap at the anchor. Texture assets, wing geometry, flapping parameters and cape motion are unchanged. Local Minecraft mod compilation passed. Live acceptance remains: inspect roots from behind and above through the flap cycle on slim/wide skins and with the jacket layer enabled; armor/cape overlap still needs an in-game check.

# 1.1.3 cape clipping correction — 17 October 2026

The previous comment describing negative X rotation as outward was incorrect: model Y points down, so negative X sends the hem into negative Z, toward the torso. CapeMotion now supplies positive root and hinge rotations and a 3-model-pixel back offset (jacket back: 2.25). Regression tests evaluate every cuboid corner over 720 animation times and seven stride values, requiring clearance from the jacket plane and an outward hem. Non-finite animation inputs are also checked. Local Java compilation and both new tests passed.

Live acceptance pending: inspect the full cape from behind and from the side while idle, walking, sprinting and crouching; check skin jacket, armor and cosmetic overlap. This addresses the reported torso intersection but is not a claim of complete cloth/armor collision simulation. The prior launcher malware review is unaffected.

# 1.1.2 automatic updater — 17 October 2026

Ten updater tests cover numeric versions, downgrade/same-version rejection, draft/preview exclusion, exact repository/asset URL binding, missing digests and oversized assets, duplicate/incomplete metadata, successful isolated staging with account/preferences preservation, tampering, interrupted downloads and no-update startup. Local Java and C# compilation passed. Windows CI additionally checks waiting for the previous process, invalid PID rejection, the remembered installation, rejection of pointer traversal, preference for newer installed versions and incomplete-install fallback. Preview/render-only/smoke/install-only entrypoints do not perform startup updates.

No production future release was fabricated or installed. Live automatic updating awaits a newer stable release. The updater does not clear Defender detections, sign executables or bypass Windows protection. Existing 1.1.0 malware-review concerns remain documented separately.

# 1.1.1 cosmetic detail update — 17 October 2026

The Minecraft 1.21.11 mod and shared sources compile locally with Java 21. `tools/verify-cosmetics.py` passes: every cape frame has opaque faces and mirrored back UVs; all four animated cape loops return to their starting artwork; each of the four hinged wing panels matches its original illustration and reverse face; bandanas have complete opaque textures. The total base-level decoded texture budget is 70 MiB if every style is loaded (excluding driver overhead). A static basic cape uses one frame instead of 16 duplicates.

Cape faces are 80x128 instead of 10x16 within 512x256 vanilla-layout atlases. Animated capes have 32 frames at 8 fps. New illustrations add underwater terrain, coral/fish, a bird with fixed feet on a connected cherry-tree branch, large solid black lightning on white, and an upright obsidian-framed purple portal without a vortex. Four cloth segments bend away from the player's back. Four connected panels per wing add flex to feathered/membrane silhouettes. Wing anchors sit 4.2 model pixels either side of the spine (previously 1.8); flap ranges keep them behind the shoulders. Woven bandanas, tapered segmented horns, wrapped sword grips/tips, cap stitching and smoother 32-section emissive halos replace the earlier plain accessories.

The generated contact sheet was inspected and alpha-compositing artifacts corrected. No live Minecraft visual test or multiplayer rendering result is claimed. Pending live acceptance: inspect front/back UV orientation, cape strip seams while running/crouching, wing panel joints and lighting, slim/wide skins, armor/elytra overlap, emotes and gliding, shader packs, and frame time with many players. The detected 1.1.0 EXE and its Microsoft review submission remain separate from this cosmetic update. No new launcher EXE was run locally. See the linked release for Windows CI results; those results do not establish security clearance.

# 1.1.0 Friends & style — 15 October 2026

Local launcher and Minecraft 1.21.11 Fabric sources compile. New tests exercise request acceptance, conversation authorization, blocking, idempotent sends, rate limits, 30-day cleanup, appearance opt-out/expiry, equipment slot validation, identity spoofing, simultaneous launcher/game sessions, free catalog coverage, and finite model-only poses. CI runs the full Windows account/profile and packaging suite.

Pending live acceptance: two separately signed-in players send/accept requests and exchange messages in both interfaces; inspect all 16 emotes and 20 cosmetics in first/third person and on another client, including capes, slim arms, held items/armor and shader compatibility. Check shared animation latency, opt-out, reconnect, world/account changes, low GUI scales and remote service outages. Compilation and unit tests do not establish those live results.

# 1.0.6 color pickers — 14 October 2026

Local launcher/Fabric compilation and seven new color-picker tests passed. Coverage includes exact RGB/ARGB round trips across 4,096 colors, opacity editing, invalid hex preserving the last valid choice, hue retention for gray/black, gradient corners and edge clamping, complete color-setting picker metadata, saved Theme ID compatibility, and the actual Swing HSV picker retaining transparency.

Manual in-game acceptance remains: click/drag and keyboard-edit each picker area, type valid/invalid hex, Apply/Cancel/Escape, compare opacity on checkerboard, resize at GUI scales down to 320x240, reset Theme and verify colors after reload/profile switching. Existing HUD gradient background style should show its two chosen endpoints. No live Minecraft rendering result is claimed.

# 1.0.5 menu update — 14 October 2026

Local launcher and Fabric Java compilation passed. New tests cover saved theme migration and persistence, malformed color fallback, contrast across 4,096 custom accents, alpha preservation, unchanged rank colors and switching between light/dark launcher palettes. The local sandbox blocks Java atomic file replacement; the complete persistence test is therefore checked on the Windows CI runner, without disabling or skipping it.

Manual in-game acceptance still needed: type a full search, move the caret, select/replace text, paste, backspace to empty, switch categories/pages, resize the window, and verify focus and text visibility at different GUI scales. Change/reset colors, restart the game and switch profiles. Compilation and palette tests alone do not prove in-world rendering.

# 1.0.4 badge update — 14 October 2026

19 backend/verifier tests pass, including delegated Co-Owner permissions, protected roles, in-flight revocation, legacy badges and automatic presence. The Windows build also runs launcher tests, compiles the Fabric mod, and verifies both desktop installation paths. In-game rendering on two live clients requires a manual check.

# 1.0.3 signing preparation — 8 October 2026

Local Java and C# compilation passed. Three privacy tests passed: missing/corrupt preferences disable sharing, profiles cannot override an opt-out, and community requests are rejected before network access when sharing is disabled.

[Windows CI 37752775675](https://github.com/TarClient/tar-client/actions/runs/37752775675) passed for commit `a6dc09195a15e2e6927a5f76d08f6e537925951e`: all 50 Java tests (none skipped), six community-service tests, package creation, native desktop installation and standalone EXE installation checks. The downloaded CI artifact, both release checksums, embedded privacy policy and packaged version were verified. No signing-provider approval, live gameplay result or Smart App Control acceptance is claimed.

- EXE SHA-256: `13f347ea926cc3e7aa17a0efa1e0c22b602ed4a12b5d7f000cadb3a8ee849c35`.
- ZIP SHA-256: `0483286b1544aa581eed9e6e72f7c6b9a288a17b830ca8efd7c833d5814550a5`.

# 1.0.2 validation — 7 October 2026

[Windows CI 37683146724](https://github.com/TarClient/tar-client/actions/runs/37683146724) passed for commit `610b3162330ae6642fe5d381841cf6a5bca3d8e4`: **47 Java tests**, zero failures/skips, **six community-service tests**, both release packages, native desktop installation, and two starts of the movable EXE with the full extracted payload verified.

The exact CI artifact and both release-file checksums were verified. The packaged mod reports 1.0.2 and contains AppleSkinBridge, the existing TotemPopMixin and badge assets, the public Microsoft app ID and community endpoint. The initial failed run stopped at Java setup after a version-replacement typo; the Java 21.0.10 pin was restored before this successful run.

Local checks passed four targeted tests covering live display toggles, preserved preferences, old saturation profiles, existing disabled AppleSkin reuse, and the HUD background schema. The actual official AppleSkin 3.0.8+mc1.21.11 JAR configuration API was instantiated and successfully enabled/configured/disabled using Tar's binding. Automatic installation fetched AppleSkin and Fabric API in an isolated directory, verified their hashes, passed dependency preflight, and reused the same two JARs on a second call.

Exact multiplayer hunger statistics still require compatible server synchronization. Live visual checks in a running Minecraft world (hunger bar, held-food preview, GUI scales, creative/spectator visibility, profile switching and module disable) remain outstanding. No in-world rendering result is claimed. Windows signing is unchanged.

- EXE SHA-256: `61c798260f627a7de36443e356199f4a4367d0f69c321581aba12026ff7ff887`.
- ZIP SHA-256: `67b6a6072f17e1b343e5249bbd832f420d49016c973a9a41b309aafaf1a39037`.

# 1.0.1 validation — 7 October 2026

[Windows CI 37649136718](https://github.com/prutprut2003-creator/tar-client/actions/runs/37649136718) passed for commit `bf371997be8e02f7394a9eedde97cb7fdb7fca0c`: all **44 Java tests**, zero failures/skips, **six community-service tests**, both package builds, desktop installation, and two starts of the movable desktop EXE with payload hashes checked.

The exact CI artifact digest and both release checksums were verified. Its embedded mod reports 1.0.1 and includes TotemPopMixin, the public Microsoft application ID, community endpoint, and correct logo/font assets. Structural verification against Minecraft 1.21.11 and BetterF3 passed for **29 mixins, 37 injection targets and 24 shadow fields**, including the totem scale invocation. No backend deployment was needed: new ordinary verified accounts already default to Normal; the changes are in client registration and lookup.

New regression coverage checks complete player lists beyond 100 entries, no partial snapshot after a failed batch, totem settings in profiles, and two new normal users seeing each other without assigned ranks (synthetic Mojang identities in the service tests). The live badge service health endpoint returned HTTP 200.

- EXE SHA-256: `b9c02457b621346a7c5eb4b2b3a6bdf84c6c85814a225a9b6312a8bc48318788`.
- ZIP SHA-256: `2d433aefae49d209ce403d59557f714887bee56b3c085242aba2aeb66bc28398`.

Manual checks remain: visually compare 10%, 100% and 300% totem animations in a real world; test badges between two real authenticated clients, with local badge display both on and off, assigned ranks, account switching and disconnect. No full live gameplay result is claimed. Windows signing is unchanged; Smart App Control can still block this unsigned build.


# Published 1.0 validation — 7 October 2026

[Tar Client 1.0](https://github.com/prutprut2003-creator/tar-client/releases/tag/v1.0.0) was published from tested commit `a70a9c64e95ab87aba566bbd6f253ff8cf7c3d3a` as a full release, not a prerelease.

[Windows CI 37641982310](https://github.com/prutprut2003-creator/tar-client/actions/runs/37641982310) passed all **41 Java tests with zero failures/skips**, including the Windows DPAPI round trip and native desktop-copy checks that were restricted locally. All **five backend authorization tests** passed. Both package formats built successfully. CI verified that moving the standalone EXE to the desktop installs the full app/runtime, creates the correct shortcut, matches the original file hashes, and reuses its installation on a second start.

The exact CI artifact was downloaded and its artifact digest and both release-file checksums verified. The embedded mod reports 1.0.0, includes the public Microsoft application ID and deployed community endpoint, and contains the correct logo/font assets. The actual CI mod passed structural validation for 28 mixins, 36 injection targets and 23 shadow fields. Spotify and 3D-skin classes are absent. Importing BetterF3 alone in an isolated folder downloaded its missing Fabric API and Cloth Config dependencies and passed preflight against live Modrinth.

- `TarClient-1.0.0.exe`: 62,138,368 bytes; SHA-256 `170dbc3be3e2a6dfa6f90992413eb12f58d2f771e9a04f2268f440997b933b48`.
- `TarClient-1.0.0-Windows.zip`: 62,098,049 bytes; SHA-256 `5c60332a1ed328f107097cc32ad8d1171566481e93d75165d5d13fb39e7004d8`.

GitHub's uploaded asset digests match these files. The earlier packaging failure was a C# compiler path-parsing issue; resolving native Windows paths fixed it. No failing test was removed or skipped. The live-game, account and rank checks listed below remain unverified. Windows signing is still unfinished.

# 1.0 local validation — 6–7 October 2026

- Launcher and client compile locally with Java 21. Structural checks pass for 28 remapped mixin classes, 36 injection targets and 23 shadow fields against Minecraft 1.21.11 and BetterF3.
- Local Java run: 39 of 41 tests passed; the existing desktop canonical-path test and new Windows DPAPI round-trip fail in this restricted environment. Both remain mandatory on Windows CI; no tests were skipped.
- Five backend tests passed using SQLite and synthetic Mojang proofs: spoofed identities, owner-only grants/revocation, Admin permission isolation, heartbeat identity/expiry, hashed expiring tokens and concurrent proof replay.
- Deployed the community Worker on the owner's free Cloudflare account. Live HTTPS health succeeds; unauthenticated rank/heartbeat requests return 401, invalid identity returns 400, and oversize request returns 413. Positive live Mojang authentication still requires an actual Minecraft account.
- Dark/light launcher pages were rendered and inspected. Logo and 8 GB fresh-install default are present. Backend and login behavior changes have not been verified in live multiplayer.
- Windows CI must pass Java tests, remapping, ZIP/standalone EXE packaging, native desktop copying and two starts of the moved self-contained desktop EXE with extracted file hashes checked.

Required real-machine checks: remembered login across restart; two real entitled accounts with a fresh email prompt; fullbright in unlit caves; new HUD panels and backgrounds at several GUI scales; zoom wheel reset; particle controls; TNT fuse timing; player badges on two clients and Tarrecool's rank changes. No full in-world rendering result is claimed. An unsigned EXE can still be blocked by Smart App Control.

Historical records follow.

# 0.4.1 validation

Added regression coverage for saved grid drawings, configuration migration, recoverable Skin Layers removal, 0.4.0 core upgrades, device-code polling/backoff, a different account profile, ownership rejection, cancellation and error-stage reporting. Authentication tests use synthetic responses, not real accounts. The native crosshair is kept intact when selected. Potion rendering targets the 1.21.11 renderStatusEffectOverlay method and uses Minecraft effect textures.

Local direct compilation succeeds. The remapped mixin checker validates 24 classes, 30 injection targets and 23 shadow fields against Minecraft 1.21.11 and BetterF3 17.0.0. Local DesktopInstaller testing remains subject to the Windows sandbox canonical-path restriction; use the Windows CI result for that check. No test is skipped to hide this restriction.

Required real-machine checks: use two entitled Microsoft accounts, including choosing another account in the browser; verify grid painting and saving in both editors; render beneficial, harmful and infinite potion effects at several GUI scales; confirm vanilla rendering returns when modules are disabled. Full game rendering and live accounts have not been verified in this environment.

The previous version's validation notes below are historical, not claims about the new build.

# 0.4.0 checks â€” 4 October 2026

Published [v0.4.0-preview](https://github.com/prutprut2003-creator/tar-client/releases/tag/v0.4.0-preview) from commit `0d855ebe923c8c4840d581c1e74053d418aafa3f`.
[Windows CI run 37214352351](https://github.com/prutprut2003-creator/tar-client/actions/runs/37214352351) passed in 2m24s. All **25 tests passed with zero failures and zero skips**. The actual packaged native EXE created a desktop shortcut and copied the application/runtime; the workflow verified its target and installed file hashes. The exact CI ZIP was downloaded, checksum-verified and published (61,980,685 bytes).

SHA-256: `0eb34f021a489551c8ea32a52a9773c985efdfa06d60334f71bcaad5a5018c22`.

The first Windows test found a containment bug involving directory aliases; resolving both source and destination ancestors fixed it. A subsequent native-installer timeout was addressed by isolating PowerShell progress output and explicitly exiting unattended mode. The final workflow passed both checks; neither test was disabled.

The isolated Minecraft smoke run verified 84 libraries and 4,591 assets, then failed before Tar initialization at Fabric LoaderUtil.normalizeExistingPath / WindowsPath.toRealPath with AccessDeniedException. Full gameplay and authenticated account switching remain unverified. The Home and Accounts launcher pages were rendered and inspected.

Windows App Control blocked the new unsigned EXE on the publisher's local machine. The full CI app was copied to a per-user application directory and a desktop shortcut created, with 424 file hashes matching, but the shortcut does not resolve that Windows trust block. No protection was disabled or bypassed.

Local checks performed before the release build:

- Java 21 launcher and Fabric client compilation passed locally.
- Structural bytecode verification passed for 24 mixins/accessors, 29 injection targets and 23 shadow fields against Minecraft 1.21.11 and the actual BetterF3 17.0.0 JAR. Realms/splash setters and the Realms constructor invoker were also checked.
- Local JUnit run: 24/25 tests passed. The desktop-copy test was blocked by the sandbox's WindowsPath.toRealPath AccessDeniedException in its temporary source folder. This is retained as a required test for the unrestricted Windows CI runner; it was not disabled or bypassed.
- Tests cover randomized coordinate formatting and removal of chunk/region positions, preserving unrelated F3 text, streamer profile persistence, rejecting expired/demo sessions, full desktop-copy layout, repeated installations, incomplete-package rejection, safe quoting of paths and 0.3.1 upgrade backup.
- Microsoft allowlist approval was confirmed from the publisher's 21 September review-completion email. No live login, authenticated server reconnection, Realms switch, chat-signing or in-world visual test is claimed.

Earlier release records follow.

# 0.3.1 checks â€” 29 September 2026

Published [v0.3.1-preview](https://github.com/prutprut2003-creator/tar-client/releases/tag/v0.3.1-preview) from commit `d961ba473eeae4849136703b8f641ec65265eb3f`.
[Windows CI run 36562964397](https://github.com/prutprut2003-creator/tar-client/actions/runs/36562964397) passed in 2m30s, including 19 tests with zero failures/skips. The exact CI ZIP was downloaded, checksum-verified and published (61,938,571 bytes).

SHA-256: `27d656d0ce173da55ad7c7c50eb332de8056d28ee590abb9038f88eb9d71961a`.

The fresh isolated game smoke run verified 84 libraries and 4,591 assets, then Fabric failed at `LoaderUtil.normalizeExistingPath` / `WindowsPath.toRealPath` with AccessDeniedException for lz4-java, before Tar initialization. No in-world rendering result is claimed.


- Java 21 launcher and client compilation passed.
- All 19 launcher/config tests passed, including new custom-profile duplicate protection, persistence of armor/motion-blur settings, old Spotify configuration removal, four armor directions and 0.3.0 core upgrade backup.
- All 18 remapped mixins passed target verification (26 injections and 12 shadow fields) against Minecraft 1.21.11.
- Smooth Motion Blur 1.0.0's actual JAR API was inspected: public config enabled/strength/pauseInGuis, save(), renderer reset(). Upstream strength is clamped to 0.05-5.0, corresponding to display values 1-100.
- Six motion-blur bridge state-transition checks passed using an upstream-API fixture: initial apply, idle without repeated writes, upstream shortcut changes, disabling/resetting history, upstream re-enable and profile switching. This checks synchronization logic, not the GPU renderer.
- The actual Swing Profiles page was rendered and visually inspected. Packaged EXE/runtime/JAR contents and complete removal of Spotify classes/resources were verified.
- Full in-world rendering and live GPU blur remain unverified. Earlier sandbox Fabric startup limitations are recorded below.
- Microsoft login approval status has not been rechecked during this update.

Earlier release records follow; Spotify checks below apply only to 0.3.0. The Spotify module and helper have been removed in 0.3.1.

# Verification record â€” updated 20 September 2026

## 0.3.0 local verification (20 September)

- 15 launcher/configuration tests passed with zero failures: profiles, traversal rejection, preset preservation, old-setting migration and prior-core backups are covered alongside the previous tests.
- Client and launcher compile with Java 21 against Minecraft 1.21.11 Yarn mappings. Remapped bytecode validation passed for 18 mixins, 26 injection targets and 12 shadow fields.
- Inspected the camera bytecode and hooked both its normal and minecart paths for freelook. This is a structural check, not a gameplay test.
- All four optional integrations were actually downloaded through the production ModManager, SHA-512 verified and dependency-checked. Disabling and re-enabling all four also passed preflight. Metadata is compatible with Fabric 1.21.11.
- The launcher module page was rendered and inspected at 1180x820.
- The isolated demo installation verified 84 classpath entries and 4,591 asset-index entries. Fabric startup was blocked by an environment AccessDeniedException in WindowsPath.toRealPath for a game library, before Tar initialization. No in-world/rendering/gameplay result is claimed.
- The Windows Spotify helper ran but the local media-session service returned 'specified service does not exist'. Its unavailable state is handled; live song/artwork and shape rendering remain unverified on a normal desktop.
- [Public Windows build 35531439667](https://github.com/prutprut2003-creator/tar-client/actions/runs/35531439667) passed all 15 tests, packaging and the native signature audit (Tar launcher remains unsigned). Source commit: `2e5ac655eaef7d32d0d73569f4ace2757f788d29`.
- The published ZIP is 61,930,901 bytes and matches SHA-256 `50c408d5a698ac9defcbe5886e6fa0036924af7868f54c31fffb007f76dd5329`. Its bundled runtime rendered the launcher successfully; the embedded public app ID, 0.3.0 mod metadata, 18 mixins and Spotify helper resource were verified in the downloaded artifact.
- [0.3.0 preview is published](https://github.com/prutprut2003-creator/tar-client/releases/tag/v0.3.0-preview). Minecraft app approval remains pending separately.

## 0.2.1 local verification (20 September)

- All 12 launcher tests passed, including fallback for missing/empty legacy application IDs, custom ID preservation and upgrading both previous bundled core versions without duplicates.
- The production Microsoft device-code request accepted the built-in Tar Client application ID and returned authorization fields. No account credentials or tokens were printed or saved by this check.
- The Accounts page was rendered and inspected: it reports that the connection is configured and Minecraft approval is pending, with no application ID setup required.
- The publisher's live sign-in attempt reached Minecraft Services but returned HTTP 403. Full sign-in and gameplay with a live session remain unverified. The separate approval request was submitted on 20 September 2026; the confirmation page acknowledged receipt. Approval is pending.

## 0.2.0 public hosted build

[GitHub Actions build 35458397484](https://github.com/prutprut2003-creator/tar-client/actions/runs/35458397484) passed on Windows Server 2022 with Temurin 21.0.10 and Gradle 9.3.0.
Source commit: `3b912a9b9af5b732150047d6c41b9e920e36eacb`.

- All 10 launcher tests passed, with 0 failures and 0 skipped tests.
- The normal Gradle/Loom pipeline built and remapped the client and packaged the Windows launcher.
- Downloaded Windows ZIP SHA-256 matched the build checksum: `2cc4eb6d62f1e70452d733cdb82cc3a5f11101afc5021958641574b221fd77a3`.
- Required runtime, launcher, bundled 0.2.0 core, keyboard hook and WebP decoder files were checked in the actual artifact.
- The bundled runtime and fat JAR passed the WebP fixture test, verifying image-reader service discovery after packaging.
- Full Minecraft gameplay, multiple monitors and Microsoft sign-in remain unverified as described below.

## 0.2.0 local verification (19 September)

- Launcher and Fabric client compile against the exact Minecraft 1.21.11 dependencies.
- All 10 JUnit tests pass, including an idempotent core upgrade that preserves worlds and unrelated mods, and a missing-bundle failure that leaves the previous installation intact.
- Production remapping completed. Bytecode checks pass for 12 mixin classes, 17 injection targets and 12 shadow fields, including the new keyboard hook.
- A native GLFW test invokes the actual WindowMixin transition code with position/size callbacks mutating its fields. Three fullscreen/windowed cycles passed at 3840x2160, checking geometry and decoration restoration. This uses a hidden native test window, not a Minecraft gameplay session; multiple monitors and DPI configurations remain unverified.
- Actual Swing components for Play, Client modules, Accounts and the live Modrinth catalog were rendered and visually inspected.
- Live Modrinth integration checked two distinct result pages, version filters, a performance-category search and WebP icon decoding. An original WebP fixture also passes through the packaged decoder in JUnit.
- Microsoft application registration and account login remain outstanding. This build contains no publisher client ID.
- The local compiler driver leaves its file manager open until process exit because the sandbox denies an extra ZipFS canonical-path traversal during close. Compilation itself succeeds; the hosted build above subsequently passed.

## 0.1.0 public hosted build

[GitHub Actions build 35425079764](https://github.com/prutprut2003-creator/tar-client/actions/runs/35425079764)
completed successfully on Windows Server 2022 with Temurin 21.0.10 and Gradle 9.3.0.
Source commit: `7360ecf14345ed9bb9a9c496846dead52b10487d`.

- The normal Gradle/Loom pipeline compiled the client and launcher, remapped the
  Fabric JAR, and created the Windows application image and ZIP.
- All 7 launcher tests passed; 0 failed and 0 were skipped.
- The downloaded artifact's SHA-256 matched the build-generated checksum:
  `f8b71ab8b51baa7c5417d43d19c5611229bcb210dff73abde95710a9e04a352b`.
- Required launcher/runtime files are present. The launcher EXE remains unsigned.

This hosted build resolves the local Gradle build limitation described below.
It does not test interactive game rendering, account login, or Smart App Control
acceptance. Those limitations remain.

The remaining sections record the earlier local verification of 18 September.

## Passed

- Java 21 compilation of the launcher and client sources against Minecraft Java
  1.21.11 (Yarn `1.21.11+build.6`) and Fabric API `0.141.6+1.21.11`.
- Production remapping of the client mod from named to intermediary mappings,
  including mixin annotations and shadow members.
- Bytecode validation of 11 mixin classes, 16 injection targets and 11 shadow
  fields. The checker verifies target names/descriptors, callback argument types,
  static/instance matching and the lightmap uniform invocation ordinal.
- Seven automated launcher tests: safe download paths; Mojang launch rules;
  configuration round-trip and bounds; Fabric version constraints; local mod
  import/version/duplicate checks; missing-dependency blocking; explicit demo
  sessions and token-safe session formatting.
- Live download/install integration against Mojang, Fabric and Modrinth:
  84 library/classpath entries and over 4,500 assets verified by checksum.
- Fabric API, Mod Menu, BetterF3, Cloth Config and Placeholder API installed for
  1.21.11, including nested-library dependency validation.
- Windows app image generated, containing an executable and OpenJDK 21.0.10
  runtime. The bundled `java.exe` reports the expected version.
- The seven tests also pass using that bundled runtime.
- The real Swing launcher UI was rendered to an image and visually inspected.

## Not verified

- Full Minecraft boot or world gameplay. The smoke test reaches Fabric Loader,
  which exits while canonicalizing a library path because this environment's
  Windows sandbox denies Java's parent-directory traversal. This occurs before
  Tar's mixins are loaded. It does **not** prove that the mods work in game.
- The packaged EXE did not expose a usable native window in this restricted
  environment. The UI image is an offscreen rendering of the actual Swing
  components, not evidence of a successful interactive desktop session.
- Microsoft/Xbox/Minecraft account login: no approved application client ID or
  account was supplied.
- Multiplayer latency against a live server, sound playback, full-screen monitor
  transitions, actual frame rendering and arbitrary extra-mod compatibility.

This is why the artifact is labeled a preview. No tests were disabled to claim a
successful gameplay run. The normal Gradle/Loom build also encountered the same
Windows canonical-path restriction; the delivered binaries were compiled and
remapped through a direct pipeline using the same official dependencies.

## Suggested real-machine acceptance check

1. Extract the ZIP and open Tar Client. Confirm navigation and settings persistence.
2. Run Install / verify, then Minecraft demo. Confirm the title screen and a world.
3. Open Right Shift. Toggle each feature, adjust its values, close and reopen the
   menu, then restart Minecraft to confirm persistence.
4. Drag HUD panels and resize the game window. Check FPS and potion countdowns.
5. In a suitable test world, wear nearly broken armor, verify warning timing and
   volume, then disable the sound and confirm it stops.
6. Check held, dropped, inventory, third-person and item-frame scales, including a
   filled map and a per-item override.
7. Press F3+B with outline customization enabled and disabled; verify collision
   behavior stays vanilla. Check the always-on option.
8. Test F11 on each monitor and return to windowed mode. Test shield, fire,
   fullbright, fog and glint in appropriate scenes.
9. Open Mod Menu and BetterF3 settings. Import a compatible local Fabric JAR,
   toggle it, and try a Modrinth install with dependencies.
10. Configure your registered Microsoft app, sign in yourself, launch the owned
    game and check your ping on a multiplayer server.
