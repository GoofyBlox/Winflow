// IControlService.aidl
package com.winflow.app;

// Declare any non-default types here with import statements
import com.winflow.app.bean.MotionEventBean;
import com.winflow.app.callback.IOnRotationChangedListener;
import com.winflow.app.callback.IAppRunningListener;
import android.view.MotionEvent;

interface IControlService {
    boolean init();
    void pressBack(int displayId);
    void touch(in MotionEventBean motionEventBean);
    boolean moveStack(int displayId);
    boolean execShell(String command, boolean useRoot);
}