package p000X;

import android.os.Process;

/* renamed from: X.0mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18730mj {
    public static final long A00() {
        long j = C17E.A00;
        if (j != -1) {
            return j;
        }
        long startUptimeMillis = Process.getStartUptimeMillis();
        C17E.A00 = startUptimeMillis;
        return startUptimeMillis;
    }
}
