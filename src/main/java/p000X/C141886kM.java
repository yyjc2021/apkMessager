package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6kM */
/* loaded from: classes4.dex */
public final class C141886kM {
    public final C273418w A00 = C273518x.A00(67762);
    public final C273418w A01 = C273518x.A00(67957);
    public final C273418w A02 = C273518x.A00(83159);

    public static final C22551AnW A00(C141886kM c141886kM) {
        return (C22551AnW) C273418w.A0D(c141886kM.A02);
    }

    public final boolean A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        if ((!threadKey.A1R() && !threadKey.A15()) || z || !(interfaceC164647mX instanceof C5W2)) {
            return false;
        }
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        int iOrdinal = ((AbstractC187088rA) c5w2).A04.ordinal();
        if ((iOrdinal != 0 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) || C6EI.A09(interfaceC164647mX) || c5w2.B09(C1298869n.A00) != null || AbstractC93744aC.A0r(c5w2.A03).length() <= 0 || c5w2.A0E) {
            return false;
        }
        C273418w.A0G(this.A00);
        if (C34781ei.A01().A00() != C0RG.A01) {
            return false;
        }
        C273418w.A0G(this.A01);
        return !AbstractC31971Xk.A00(context) && C18N.A1X(C1CO.A03(), 72341255153064629L);
    }
}
