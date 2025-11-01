package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.67R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67R {
    public final ThreadKey A03;
    public final FbUserSession A04;
    public final C273418w A00 = C273518x.A00(66918);
    public final C273418w A02 = C273318u.A00(66060);
    public final C273418w A01 = C273518x.A00(66919);

    public C67R(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A04 = fbUserSession;
        this.A03 = threadKey;
    }

    public static final void A00(C67R c67r, String str, int i, int i2) {
        ((MessagingPerformanceLogger) c67r.A00.A00.get()).A0S(i, str);
        ((C112185Nj) c67r.A02.A00.get()).A01(i2, i, str);
        synchronized (c67r.A01.A00.get()) {
        }
    }
}
