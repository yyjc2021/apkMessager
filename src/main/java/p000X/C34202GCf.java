package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.GCf */
/* loaded from: classes7.dex */
public final class C34202GCf {
    public final C273418w A01 = C273318u.A00(98359);
    public final C273418w A00 = C273518x.A00(101327);
    public final C273418w A03 = C273318u.A00(82350);
    public final C273418w A02 = C273318u.A00(82349);

    public final void A00(Context context, C2ON c2on, FbUserSession fbUserSession, User user, C5TO c5to, String str) {
        C24750yX.A0I(fbUserSession, context);
        CNE cne = (c5to == null || c5to.A02 == null || c5to.A03 == null) ? CNE.FIRST_PARTY : CNE.UGC;
        C1CP c1cpA0j = ECH.A0j(user);
        c1cpA0j.A21 = C18O.A1W(cne, CNE.UGC);
        c1cpA0j.A1D = String.valueOf(c5to != null ? c5to.A04 : null);
        User userA11 = ECF.A11(c1cpA0j);
        ((D9J) C273418w.A0D(this.A02)).A05(cne, c2on, userA11.A0a.displayName, String.valueOf(c5to != null ? c5to.A04 : null));
        ((GK1) C273418w.A0D(this.A01)).A01(context, fbUserSession, userA11, ((C34371GKh) C273418w.A0D(this.A00)).A02(fbUserSession, c5to, str).toString());
    }

    public final void A01(Context context, C2ON c2on, FbUserSession fbUserSession, User user, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        int i;
        String strA0f;
        AbstractC93764aE.A13(fbUserSession, context, str);
        C24750yX.A0G(str2, 4);
        CNE cne = str3 != null ? CNE.UGC : CNE.FIRST_PARTY;
        C1CP c1cpA0j = ECH.A0j(user);
        c1cpA0j.A21 = C18O.A1W(cne, CNE.UGC);
        c1cpA0j.A1D = str;
        User userA11 = ECF.A11(c1cpA0j);
        ((D9J) C273418w.A0D(this.A02)).A05(cne, c2on, userA11.A0a.displayName, str);
        C34371GKh c34371GKh = (C34371GKh) C273418w.A0D(this.A00);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c34371GKh.A01);
        if (str4.equals(C34781ei.A0E(fbUserSession))) {
            c0m4A0I.get();
            strA0f = C34781ei.A0A();
        } else {
            Context context2 = c34371GKh.A00;
            if (z2) {
                i = 2132029178;
            } else {
                i = 2132018227;
                if (z) {
                    i = 2132030072;
                }
            }
            strA0f = C18O.A0f(context2, str2, i);
            if (strA0f == null) {
                strA0f = C18N.A0t(context2, 2132018226);
            }
        }
        ((GK1) C273418w.A0D(this.A01)).A01(context, fbUserSession, userA11, strA0f.toString());
    }
}
