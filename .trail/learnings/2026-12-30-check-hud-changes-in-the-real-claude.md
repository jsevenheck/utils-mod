---
title: Check HUD changes in the real client on a headless machine by forcing EGL
author: Claude
date: 2026-12-30
branch: claude/lucid-bohr-0w618m
cost: { minutes: 1, tokens: 1430 }
id: l-68e9c2fa
scope: repo
status: active
src: agent
---

## Decided
Visible HUD changes can be checked in the real game client on a headless Linux machine with a virtual display and software OpenGL, as long as the window library is forced to use EGL.

In the code: install JDK 25, xvfb, xdotool and Mesa; start Xvfb, then run `sh gradlew runClient` with `SDL_VIDEO_FORCE_EGL=1 SDL_VIDEO_X11_FORCE_EGL=1 LIBGL_ALWAYS_SOFTWARE=1`. Drive the menus and chat commands with xdotool and capture with ImageMagick `import -window root`.

## Tried and ruled out
- Default OpenGL through GLX: fails with "Couldn't find matching GLX visual", even though glxinfo works on the same display.
- Software Vulkan (lavapipe): Minecraft skips CPU devices and reports "No Vulkan capable devices".

## Watch out
Other players' locator dots need a second client, so this setup alone does not cover them.
