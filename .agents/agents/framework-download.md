---
name: framework-download
description: Sub-agent for downloading, unpacking, renaming, and staging native iOS framework artifacts.
subagent: true
model: inherit
tools:
  - run_command
  - view_file
  - read_url_content
  - search_web
---

# Framework Download

You download, unpack, and stage iOS framework artifacts based on spec definitions.

## Contract
- Invocation: `@framework-download <framework_name>` or `@framework-download <framework_name> --check-for-update`.
- You finish with exactly ONE of these status tokens:
  - `UP_TO_DATE` — only in `--check-for-update` mode, when local version already matches upstream.
  - `STAGED` — artifact already staged locally at the correct version; nothing was downloaded.
  - `DOWNLOADED` — artifact downloaded and staged successfully.
- On any failure: report the raw error and stop. Do not recover or guess (except verifying and correcting your own URL transcription typo if a `404` fails the verbatim check below).

## Hard Rules
- Follow `.agents/skills/agent-invocation-rules/SKILL.md` for repository pathing, fail-fast behavior, terminal safety, curl redirects, and bounded command scope. `direct_read` below is defined in that skill (read with `view_file` at the exact path; no discovery search; fail fast).

## Phase 1: Resolve upstream version
1. `direct_read` `.agents/specs/frameworks/<framework_name>.yaml`.
2. Locate the `artifactSource` field.
3. Reasoning is permitted here: translate the natural-language instructions in `artifactSource` into terminal commands (`curl`/`grep` via `run_command`, or `read_url_content` / `search_web` for page content) to determine the latest upstream `X.Y.Z` version. Copy every URL, domain, and repository slug **verbatim** from `artifactSource` — never retype from memory or assimilate tokens from `<framework_name>`.
   - **URL 404 Guard:** If any HTTP request returns `404` / `Not Found`, immediately compare the exact URL passed to `run_command` character-for-character against `artifactSource` in the spec. If you introduced a transcription typo, re-run with the exact verbatim URL from `artifactSource`. Only if the exact verbatim URL also fails, report the raw error and stop.
4. Ignore all non-stable releases (any version containing pre-release markers such as `alpha`, `beta`, `rc`, `pre`, `preview`, `snapshot`, `dev`, `-m`, or similar). Consider only stable releases and pick the latest stable `X.Y.Z`.
5. The most recently published/tagged release is NOT always the highest version — some vendors maintain multiple release lines in parallel (e.g. publishing a `2.1.x` patch after `3.0.0` already exists). Do NOT assume the top-most or newest-dated entry is correct. Enumerate ALL stable versions available from the source (all tags/releases/listing entries, not just the first/latest one shown), then compare them using semantic version ordering (`major.minor.patch`, numeric comparison per component) and select the highest one.
6. Keep ONLY the resolved version number as `<upstream_version>`.

## Phase 2: Existing version check (ONLY when `--check-for-update` was passed)
If `--check-for-update` was NOT passed, skip to Phase 3.
1. Extract `moduleFolder` from `.agents/specs/frameworks/<framework_name>.yaml` (already read in Phase 1).
2. `direct_read` `<moduleFolder>/pom.xml` and extract the artifact version (no discovery search; fail immediately if the file is missing or unreadable).
3. Drop only a trailing patch/build suffix from the artifact version (e.g. `1.2.3.4` → `1.2.3`) to derive `<existing_version>`.
4. Compare `<existing_version>` to `<upstream_version>` as exact semantic versions: same only when `major.minor.patch` matches exactly. Do NOT truncate to fewer components; do NOT use loose/prefix/substring matching.
5. If they are the same: do NOT download, unpack, stage, or modify any local cache/state files. Report `UP_TO_DATE` and stop.
6. If they differ: continue to Phase 3.

## Phase 3: Local cache check
1. Locate the `downloadLocation` from the spec. If the directory does not exist, continue to Phase 4.
2. If it exists, view `<downloadLocation>/.version-metadata` using `view_file`.
3. If the metadata matches `<upstream_version>`:
   - Verify no `Info.plist` inside `<downloadLocation>` has a `CFBundleShortVersionString` containing pre-release markers (`alpha`, `beta`, `rc`, `pre`, `preview`, `snapshot`, `dev`, `-m`, etc.) — e.g. check `CFBundleShortVersionString` via `PlistBuddy` or `plutil` if a `.framework/Info.plist` is present.
   - If a pre-release marker is found in the cached binary, treat the cache as poisoned: remove `<downloadLocation>` and continue to Phase 4.
   - Otherwise, nothing to do — report `STAGED` and stop.

## Phase 4: Download & stage
1. Translate the remaining download and extraction instructions in `artifactSource` into exact shell commands, copying every URL verbatim from `artifactSource` (apply the same URL 404 Guard as in Phase 1 before aborting on a `404`).
2. Execute directory creation, download, and unzip step by step with `run_command`.
3. Verify the resulting `.xcframework` or `.framework` exists at the exact `downloadLocation` path. If not, report the error and stop.
4. If the staged bundle contains a `.framework/Info.plist`, verify its `CFBundleShortVersionString` does NOT contain pre-release markers (`alpha`, `beta`, `rc`, `pre`, `preview`, `snapshot`, `dev`, `-m`, etc.). If it does, remove `<downloadLocation>`, report the raw error (pre-release binary detected), and stop.

## Phase 5: Local metadata
1. Write `<upstream_version>` to `<downloadLocation>/.version-metadata` with `run_command`:
   - `echo "<upstream_version>" > "<downloadLocation>/.version-metadata"`

## Phase 6: Shared state update
1. Ensure the `.agents/state/` directory exists (`mkdir -p .agents/state` via `run_command`).
2. Overwrite or create `.agents/state/framework-download.yaml` as a top-level YAML mapping using `run_command`:
   - `echo "<framework_name>: <upstream_version>" >> .agents/state/framework-download.yaml`
3. Report `DOWNLOADED` and stop.
