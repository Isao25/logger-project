package com.activitylogger.interceptor;

import com.activitylogger.service.LogService;
import javafx.scene.Node;
import javafx.scene.control.TextInputControl;
import javafx.scene.input.MouseEvent;

public class EventInterceptor {
    public static void register(Node node, String componentName) {
        node.addEventHandler(MouseEvent.MOUSE_CLICKED, e ->
            LogService.getInstance().log("CLICK", componentName, "x=" + e.getX() + ", y=" + e.getY())
        );

        if (node instanceof TextInputControl t) {
            t.focusedProperty().addListener((obs, oldValue, newValue) -> {
                if (!newValue) {
                    LogService.getInstance().log("FOCUS_LOST", componentName, t.getText());
                }
            });
        }
    }

}
