package org.example.Navigation;

import org.example.view.View;

import java.util.Stack;

public class ScreenManager {
    private final Stack<View> viewStack = new Stack<>();


    public void navigateTo(View nextView) {
        viewStack.push(nextView);
    }

    public void goBack() {
        if (!viewStack.isEmpty()) viewStack.pop();
    }

    public void start() {
        while (!viewStack.isEmpty()) {
            View currentView = viewStack.peek();

            boolean shouldContinue = currentView.render();

            if (!shouldContinue) goBack();
        }
    }
}
