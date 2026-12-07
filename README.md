# rustcanvas-bevy

A [Bevy](https://bevy.org) 3D scene as a native widget slot for [rustcanvas](https://github.com/trmquang93/rustcanvas) apps: Bevy renders into a `CAMetalLayer` view on iOS and a `SurfaceView` on Android, placed where the app's layout puts the slot.

```rust
ui.widget(&rustcanvas_bevy::BevyView::new("scene").props(json!({ "speed": 1.0 })), slot);
```

- The app stays the state of record. Bevy gets state only through the slot's `props` and time only from a clock the host (or a test) passes in; it never sees a raw touch. The slot is `Touch::Pass`, so taps reach the canvas as `Action`s and `describe` / `perform` stay the one input path.
- `BevyWorld<S>` is a headless, deterministic mirror of your `Scene`: it steps with an injected clock, so `describe()` shows entity transforms and flow tests run with no GPU and no simulator.
- Feature `offscreen` adds `offscreen::Offscreen`: headless render plus pixel readback, to verify a scene draws (needs a GPU; Metal on macOS). Not for devices.
- Feature `diag` logs camera and extracted-view counts on the device surface.
- Bevy is pinned (`=0.20.1`) and trimmed to a render-only 3D scene (no audio, ui, gltf, winit). Its MSRV is rustc 1.97.1. A cold build takes minutes.

## Use

Implement `Scene` for your Bevy scene, generate the C ABI the native halves call with `rustcanvas_bevy::ffi!(MyScene)` in the app crate, and register `BevyPlugin`. `example/` is a complete app (a spinning cube with UI around it); run it headless:

```bash
cargo run -q -p bevy_scene --bin bevy_scene-reflex -- -c "ls; do Step; ls"
```

With the `rustcanvas` CLI, `rustcanvas plugin add rustcanvas-bevy` wires the Rust, Swift and Kotlin halves from `rustcanvas-plugin.toml`. Plugin authoring, the wire format and publishing are in [`docs/plugins.md`](https://github.com/trmquang93/rustcanvas/blob/main/docs/plugins.md) and [`docs/publishing.md`](https://github.com/trmquang93/rustcanvas/blob/main/docs/publishing.md) of the rustcanvas repository.

## Status

Early (`0.0.1`, not yet published to crates.io, Maven or tagged for SwiftPM).

| Platform | State |
| --- | --- |
| Headless (`cargo test`) | 18 tests: determinism, flows at three sizes, offscreen render (macOS/Metal) |
| iOS simulator | cube renders and rotates; slot taps and the speed prop work |
| iOS device | not run (frame rate, thermals, shader compile time unknown) |
| Android | `cargo check --target aarch64-linux-android` passes and the Kotlin half compiles; never run on an emulator or device |

## Tests

```bash
cargo test   # 18 tests; example/tests/offscreen.rs renders on the GPU (Metal on macOS)
```

CI (GitHub Actions) runs `cargo fmt --check` and `cargo clippy` on Linux, `swift build` on macOS and the Android module's `assembleDebug`. It does not run `cargo test`: Bevy's render stack needs a GPU and a hosted Linux runner has none.

Depends on the crates.io `rustcanvas` `0.1` (which has the `render` feature the example uses).

Licensed under MIT or Apache-2.0, at your option.
