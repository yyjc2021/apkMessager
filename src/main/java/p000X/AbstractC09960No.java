package p000X;

import android.app.ActivityThread;
import android.os.Handler;
import java.lang.reflect.Method;

/* renamed from: X.0No, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09960No {
    public static Handler A00;

    public static Handler A00() throws NoSuchMethodException, SecurityException {
        Handler handler = A00;
        if (handler == null) {
            ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
            Method declaredMethod = ActivityThread.class.getDeclaredMethod("getHandler", null);
            declaredMethod.setAccessible(true);
            handler = (Handler) declaredMethod.invoke(activityThreadCurrentActivityThread, null);
            if (handler == null) {
                throw AnonymousClass001.A0T("main handler unexpectedly null");
            }
            A00 = handler;
        }
        return handler;
    }
}
