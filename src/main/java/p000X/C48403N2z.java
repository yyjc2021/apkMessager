package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;

/* renamed from: X.N2z */
/* loaded from: classes9.dex */
public final class C48403N2z {
    public final C273418w A00 = AbstractC93754aD.A0Q(164013);
    public final C273418w A02 = C18N.A0L();
    public final C273418w A01 = C273518x.A00(131140);

    public TriState A00() {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A03();
        if (!fbUserSessionImpl.A04) {
            C28051Cd c28051CdA0S = C18N.A0S(C51H.A02, fbUserSessionImpl.A00);
            if (c28051CdA0S != null) {
                return C273418w.A0B(this.A02).AcA(c28051CdA0S);
            }
        }
        return TriState.UNSET;
    }

    public void A01(boolean z) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A03();
        if (!fbUserSessionImpl.A04) {
            C28051Cd c28051CdA0S = C18N.A0S(C51H.A02, fbUserSessionImpl.A00);
            if (c28051CdA0S != null) {
                C18P.A14(this.A02.A00, c28051CdA0S, z);
            }
        }
        if (((C02S) C273418w.A0D(this.A01)).A02 != C02P.A0Q || A02() == z) {
            return;
        }
        C57218Sj3 c57218Sj3 = (C57218Sj3) C273418w.A0D(this.A00);
        c57218Sj3.A06.A09(c57218Sj3.A04, "user_setting", 0, z ? "on" : "off");
    }

    public boolean A02() {
        return A00().asBoolean(false);
    }
}
