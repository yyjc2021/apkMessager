package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5TT */
/* loaded from: classes4.dex */
public final class C5TT {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(131079);

    public static final C28051Cd A00(C5TT c5tt, String str) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C4JC c4jcA06 = ((C29051Hk) c5tt.A01.A00.get()).A05(AbstractC28041Cc.A0B, "messenger/featurelimits/", true).A06(str);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public final long A01(String str) {
        return ((FbSharedPreferences) this.A00.A00.get()).AxM(A00(this, str), 0L);
    }

    public final void A02() {
        C48c c48cEdit = ((FbSharedPreferences) this.A00.A00.get()).edit();
        c48cEdit.Cph(((C29051Hk) this.A01.A00.get()).A05(AbstractC28041Cc.A0B, "messenger/featurelimits/", true));
        c48cEdit.commit();
    }

    public final void A03(String str, long j) {
        C28051Cd c28051CdA00 = A00(this, str);
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.CkB(c28051CdA00, j);
        c48cA0A.commit();
    }

    public final boolean A04(String str) {
        return ((FbSharedPreferences) this.A00.A00.get()).BRj(A00(this, str));
    }
}
