package eclipse.vtk.parts;

import jakarta.annotation.PostConstruct;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.FillLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;

public class DiagnosticPart {

    public DiagnosticPart() {

        System.out.println("DiagnosticPart constructor called");
    }

    @PostConstruct
    public void createControls(Composite parent) {

        System.out.println("DiagnosticPart @PostConstruct called");

        parent.setLayout(new FillLayout());

        Label label = new Label(parent, SWT.CENTER);
        label.setText("E4 part loading works");
    }
}
