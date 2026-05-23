package eclipse.vtk;

import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.widgets.Widget;

import vtk.vtkRenderWindow;

public interface ICanvasVTK {

	public vtkRenderWindow createRenderWindow(boolean bMSAA);

	public void destroyRenderWindow(vtkRenderWindow window);

	public long getHandle();

	public Widget getCanvas();

	public Point getSize();

}
