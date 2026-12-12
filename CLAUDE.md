# CLAUDE.md: Auto Brightness Tile

Context for Claude Code and any other agent working on Auto Brightness Tile, the owner's (Aakash's) published Android app in `aakashasiapacific/AutoBrightnessToggleTile` (public, MIT). Read the quick rules first; the full register follows. Last updated 12 Dec 2026 (main = v1.4 code, Releases = v1.3).

**Authority:** his newest message in the current chat, then this file, then the README.

## Quick rules

**The vision.** His repo description (6 Oct 2026): "One-tap adaptive brightness tile for Samsung One UI's quick panel. No Shizuku, ADB or root." One UI hides adaptive brightness behind the ⋮ menu next to the brightness slider; this app puts it on a proper quick panel button.

**Design.**
- One UI style, not iOS and not Material defaults. One UI blue accent (#3E91FF light, #4C9BFF dark); pure black (#000000) background in dark mode, #F5F5F5 in light.
- Minimal and aligned: large left-aligned title "Auto Brightness", one card with the switch, setup rows only until each step is done, one footer line. Everything on one grid: 20dp left edge, 40dp icon circles, text 16dp after the icon.
- His verdict on the first busy redesign: "App is cluttered as fuck alignment is bad overall." Alignment and decluttering matter more than extra text or features.

**Never.**
- No Shizuku, ADB, root or internet permission. `WRITE_SETTINGS` is the only permission.
- No clutter: no descriptions, subtitles or extra paragraphs on the setup screen.
- Never merge a PR without his word ("merge the PR", "merge it").
- Never publish a release signed with any key other than his v1.3 key (users could not update).

**Build and test.**
- Gradle-free build: `build.sh` (aapt2 → javac Java 8 → dx → zipalign → apksigner v2+v3). Plain Java, package `com.kasana.autobrightness`, API 26+, targets 36. APK about 40 KB.
- `.github/workflows/build.yml` builds every push to main and every PR with a throwaway CI key (artifact only).
- `.github/workflows/release.yml` publishes a GitHub Release when `release/AutoBrightnessTile-vX.Y.apk` and `release/notes-vX.Y.md` land on main; the tag comes from `versionName` in `AndroidManifest.xml`.
- He wants the APK file sent to him directly ("Apk ???", "give me the latest version apk"). Test builds use a throwaway key and need the Releases version uninstalled first.
- Target device: Samsung One UI 8 (Android 16) (README: "Designed and tested for Samsung One UI 8").

**Where things stand (12 Dec).** The One UI redesign (PR #2) is merged into main. v1.4 prep (version bump, release notes, workflow fix) sits in draft PR #3 on branch `ccr-bebf1e01-0ta1de`, unmerged. Releases still has v1.3. A proper v1.4 release needs the APK signed with his own v1.3 keystore, which is not in the repo and Claude does not have. On 8 Nov he said "Stop" and monitoring ended.

---

# Full register

## How to use this file

Tags: **[Stated]** his own words (spelling kept); **[Decided]** recorded in the repo or agreed in chat; **[Inferred]** a conclusion drawn here.

**Sources read (12 Dec 2026):** every message, his and Claude's, in the Claude Code session "Auto brightness quick tile" (6 Oct to 8 Nov 2026); the repo README, release notes v1.3 and v1.4, both workflows, `build.sh`, colours, and all 12 commits on both branches. Not found: the chat where v1.3 itself was built (the first commit, 4 Oct, predates this session; no matching Claude Code session or claude.ai chat turned up in search). Tool output and the APK previews he saw were not available.

## History

- 4 Oct: v1.3 committed ("Auto Brightness Tile v1.3"). 6 Oct: signed v1.3 APK and release workflow added; v1.3 published in Releases.
- 6 Oct: [Stated] he gave the repo description and topics (`android samsung one-ui quick-settings brightness tile`). Claude rewrote the README (badges, install first, permissions table, troubleshooting) in PR #1. Claude's tools could not set the GitHub description or topics; he had to paste them via the ⚙️ next to About.
- 6 Oct: [Stated] "yes fix the license too": GitHub showed the licence as "Other" because an Apache icon note was appended to LICENSE; the note moved to NOTICE. [Stated] "merge the PR": PR #1 squash-merged.
- 7 Nov: [Stated] "Ui redesign". First version (PR #2): collapsing large header, main card, setup rows with subtitles, One UI blue, new `OneUiSwitch` (outlined track off, solid blue on) replacing the old iOS-style green switch, softer launcher gradient.
- 7 Nov: [Stated] "App is cluttered as fuck alignment is bad overall." Second version: minimal layout on one grid (see Design). Sent as `AutoBrightnessTile-redesign-preview-2.apk`.
- 8 Nov: [Stated] "Whats the update ??", then "merge it": PR #2 squash-merged. [Stated] "Im currently on version 1.3" (the previews also showed 1.3 because the version was not bumped). [Stated] "yes prepare v1.4": draft PR #3. [Stated] "Hey give me the latest version apk": Claude sent a v1.4 test APK signed with a throwaway key. [Stated] "Stop": monitoring cancelled; PR #3 left as a draft.

## Features (built)

- One-tap tile toggling `Settings.System.SCREEN_BRIGHTNESS_MODE`; subtitle On or Off; stays in sync when changed elsewhere.
- Long-press opens Display settings (`TilePrefsActivity`).
- Tile shows "Tap to set up" until the permission is granted; tapping opens the permission screen.
- Setup screen: grant Modify system settings; add the tile in one tap (Android 13+ only, manual steps on older); live switch.
- Light and dark themes. Half-sun tile and app icon drawn to One UI quick-panel proportions; two Material icons (Apache 2.0) credited in NOTICE.

## Features rejected or not wanted

- [Inferred from the design history] The busy first redesign: row subtitles, description paragraph, extra footer text, collapsing header detail.
- [Decided] Anything needing Shizuku, ADB, root or the internet.

## Bugs and fixes

| Date | Issue | Status |
|---|---|---|
| 6 Oct | GitHub showed licence as "Other" | Fixed (NOTICE split), merged |
| 6 Oct | README claimed one-tap tile add on all versions; the code only tries it on Android 13+ | Fixed in README |
| 7 Nov | Redesign cluttered, bad alignment | Fixed in preview 2, merged |
| 7 Nov | Force-push denied when reusing the merged branch | Worked around with a no-change merge commit |

## Open items waiting for him

1. Merge draft PR #3 (v1.4 version bump to versionCode 5, release notes, workflow waits for both APK and notes).
2. Build v1.4 signed with his v1.3 keystore (`KS=<keystore> KS_PASS=<password> ./build.sh`), copy it to `release/`, push to main. He has no PC ([Inferred] from his other projects), so this needs another route: for example storing the keystore as a GitHub Actions secret and signing in CI. If he no longer has the v1.3 key, the fallback is a new key and a one-time uninstall for everyone.
3. He has not said whether preview 2 or the v1.4 test APK looks right on his phone. He said "merge it" before reporting.
4. `docs/preview.png` in the README only shows the tile and icon, not the new setup screen.

## Never do again

- Shipping a cluttered, misaligned screen.
- Sending CI artifact links instead of the APK file.
- Leaving the version number unbumped on preview builds (it confused which design he had).
