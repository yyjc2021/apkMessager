package p000X;

import android.system.Os;
import android.system.OsConstants;

/* renamed from: X.0Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC10090Of {
    public static final long A00;

    static {
        long jSysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
        A00 = jSysconf > 0 ? jSysconf : 100L;
    }
}
