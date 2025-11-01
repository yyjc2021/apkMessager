package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;

/* renamed from: X.2mC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2mC {
    public final void A00(Integer num) {
        C48c c48cA0A = C273418w.A0A(AbstractC59312mB.A00);
        c48cA0A.CkF(C18N.A0T(C28991He.A12), AbstractC33494FqX.A00(num));
        c48cA0A.commitImmediately();
    }

    public final void A01(boolean z) {
        C273418w.A0A(AbstractC59312mB.A00).putBoolean(C18N.A0T(((C28991He) C273418w.A0D(AbstractC59312mB.A03)).A0I), z).commitImmediately();
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A03(fbUserSession) && C273418w.A0B(AbstractC59312mB.A00).Ac7(C18N.A0T(((C28991He) C273418w.A0D(AbstractC59312mB.A03)).A0I), true);
    }

    public final boolean A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (TriState.YES != AbstractC59312mB.A01.A00.get()) {
            return false;
        }
        C0M4 c0m4 = AbstractC59312mB.A02.A00;
        return !(((C4BJ) c0m4.get()).BYw() || C273418w.A0B(AbstractC59312mB.A00).BGH(C18N.A0T(C28991He.A14)) == null) || (((C4BJ) c0m4.get()).BYw() && C273418w.A0B(AbstractC59312mB.A00).Ac7(C18N.A0T(((C28991He) C273418w.A0D(AbstractC59312mB.A03)).A0H), C18N.A1X(C1CO.A08(), 36310632785118203L)));
    }

    public final boolean A04(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!A03(fbUserSession)) {
            return false;
        }
        String strA00 = AbstractC33494FqX.A00(C0RG.A01);
        String strBGH = C273418w.A0B(AbstractC59312mB.A00).BGH(C18N.A0T(C28991He.A12));
        if (strBGH == null) {
            strBGH = AbstractC33494FqX.A00(C0RG.A00);
        }
        return C24750yX.areEqual(strA00, strBGH);
    }
}
