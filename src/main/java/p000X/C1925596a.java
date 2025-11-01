package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.96a */
/* loaded from: classes5.dex */
public final class C1925596a {
    public ThreadSummary A00;
    public final C273418w A01;
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C1Ae A06;

    public C1925596a(C1Ae c1Ae) {
        this.A06 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = C273318u.A03(interfaceC76673fl, 67176);
        this.A04 = C273318u.A03(interfaceC76673fl, 69118);
        this.A05 = C273318u.A03(interfaceC76673fl, 67130);
        this.A01 = C273518x.A00(68559);
    }

    public final int A00(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(this.A01);
        boolean zA00 = C143016mQ.A00(fbUserSession, threadKey);
        return z ? zA00 ? 2132034816 : 2132034818 : zA00 ? 2132034815 : 2132034817;
    }
}
