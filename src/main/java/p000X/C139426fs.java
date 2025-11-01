package p000X;

import android.content.Context;
import android.util.ArrayMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.6fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139426fs {
    public static final Context A00;
    public static final C273418w A01;
    public static final C273418w A02;
    public static final C273418w A03;
    public static final C273418w A04;
    public static final C273418w A05;
    public static final C139446fu A06;
    public static final C139426fs A07 = new C139426fs();
    public static volatile boolean A08;

    static {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        A05 = C273318u.A01(contextA00, 65552);
        A01 = C273518x.A00(65750);
        A02 = C273518x.A00(131128);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        A00 = contextA002;
        A03 = C273318u.A00(16415);
        A06 = new C139446fu((C0Js) A01.A00.get(), (LightweightQuickPerformanceLogger) A02.A00.get(), (ScheduledExecutorService) A03.A00.get());
        A04 = C273518x.A00(163985);
    }

    public static final Integer A00(long j, long j2) {
        return j == 0 ? C0RG.A00 : (j2 > 0 || j <= 0) ? j > j2 ? C0RG.A0C : j == j2 ? C0RG.A0N : C0RG.A0Y : C0RG.A01;
    }

    public void A01(ArrayMap arrayMap, String str, String str2) {
        C24750yX.A0G(str2, 1);
        if (A08) {
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(A05);
            C139446fu c139446fu = A06;
            C139446fu.A02(c139446fu, new OFB(arrayMap, c139446fu, str, str2));
        }
    }
}
