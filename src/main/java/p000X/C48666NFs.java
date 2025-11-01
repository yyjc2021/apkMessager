package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.NFs */
/* loaded from: classes9.dex */
public final class C48666NFs {
    public final C273418w A01 = ECG.A0M();
    public final C273418w A00 = AbstractC22354AkF.A0C();

    public static final boolean A00(C48666NFs c48666NFs) {
        return ((FbUserSessionImpl) C273418w.A05(c48666NFs.A00)).A04 && !((C4MQ) C273418w.A0D(c48666NFs.A01)).Ac4(18310248741754660L);
    }

    public boolean A01(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342157735090463481L) || C18N.A1X(C1CO.A08(), 2342157735090791165L) || A00(this);
    }

    public boolean A02(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342157735090529018L) || C18N.A1X(C1CO.A08(), 2342157735090856702L) || A00(this);
    }
}
