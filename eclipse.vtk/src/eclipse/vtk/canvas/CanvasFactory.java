package eclipse.vtk.canvas;

import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Composite;

import eclipse.vtk.ICanvasFactory;
import eclipse.vtk.InitVTK;

public class CanvasFactory implements ICanvasFactory {

    private void loadNativeLibraries() {

        InitVTK.INSTANCE.init();
    }

    @Override
    public Canvas createCanvas( Composite parent, int style ) {

        loadNativeLibraries();
        return new ViewportCanvas( parent, style );
    }

}
