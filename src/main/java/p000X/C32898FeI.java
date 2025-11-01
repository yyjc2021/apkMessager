package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.FeI */
/* loaded from: classes7.dex */
public final class C32898FeI {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    public void A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4, int i, boolean z) {
        G02 g02 = (G02) this.A03.get();
        C0M4 c0m4 = g02.A01.A00;
        g02.A00 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(619057579);
        C18O.A1I(AbstractC22355AkG.A0b(c0m4), "messenger_inbox", g02.A00, false);
        ((C5LB) this.A02.get()).A08(new C30616EWi(fbUserSession, this, 2), AbstractC10760Rg.A0k(str, ".", str2), new HGQ(fbUserSession, this, str2, str, str3, str4, i, z));
    }
}
