package p000X;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.os.PowerManager;

/* renamed from: X.0dN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC14300dN {
    public static final boolean A01(int i) {
        ActivityThread activityThreadA00 = AbstractC17070ja.A00();
        if (activityThreadA00 == null) {
            throw AnonymousClass001.A0O();
        }
        Application application = activityThreadA00.getApplication();
        C24750yX.A0C(application);
        if (application.getBaseContext() != null) {
            ActivityThread activityThreadA002 = AbstractC17070ja.A00();
            if (activityThreadA002 == null) {
                throw AnonymousClass001.A0O();
            }
            Application application2 = activityThreadA002.getApplication();
            C24750yX.A0C(application2);
            PowerManager powerManager = (PowerManager) application2.getSystemService("power");
            if (powerManager == null) {
                throw AnonymousClass001.A0O();
            }
            if (i <= (powerManager.isInteractive() ? 100 : 325)) {
                return true;
            }
        }
        return false;
    }

    public static final int A00() {
        ActivityThread activityThreadA00 = AbstractC17070ja.A00();
        if (activityThreadA00 == null) {
            throw AnonymousClass001.A0O();
        }
        Application application = activityThreadA00.getApplication();
        C24750yX.A0C(application);
        if (application.getBaseContext() == null) {
            return Integer.MAX_VALUE;
        }
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance;
    }
}
