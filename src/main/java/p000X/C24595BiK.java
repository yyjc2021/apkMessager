package p000X;

import android.text.SpannableString;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiK */
/* loaded from: classes6.dex */
public final class C24595BiK extends C1H4 {
    public EnumC26023CNx A00;
    public FbUserSession A01;
    public C29X A02;
    public C29V A03;
    public C06I A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        C8IE c8ie = (C8IE) AbstractC29061Hl.A06(this.A01, 67894);
        C2GF c2gfA0E = null;
        if (!c8ie.A01()) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C06I c06i = this.A04;
        C29V c29v = this.A03;
        C24750yX.A0J(migColorScheme, c06i);
        if (c8ie.A01()) {
            String strA0P = c41681s6.A0P(2132020972);
            String strA0P2 = c41681s6.A0P(2132020998);
            SpannableString spannableString = new SpannableString(AbstractC10760Rg.A0b(strA0P, strA0P2, ' '));
            C23031Avk c23031Avk = new C23031Avk(5, c06i, c41681s6, migColorScheme);
            int length = strA0P.length();
            spannableString.setSpan(c23031Avk, length + 1, length + strA0P2.length() + 1, 33);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A0s(4.0f);
            c2heA05.A0u(12.0f);
            c2heA05.A0G();
            c2heA05.A2Q();
            c2heA05.A2q(spannableString);
            c2heA05.A2p(migColorScheme);
            c2heA05.A2n(c29v);
            c2heA05.A2W();
            c2h9A2N = c2heA05.A2N();
        } else {
            c2h9A2N = null;
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC22360AkL.A0V(null, new C29706Dwz(27, c479229a, this)).A00(this.A02);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A05) {
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V);
            c2ggA0K.A2S(c45761zkA0O.A05(EnumC34131dQ.A4n, EnumC45771zl.SIZE_16));
            c2ggA0K.A2P(migColorScheme.CsG(c29v));
            c2ggA0K.A0p(16.0f);
            c2ggA0K.A0a(16.0f);
            c2ggA0K.A0s(12.0f);
            c2ggA0K.A2U(ImageView.ScaleType.FIT_CENTER);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA0K);
        }
        c2h4A0V.A00(c2gfA0E);
        return AbstractC165607oQ.A0Z(c2h9A2N, c41681s6, c2h4A0V, c29xA00);
    }
}
