package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9MA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MA extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public InterfaceC22325Ajm A02;
    public C6T9 A03;
    public C181488gO A04;
    public MigColorScheme A05;
    public Function1 A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2VJ c2vj = (C2VJ) C28231Dh.A01(C41681s6.A00(c41681s6), 68519);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C6T9 c6t9 = this.A03;
        C181488gO c181488gO = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C178278Zr c178278ZrA04 = c6t9.A04(interfaceC187048r6, null, this.A02, c181488gO, null, C5TE.A06, false);
        if (c178278ZrA04 == null) {
            return null;
        }
        C1GB c1gb = c178278ZrA04.A00;
        C29Y c29y = C29X.A02;
        C22597AoG c22597AoG = new C22597AoG(this, 40);
        Integer num = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(null, num, c22597AoG, 2);
        C22597AoG c22597AoG2 = new C22597AoG(this, 41);
        Integer num2 = C0RG.A02;
        C29X c29xA012 = C61692qy.A01(c29xA01, num2, c22597AoG2, 2);
        C2GF c2gf = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(EnumC45451zD.A05);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A07, 0, jA05), num, 0, jA052), num2, 0, C18O.A05(enumC45451zD2));
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(c1gb);
        if (!this.A07) {
            C2GG c2ggA05 = C2GF.A05(c2h4A0V2.A00);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1u, c45761zkA0O);
            c2ggA05.A0G();
            c2ggA05.A0p(24.0f);
            c2ggA05.A0a(24.0f);
            c2ggA05.A0h(24.0f);
            c2ggA05.A0g(24.0f);
            AbstractC93744aC.A1E(c2ggA05, enumC45451zD2);
            c2ggA05.A2P(interfaceC187048r6.BOW());
            c2ggA05.A0D();
            c2gf = c2ggA05.A00;
        }
        c2h4A0V2.A00(c2gf);
        String strA03 = c2vj.A03(c181488gO.A03.A05);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A05;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), C0RG.A0N, 1, C18O.A05(enumC45451zD)), num3, 1, C18O.A05(enumC45451zD2)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA03, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V.A00(C2H5.A0m(c41681s62, c2h4A0V2, c29xA00, c28u, enumC49622Gn));
        C51542Pz c51542PzA05 = C51532Py.A05(c41681s62);
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(migColorScheme.Aw9());
        c51542PzA05.A2P(0.8f);
        AbstractC165617oR.A1E(c51542PzA05, enumC45451zD2);
        c51542PzA05.A0w(60.0f);
        return AbstractC165607oQ.A0Y(c51542PzA05.A2N(), c41681s6, c2h4A0V, c29xA012);
    }
}
