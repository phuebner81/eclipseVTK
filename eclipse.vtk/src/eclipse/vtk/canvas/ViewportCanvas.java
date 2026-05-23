package eclipse.vtk.canvas;

import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.internal.DPIUtil;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Composite;

import eclipse.vtk.ICanvasVTK;
import vtk.vtkRenderWindow;

/**
 * canvas for the viewport
 */
public class ViewportCanvas extends Canvas implements ICanvasVTK {

    private Composite       parent;
    private vtkRenderWindow rw;

    public ViewportCanvas( Composite parent, int style ) {

        super( parent, style );
        this.parent = parent;

        this.addDisposeListener( e -> {

            // destroy the renderwindow at SWT dispose event
            if ( rw != null ) {
                destroyRenderWindow( rw );
            }
        } );
    }

    public Integer getDisplayId() {

        return null;
    }

    @Override
    public long getHandle() {

        return handle;
    }
    
    @Override
    public void dispose() {

        super.dispose();
    }

    public Canvas getCanvas() {

        return this;
    }

    @Override
    public void setBounds( int x, int y, int width, int height ) {

        setRedraw( false );
        super.setBounds( x, y, width, height );
        setRedraw( true );
    }

    @Override
    public vtkRenderWindow createRenderWindow( boolean bMSAA ) {

        rw = new vtkRenderWindow();
        rw.SetWindowInfo( String.valueOf( handle ) );
        rw.SetParentInfo( String.valueOf( parent ) );

        //Multisampling fails because of SWT handle logic. 
        //Not setable for now, because handle needs correct pixel fomat and there is no SWT way to set it.
        rw.SetMultiSamples( 0 );

        // rw.LineSmoothingOn(); // Looks crappy compared to AA.
        rw.PointSmoothingOn();
        rw.Start();
        return rw;
    }

    @Override
    public void destroyRenderWindow( vtkRenderWindow window ) {

        if ( window != null ) {

            window.SetWindowInfo( "0" );
            window.SetParentInfo( "0" );
            window.Finalize();
            window.Delete();
        }
    }

}
