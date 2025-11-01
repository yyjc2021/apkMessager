package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BnL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24906BnL extends C1H4 {
    public FbUserSession A00;
    public C26785CjW A01;
    public MigColorScheme A02;

    private final AnonymousClass271 A05(C2H4 c2h4, Integer num) {
        int i;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int iIntValue = num.intValue();
        EnumC34131dQ enumC34131dQ = iIntValue != 0 ? iIntValue != 1 ? EnumC34131dQ.A6q : EnumC34131dQ.A47 : EnumC34131dQ.A4M;
        MigColorScheme migColorScheme = this.A02;
        Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, migColorScheme.B2r());
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24750yX.A0F(drawableA0A);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC480029j.A01(c2h4A0V));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c41681s62, 0);
        c49312FhA0g.A2Q();
        c49312FhA0g.A2P();
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(AbstractC22354AkF.A0e(c29xA00, c49312FhA0g), c41681s62, c2h4A0V);
        C41681s6 c41681s63 = c2h4A0P.A00;
        if (iIntValue != 0) {
            i = 2132020028;
            if (iIntValue != 1) {
                i = 2132020027;
            }
        } else {
            i = 2132020029;
        }
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        AbstractC22356AkH.A1N(c2heA05, i);
        c2heA05.A2p(migColorScheme);
        c2heA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19000d);
        c2heA05.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f19001b);
        c2heA05.A1M(C01882._name_removed__res_0x7f19000d);
        AbstractC165627oS.A1G(c2heA05.A2N(), c41681s62, c2h4A0P, c2h4A0V);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        MigColorScheme migColorScheme = this.A02;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22363AkO.A1Q(c2heA05, 2132020031);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c2heA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000d);
        c2heA05.A1L(C01882._name_removed__res_0x7f190092);
        c2heA05.A1M(C01882._name_removed__res_0x7f19000d);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        c2h4A0V.A00(A05(c2h4A0V, C0RG.A00));
        c2h4A0V.A00(A05(c2h4A0V, C0RG.A01));
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(A05(c2h4A0V, C0RG.A0C), c41681s6, c2h4A0V);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A0P.A00);
        c24067BZoA05.A2P(2132020030);
        AbstractC22357AkI.A1C(c24067BZoA05);
        c24067BZoA05.A2R(migColorScheme);
        AbstractC165617oR.A1J(c24067BZoA05, EnumC45451zD.A03, AnonymousClass277.ALL);
        c24067BZoA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000d);
        C29Y c29y = C29X.A02;
        AbstractC22361AkM.A1D(c24067BZoA05, null, C0RG.A1G, C29961E3c.A00(this, 30), 2);
        AbstractC22359AkK.A1I(c24067BZoA05.A2N(), c41681s6, c2h4A0P, c2h4A0V);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
