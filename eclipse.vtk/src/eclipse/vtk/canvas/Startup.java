
package eclipse.vtk.canvas;

import java.io.File;

public class Startup {

    static native int setenv( String name, String value );

    /**
     * @param name  The name of the environment variable.
     * @param value The new value of the environment variable.
     * @exception RuntimeException if <code>name</code> or <code>value</code> are
     *                             <code>NULL</code> or if the native Windows
     *                             function <code>SetEnvironmentVariable</code>
     *                             failed. Details see <a href=
     *                             "http://msdn.microsoft.com/en-us/library/ms686206%28VS.85%29.aspx"
     *                             >here</a>.
     */
    public static void setEnv( String name, String value ) {

        if ( Startup.setenv( name, value ) == 0 )
            throw new RuntimeException( "Can not set environment variable '" + name + "' to '" + value + "'!" );
    }

    /**
     * Insert the installation directory of DMU.View at the beginning of the
     * environment variable PATH. This is necessary. Otherwise not all shared
     * libraries can not be loaded.
     */
    public static void enhanceEnvironment() {

        String path = System.getenv( "PATH" );
        if ( path == null )
            path = "";
        final String tkHomeDir      = System.getProperty( "TP_TK_INSTDIR", "." );
        final String viewerHomePath = System.getProperty( "view.home.path", "." );
        String       pather         = viewerHomePath + File.separator + "lib" + File.pathSeparator + tkHomeDir + File.separator + "lib" + File.pathSeparator + path;
        Startup.setEnv( "PATH", pather );
    }
}
