package eclipse.vtk;

import org.eclipse.swt.widgets.Composite;

import eclipse.vtk.canvas.CanvasFactory;

public class CanvasLoader {

    static CanvasFactory factory = new CanvasFactory();

    public static Composite createCanvas( Composite parent, int style ) {

        return factory.createCanvas( parent, style );
    }
}
