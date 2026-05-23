package eclipse.vtk;

import org.eclipse.swt.widgets.Composite;

public interface ICanvasFactory {

    Composite createCanvas( Composite parent, int style );

}
