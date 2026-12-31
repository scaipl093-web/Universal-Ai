# UniversalAI Hardware Report

## Known reference devices

### Android phone
- Model: Realme 8s 5G
- Android version reported: Android 13
- RAM and free storage: not yet verified for this project.

### Windows PC
- OS: Windows 11 Pro
- CPU: Intel Core i3-10105
- RAM: 8 GB
- GPU: Intel UHD Graphics 630
- Storage: SSD

## Engineering implications

- Keep the Android app lightweight.
- Avoid requiring a large local model on the phone.
- Begin with online inference as an optional capability and local non-model features.
- Benchmark any local model for memory use, speed, heat and battery before enabling it by default.
- On Windows, use CPU-friendly quantized models only after benchmarking.
- Keep model downloads optional and clearly show their storage requirements.

## Unknowns to measure

- Available RAM and storage on the phone and PC.
- Android ABI and supported acceleration paths.
- Battery and thermal behavior under sustained inference.
- Network reliability and data-cost preferences.

No performance guarantee should be made until these are measured.