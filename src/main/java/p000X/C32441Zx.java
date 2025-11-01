package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32441Zx {
    public static final C32441Zx A00 = new C32441Zx();

    public final void A00(FbUserSession fbUserSession, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, C32471a2 c32471a2, String str, String str2) {
        C24750yX.A0G(lightweightQuickPerformanceLogger, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(c32471a2, 3);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str3 = fbUserSessionImpl.A02;
        String str4 = fbUserSessionImpl.A01;
        int iHashCode = AbstractC066106z.A00().hashCode();
        long jCurrentMonotonicTimestampNanos = lightweightQuickPerformanceLogger.currentMonotonicTimestampNanos();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        lightweightQuickPerformanceLogger.markerStart(43258101, iHashCode, jCurrentMonotonicTimestampNanos, timeUnit);
        String str5 = c32471a2.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(43258101, iHashCode, "user_id_matches", str5 != null ? str5.equals(str3) : false);
        lightweightQuickPerformanceLogger.markerAnnotate(43258101, iHashCode, "framework", str);
        lightweightQuickPerformanceLogger.markerAnnotate(43258101, iHashCode, "storage_config", str2);
        String str6 = c32471a2.A00;
        lightweightQuickPerformanceLogger.markerAnnotate(43258101, iHashCode, "underlying_id_matches", str6 != null ? str6.equals(str4) : false);
        lightweightQuickPerformanceLogger.markerEnd(43258101, iHashCode, (short) 2, lightweightQuickPerformanceLogger.currentMonotonicTimestampNanos(), timeUnit);
    }
}
