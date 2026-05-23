# eclipseVTK

Eclipse e4/RCP application demonstrating a direct VTK 9 integration into SWT.

This project embeds a VTK render window directly into an SWT `Canvas` by using the SWT native window handle. It does **not** use an AWT/Swing bridge and does **not** require `vtkPanel`, `vtkCanvas`, `SWT_AWT`, or an embedded AWT frame.

Mouse interaction is handled directly from SWT events and piped into the VTK render/interactor layer.

The app must must be started with the lib dir in java.library.path and additonally and on system path.

## Features

- Eclipse e4/RCP application model integration
- Direct VTK 9 render window embedding in SWT
- No AWT bridge
- No Swing dependency for rendering
- Native SWT `Canvas` as the VTK render target
- SWT mouse-event forwarding to VTK
- Bundled VTK 9 Java build
- Separate application and VTK integration bundles

## Project structure

```text
eclipseVTK/
├── eclipse.vtk.app/
│   ├── Application.e4xmi
│   ├── plugin.xml
│   ├── META-INF/
│   │   └── MANIFEST.MF
│   └── src/
│       └── eclipse/vtk/app/parts/
│           └── ViewportPart.java
│
└── eclipse.vtk/
    ├── META-INF/
    │   └── MANIFEST.MF
    ├── vtk.jar
    └── src/
        └── eclipse/vtk/
            ├── CanvasLoader.java
            ├── ICanvasFactory.java
            ├── ICanvasVTK.java
            └── canvas/
                ├── CanvasFactory.java
                └── ViewportCanvas.java
