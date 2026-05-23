package eclipse.vtk;

import vtk.vtkNativeLibrary;

public class InitVTK {

    public static final InitVTK INSTANCE = new InitVTK();

    private boolean isLoaded;

    public void init() {

        if ( !isLoaded ) {
            
            boolean ok = vtkNativeLibrary.LoadAllNativeLibraries();
            if ( !ok ) {
                throw new IllegalStateException( "VTK native libraries could not be loaded. java.library.path=" + System.getProperty( "java.library.path" ) );
            }

            vtkNativeLibrary.DisableOutputWindow( null );
            isLoaded = true;
        }
    }
}