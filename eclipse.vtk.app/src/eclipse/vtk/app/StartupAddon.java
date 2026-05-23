package eclipse.vtk.app;

import jakarta.annotation.PostConstruct;

import org.eclipse.e4.ui.model.application.MApplication;
import org.eclipse.e4.ui.model.application.ui.basic.MPart;
import org.eclipse.e4.ui.model.application.ui.basic.MPartSashContainer;
import org.eclipse.e4.ui.model.application.ui.basic.MPartStack;
import org.eclipse.e4.ui.model.application.ui.basic.MTrimmedWindow;
import org.eclipse.e4.ui.workbench.modeling.EModelService;

public class StartupAddon {

    @PostConstruct
    public void init(MApplication application, EModelService modelService) {

        System.out.println("StartupAddon called");

        MTrimmedWindow window = (MTrimmedWindow) modelService.find("org.eclipse.e4.window.main", application);

        if (window == null) {
            throw new IllegalStateException("Main window not found.");
        }

        MPartSashContainer sash = modelService.createModelElement(MPartSashContainer.class);
        sash.setElementId("eclipse.vtk.partsash");
        sash.setToBeRendered(true);
        sash.setVisible(true);

        MPartStack stack = modelService.createModelElement(MPartStack.class);
        stack.setElementId("eclipse.vtk.partstack");
        stack.setToBeRendered(true);
        stack.setVisible(true);

        MPart part = modelService.createModelElement(MPart.class);
        part.setElementId("eclipse.vtk.part.viewport");
        part.setLabel("VTK Viewport");
        part.setContributionURI("bundleclass://eclipse.vtk.app/eclipse.vtk.parts.ViewportPart");
        part.setToBeRendered(true);
        part.setVisible(true);

        stack.getChildren().add(part);
        stack.setSelectedElement(part);

        sash.getChildren().add(stack);
        sash.setSelectedElement(stack);

        window.getChildren().clear();
        window.getChildren().add(sash);
    }
}