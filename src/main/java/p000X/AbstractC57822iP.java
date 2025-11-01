package p000X;

import android.app.NotificationManager;
import java.lang.reflect.Method;

/* renamed from: X.2iP */
/* loaded from: classes2.dex */
public abstract class AbstractC57822iP {
    public static Method A00;
    public static Method A01;

    static {
        try {
            A01 = NotificationManager.class.getMethod("getBubblePreference", null);
            A00 = NotificationManager.class.getMethod("areBubblesEnabled", null);
        } catch (ReflectiveOperationException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
