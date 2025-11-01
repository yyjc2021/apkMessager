package p000X;

import android.app.Activity;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.3ED, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3ED {
    public static final void A00(Activity activity, boolean z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(activity, 0);
        if (Build.VERSION.SDK_INT >= 33) {
            activity.setRecentsScreenshotEnabled(!z);
            return;
        }
        try {
            Method method = Activity.class.getMethod("setDisablePreviewScreenshots", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(activity, Boolean.valueOf(z));
        } catch (IllegalAccessException | InvocationTargetException e) {
            C18960nH.A0Q("RecentsScreenshotUtil", e, "Could not invoke setDisablePreviewScreenshots().");
        } catch (NoSuchMethodException e2) {
            C18960nH.A0Q("RecentsScreenshotUtil", e2, "Could not get setDisablePreviewScreenshots().");
        }
    }
}
