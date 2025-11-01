package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7uP */
/* loaded from: classes5.dex */
public final class C168547uP {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(68360);

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    public final Integer A01(FbUserSession fbUserSession) {
        int iAtr = C273418w.A0B(this.A01).Atr(C18O.A0K(C1DM.A3v, ((FbUserSessionImpl) fbUserSession).A00), A00(C0RG.A00));
        for (Integer num : C0RG.A00(3)) {
            if (A00(num) == iAtr) {
                return num;
            }
        }
        throw AbstractC10760Rg.A03("Invalid value ", iAtr);
    }

    public final void A02(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(num, 1);
        C28051Cd c28051CdA0K = C18O.A0K(C1DM.A3v, ((FbUserSessionImpl) fbUserSession).A00);
        C48c c48cA0A = C273418w.A0A(this.A01);
        c48cA0A.Ck8(c28051CdA0K, A00(num));
        c48cA0A.commit();
    }

    @NeverInline
    public final boolean A03(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        return threadKey.A1B() && A04(fbUserSession, z);
    }

    public final boolean A04(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (!new C165737od(fbUserSession).A00(EnumC165757of.A03)) {
            return false;
        }
        C4A5 c4a5A0Q = AbstractC165617oR.A0Q(this.A00);
        return z ? C18N.A1X(c4a5A0Q, 72343368276912015L) : C18N.A1V(C1DO.A0A, c4a5A0Q, 72343368276912015L);
    }
}
