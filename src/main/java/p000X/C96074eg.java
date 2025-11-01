package p000X;

import android.app.ActivityManager;
import android.app.IActivityManager;
import android.os.IBinder;
import java.lang.reflect.Method;

/* renamed from: X.4eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96074eg {
    public static final C96074eg A01 = new C96074eg();
    public final IActivityManager A00;

    public C96074eg() {
        IActivityManager iActivityManager = null;
        try {
            Method declaredMethod = ActivityManager.class.getDeclaredMethod("getService", null);
            declaredMethod.setAccessible(true);
            iActivityManager = (IActivityManager) declaredMethod.invoke(null, null);
        } catch (Throwable unused) {
        }
        this.A00 = iActivityManager;
    }

    public void A00(IBinder.DeathRecipient deathRecipient) {
        IActivityManager iActivityManager = this.A00;
        if (iActivityManager != null) {
            try {
                IBinder iBinderAsBinder = iActivityManager.asBinder();
                if (iBinderAsBinder != null) {
                    iBinderAsBinder.linkToDeath(deathRecipient, 0);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
