package eclipse.vtk.viewport;

import eclipse.vtk.ICanvasVTK;
import vtk.vtkRenderer;
import vtk.vtkRenderWindow;

public class VtkRenderContext {

    private final vtkRenderWindow renderWindow;
    private final ICanvasVTK canvas;
    private final vtkRenderer renderer;

    public VtkRenderContext(vtkRenderWindow renderWindow, ICanvasVTK canvas) {

        this.renderWindow = renderWindow;
        this.canvas = canvas;

        renderer = new vtkRenderer();
        renderWindow.AddRenderer(renderer);
    }

    public vtkRenderWindow getRenderWindow() {

        return renderWindow;
    }

    public ICanvasVTK getCanvas() {

        return canvas;
    }

    public vtkRenderer getRenderer() {

        return renderer;
    }

    public void render() {

        renderWindow.Render();
    }
}