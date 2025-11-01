package p000X;

import android.app.NotificationManager;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.2iO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC57812iO {
    public static final int A00(NotificationManager notificationManager) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = AbstractC57822iP.A01.invoke(notificationManager, null);
            if (objInvoke != null) {
                return ((Number) objInvoke).intValue();
            }
            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            throw C0RU.createAndThrow();
        } catch (ReflectiveOperationException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static final boolean A01(NotificationManager notificationManager) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = AbstractC57822iP.A00.invoke(notificationManager, null);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            throw C0RU.createAndThrow();
        } catch (ReflectiveOperationException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
