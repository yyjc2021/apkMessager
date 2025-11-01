package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DSU implements E8T {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C22833AsR A01;
    public final /* synthetic */ C25136Br3 A02;

    public DSU(FbUserSession fbUserSession, C22833AsR c22833AsR, C25136Br3 c25136Br3) {
        this.A02 = c25136Br3;
        this.A00 = fbUserSession;
        this.A01 = c22833AsR;
    }

    @Override // p000X.E8T
    public final void CZ9(int i) {
        C25136Br3 c25136Br3 = this.A02;
        B60 b60 = c25136Br3.A05.A00;
        b60.A00 = i;
        if (i == 1) {
            b60.A0A = true;
            C273418w.A0G(b60.A0I);
            if (b60.A02 != null) {
                boolean zA1X = C18N.A1X(C1CO.A03(), 72341143483914831L);
                C21D c21d = b60.A05;
                if (zA1X) {
                    if (c21d != null) {
                        Context contextRequireContext = b60.requireContext();
                        C37601jo c37601joA0W = AbstractC22357AkI.A0W(b60.A0K);
                        if (b60.A02 != null) {
                            c21d.A03(contextRequireContext, b60.A0M, null, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", C18N.A08(C37601jo.A00(c37601joA0W), 36604554564934895L), true, false, false);
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                    C24750yX.A0O("inboxPymkRepository");
                } else {
                    if (c21d != null) {
                        Context contextRequireContext2 = b60.requireContext();
                        C37601jo c37601joA0W2 = AbstractC22357AkI.A0W(b60.A0K);
                        if (b60.A02 != null) {
                            c21d.A05(contextRequireContext2, b60.A0M, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", C18N.A08(C37601jo.A00(c37601joA0W2), 36604554564934895L));
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                    C24750yX.A0O("inboxPymkRepository");
                }
            } else {
                C24750yX.A0O("fbUserSession");
            }
            throw C0RU.createAndThrow();
        }
        B60.A03(b60, C18N.A0c());
        if (i != 0) {
            if (i == 1) {
                C25136Br3.A05(C2KL.SINGLE_CLICK, this.A01, c25136Br3);
                return;
            }
            return;
        }
        C22833AsR c22833AsR = this.A01;
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A07;
        c22833AsR.A06(null, c25136Br3.A01, c2kn, C2KO.A0i, C2KS.A0w, c2kl, null, null, "requests", null, null);
    }
}
