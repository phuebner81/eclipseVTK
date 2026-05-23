package eclipse.vtk.parts;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.inject.Inject;

import org.eclipse.e4.core.contexts.IEclipseContext;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.FillLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;

import eclipse.vtk.CanvasLoader;
import eclipse.vtk.ICanvasVTK;
import vtk.vtkActor;
import vtk.vtkConeSource;
import vtk.vtkPolyDataMapper;
import vtk.vtkRenderWindow;
import vtk.vtkRenderer;

public class ViewportPart {

    public ViewportPart() {

        System.out.println("ViewportPart constructor called");
    }

    private ICanvasVTK canvas;
    private vtkRenderWindow renderWindow;
    private VtkRenderContext renderContext;

    @Inject
    private IEclipseContext context;

    @PostConstruct
    public void createControls(Composite parent) {

        System.out.println("ViewportPart @PostConstruct createControls called");

        parent.setLayout(new FillLayout());

        Object createdCanvas = CanvasLoader.createCanvas(parent, SWT.NONE);

        if (!(createdCanvas instanceof ICanvasVTK)) {
            throw new IllegalStateException("CanvasLoader did not create an ICanvasVTK instance.");
        }

        canvas = (ICanvasVTK) createdCanvas;
        renderWindow = canvas.createRenderWindow(false);

        renderContext = new VtkRenderContext(canvas, renderWindow);

        if (context != null) {
            context.set(VtkRenderContext.class, renderContext);
        }

        parent.layout(true, true);

        Display.getDefault().asyncExec(() -> {
            if (canvas != null && !canvas.getCanvas().isDisposed()) {
                renderWindow.SetSize(canvas.getSize().x, canvas.getSize().y);
                renderContext.render();
            }
        });

        canvas.getCanvas().addListener(SWT.Resize, event -> {
            if (renderWindow != null && canvas != null && !canvas.getCanvas().isDisposed()) {
                renderWindow.SetSize(canvas.getSize().x, canvas.getSize().y);
                renderContext.render();
            }
        });
    }

    @PreDestroy
    public void dispose() {

        if (context != null) {
            context.remove(VtkRenderContext.class);
        }

        if (renderContext != null) {
            renderContext.dispose();
            renderContext = null;
        }

        if (canvas != null && renderWindow != null) {
            canvas.destroyRenderWindow(renderWindow);
            renderWindow = null;
        }
    }

    public static class VtkRenderContext {

        private final ICanvasVTK canvas;
        private final vtkRenderWindow renderWindow;
        private final vtkRenderer renderer;

        public VtkRenderContext(ICanvasVTK canvas, vtkRenderWindow renderWindow) {

            this.canvas = canvas;
            this.renderWindow = renderWindow;

            renderer = new vtkRenderer();
            renderWindow.AddRenderer(renderer);

            vtkConeSource cone = new vtkConeSource();
            cone.SetHeight(3.0);
            cone.SetRadius(1.0);
            cone.SetResolution(48);

            vtkPolyDataMapper mapper = new vtkPolyDataMapper();
            mapper.SetInputConnection(cone.GetOutputPort());

            vtkActor actor = new vtkActor();
            actor.SetMapper(mapper);

            renderer.AddActor(actor);
            renderer.ResetCamera();
        }

        public ICanvasVTK getCanvas() {

            return canvas;
        }

        public vtkRenderWindow getRenderWindow() {

            return renderWindow;
        }

        public vtkRenderer getRenderer() {

            return renderer;
        }

        public void render() {

            if (renderWindow != null) {
                renderWindow.Render();
            }
        }

        public void dispose() {

            if (renderWindow != null && renderer != null) {
                renderWindow.RemoveRenderer(renderer);
            }

            if (renderer != null) {
                renderer.Delete();
            }
        }
    }
}

