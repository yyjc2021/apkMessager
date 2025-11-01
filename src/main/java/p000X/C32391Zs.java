package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.1Zs */
/* loaded from: classes2.dex */
public final class C32391Zs {
    public final C273418w A00 = C273518x.A00(65673);
    public final C273418w A01 = C273518x.A00(67163);
    public final C32401Zt A02 = (C32401Zt) C272118f.A01(65672);

    public static final InterfaceC056402f A00(FbUserSession fbUserSession, C32391Zs c32391Zs, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C1S3 c1s3A00 = AbstractC32431Zw.A00(i);
        C24750yX.A0C(c1s3A00);
        if (c1s3A00.A02) {
            C32441Zx c32441Zx = C32441Zx.A00;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C32411Zu.A00((C32411Zu) c32391Zs.A01.A00.get());
            c32391Zs.A00.A00.get();
            String strA01 = AbstractC32431Zw.A01(i);
            C24750yX.A0C(strA01);
            c32441Zx.A00(fbUserSession, lightweightQuickPerformanceLoggerA00, ((C32461a0) C272118f.A01(67164)).A00, "FbLightSharedPreferencesProvider", strA01);
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return ((C32451Zy) c32391Zs.A00.A00.get()).A01(new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), i);
    }
}
