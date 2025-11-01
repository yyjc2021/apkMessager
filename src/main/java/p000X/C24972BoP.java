package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.BoP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24972BoP extends C1H4 {
    public static final long A04 = Double.doubleToRawLongBits(64.0d);
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public BOZ A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BOY boyA0w;
        HT4 ht4A0J;
        String strA0k;
        BOY boyA0w2;
        C23672BHh c23672BHhA0w;
        HT4 ht4;
        String strA0n;
        C24750yX.A0G(c479229a, 0);
        BOZ boz = this.A02;
        if (boz == null || (boyA0w = boz.A0w()) == null || (ht4A0J = C18N.A0J(boyA0w, C23673BHi.class, 3029410, 1072162971)) == null || (strA0k = ht4A0J.A0k()) == null || (boyA0w2 = boz.A0w()) == null || (c23672BHhA0w = boyA0w2.A0w()) == null || (ht4 = (HT4) c23672BHhA0w.A0P(C23671BHg.class, -1403390082)) == null || (strA0n = ht4.A0n()) == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61672qw.A00(null, num, 1.0f, 1), C0RG.A07, 0, AbstractC22359AkK.A07()), C0RG.A05, 0, A04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.FLEX_END;
        long jA07 = AbstractC22357AkI.A07();
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(null, num2, 0, jA07), C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C18O.A1L(fbUserSession, 1, migColorScheme);
        C24750yX.A0G(num2, 4);
        C24374Bel c24374Bel = new C24374Bel();
        c24374Bel.A00 = fbUserSession;
        c24374Bel.A03 = strA0n;
        c24374Bel.A01 = migColorScheme;
        c24374Bel.A02 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c24374Bel);
        c2h4A0V2.A00(C2H5.A0m(c41681s63, c2h4A0V3, null, c28u, enumC49622Gn));
        c2h4A0V.A00(C2H5.A0l(c41681s62, c2h4A0V2, c29xA002, c28u, enumC49622Gn));
        AbstractC22363AkO.A1J(c2h4A0V, C01882._name_removed__res_0x7f19001b);
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num2, C28u.STRETCH, 1), num, 0.0f, 1), C0RG.A0u, 2, true);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        long jA06 = AbstractC165617oR.A06();
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1N(migColorScheme, 4, interfaceC187048r6);
        C9NW c9nw = new C9NW();
        c9nw.A02 = fbUserSession;
        c9nw.A05 = strA0k;
        c9nw.A00 = 7;
        c9nw.A04 = migColorScheme;
        c9nw.A03 = interfaceC187048r6;
        c9nw.A01 = jA06;
        c9nw.A06 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c9nw, c41681s62, c2h4A0V4, c2h4A0V, c29xA0R);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
