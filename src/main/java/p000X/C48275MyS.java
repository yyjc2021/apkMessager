package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.MyS */
/* loaded from: classes9.dex */
public final class C48275MyS {
    public final /* synthetic */ C46348Lxe A00;

    public C48275MyS(C46348Lxe c46348Lxe) {
        this.A00 = c46348Lxe;
    }

    public void A00(String str) {
        C46348Lxe c46348Lxe = this.A00;
        FbUserSession fbUserSessionA0F = ECI.A0F(c46348Lxe.A02);
        if (str.equals("DEBIT_CARD")) {
            MH2 mh2 = MH2.NEW;
            c46348Lxe.A00.getString(2132017998);
            C46348Lxe.A00(fbUserSessionA0F, c46348Lxe, new C49732Nvq(fbUserSessionA0F, c46348Lxe), mh2);
        }
    }
}
