package com.facebook.storage.monitor.fbapps;

import android.content.Context;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC28041Cc;
import p000X.C05E;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C16320gt;
import p000X.C16390h0;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.C4GL;
import p000X.C4JC;
import p000X.InterfaceC17960lN;

/* loaded from: classes2.dex */
public final class FBAppsStorageResourceMonitor extends C4GL {
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public final C273418w A00;
    public final InterfaceC17960lN A01;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A06;
        C4JC c4jcA06 = c28051Cd.A06("storage.low_space_time");
        C24750yX.A0C(c4jcA06);
        A04 = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("storage.did_enter_low_space");
        C24750yX.A0C(c4jcA062);
        A02 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("storage.very_low_space_time");
        C24750yX.A0C(c4jcA063);
        A05 = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = c28051Cd.A06("storage.did_enter_very_low_space");
        C24750yX.A0C(c4jcA064);
        A03 = (C28051Cd) c4jcA064;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FBAppsStorageResourceMonitor() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        super((C0NH) C272118f.A01(65727), (C05E) C272118f.A01(114690), (LightweightQuickPerformanceLogger) C272118f.A01(131128), scheduledExecutorService);
        this.A01 = (InterfaceC17960lN) C272118f.A01(131160);
        this.A00 = C273518x.A00(65663);
    }

    private final boolean A00(C28051Cd c28051Cd, long j, long j2) {
        C0M4 c0m4 = this.A00.A00;
        long jAxM = ((FbSharedPreferences) c0m4.get()).AxM(c28051Cd, 0L);
        long jNow = this.A01.now();
        if (jNow - TimeUnit.DAYS.toMillis(j) >= jAxM) {
            if (C05E.A01().A07(C0RG.A00) >= j2) {
                return false;
            }
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.CkB(c28051Cd, jNow);
            c48cA0U.commit();
        }
        return true;
    }

    private final boolean A01(C28051Cd c28051Cd, long j, long j2) {
        C0M4 c0m4 = this.A00.A00;
        boolean zAc7 = C18N.A0R(c0m4).Ac7(c28051Cd, false);
        long jA07 = C05E.A01().A07(C0RG.A00);
        if (zAc7) {
            if (jA07 > j2) {
                C18P.A14(c0m4, c28051Cd, false);
                return false;
            }
            return true;
        }
        if (jA07 < j) {
            C18P.A14(c0m4, c28051Cd, true);
            return true;
        }
        return false;
    }

    public boolean A03() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        long j = c16390h0A01.A23;
        long j2 = c16390h0A01.A24;
        if (j > 0) {
            return A00(A04, j, j2);
        }
        long j3 = c16390h0A01.A25;
        return (j2 <= 0 || j3 <= 0) ? this.A03.A07(C0RG.A00) < OdexSchemeArtXdex.MIN_DISK_FREE_FOR_MIXED_MODE : A01(A02, j2, j3);
    }

    public boolean A04() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        long j = c16390h0A01.A26;
        long j2 = c16390h0A01.A27;
        if (j > 0) {
            return A00(A05, j, j2);
        }
        long j3 = c16390h0A01.A28;
        return (j2 <= 0 || j3 <= 0) ? this.A03.A07(C0RG.A00) < 104857600 : A01(A03, j2, j3);
    }
}
