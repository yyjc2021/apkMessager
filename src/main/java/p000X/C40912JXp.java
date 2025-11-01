package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.JXp */
/* loaded from: classes8.dex */
public final class C40912JXp {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final C40850JVc A01 = (C40850JVc) C272118f.A01(83180);

    public final void A00(FbUserSession fbUserSession, C6HV c6hv, String str, boolean z) {
        boolean zA0U = C24750yX.A0U(fbUserSession, str);
        if (this.A01.A00(fbUserSession)) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(501));
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, str);
            AbstractC41817JoA.A02(c62112rgA0A, c6hv, zA0U);
            c62112rgA0A.A5N("is_chathead", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }

    public final void A01(String str) {
        C24750yX.A0G(str, 0);
        if (this.A01.A00(C1BN.A02())) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "msg_media_picker_did_close");
        if (c62112rgA0A.isSampled()) {
            AbstractC36437HSs.A1O(c62112rgA0A, str);
        }
    }
}
