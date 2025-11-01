package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.29h */
/* loaded from: classes2.dex */
public final class C29h extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45J A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC82763se A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC82773sf A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC82783sg A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C479829g A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Float A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;
    public static final C1GB A0F = new C479929i();
    public static final float A0E = EnumC45451zD.A05.A00();

    public C29h() {
        super("SearchBar");
        this.A00 = 6;
        this.A0C = true;
        this.A03 = A0F;
        this.A0D = false;
    }

    public static C480129k A05(C41681s6 c41681s6) {
        return new C480129k(c41681s6, new C29h());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1974694341:
                C4AQ c4aq = c89744Gn.A00.A01;
                boolean z = ((C123565ri) obj).A01;
                InterfaceC82773sf interfaceC82773sf = ((C29h) c4aq).A06;
                if (interfaceC82773sf != null) {
                    interfaceC82773sf.C6U(z);
                    return null;
                }
                return null;
            case -1505368922:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                InterfaceC82783sg interfaceC82783sg = ((C29h) c4aq2).A07;
                C24750yX.A0G(c41681s6, 0);
                if (interfaceC82783sg != null) {
                    interfaceC82783sg.CeU();
                    return null;
                }
                return null;
            case -1351902487:
                C45J c45j = ((C29h) c89744Gn.A00.A01).A04;
                if (c45j != null) {
                    c45j.Buc();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                String str = ((C26741Cio) obj).A00;
                InterfaceC82763se interfaceC82763se = ((C29h) c4aq3).A05;
                C24750yX.A0G(str, 1);
                if (interfaceC82763se != null) {
                    interfaceC82763se.CZH(str);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        MigColorScheme migColorScheme;
        EnumC45451zD enumC45451zD;
        C1GB c2h1;
        C1GB c1gb;
        FbUserSession fbUserSession = this.A01;
        C479829g c479829g = this.A08;
        C1GB c1gb2 = this.A02;
        C1GB c1gb3 = this.A03;
        InterfaceC82763se interfaceC82763se = this.A05;
        String string = this.A0A;
        int i = this.A00;
        boolean z = this.A0C;
        boolean z2 = this.A0D;
        boolean z3 = this.A0B;
        Float f = this.A09;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c479829g, 2);
        C24750yX.A0G(c1gb3, 4);
        if (interfaceC82763se != null) {
            C38390IJn c38390IJnA05 = C38693IVi.A05(c41681s6);
            c38390IJnA05.A0T();
            String strBCG = interfaceC82763se.BCG();
            C38693IVi c38693IVi = c38390IJnA05.A01;
            c38693IVi.A0S = strBCG;
            c38693IVi.A0T = "";
            c38693IVi.A0G = 16;
            migColorScheme = c479829g.A00;
            c38390IJnA05.A01.A0F = migColorScheme.CsG(C29V.A0B);
            int iCsG = migColorScheme.CsG(C29V.A08);
            C38693IVi c38693IVi2 = c38390IJnA05.A01;
            c38693IVi2.A06 = iCsG;
            c38693IVi2.A0B = 1;
            c38693IVi2.A07 = i;
            c38390IJnA05.A27(ECE.A00(202));
            c38390IJnA05.A15(0);
            c38390IJnA05.A01.A0W = z;
            c38390IJnA05.A1b(c41681s6.A0A(C29h.class, "SearchBar"));
            c38390IJnA05.A01.A0K = ((C45801zo) C272118f.A01(67699)).A01(C01892.fb_ic_cross_circle_filled_20, migColorScheme.CsG(EnumC45781zm.A0K));
            C89744Gn c89744GnA07 = c41681s6.A07(C29h.class, "SearchBar");
            C38693IVi c38693IVi3 = c38390IJnA05.A01;
            c38693IVi3.A0P = c89744GnA07;
            if ("".length() == 0) {
                c38693IVi3.A0W = z;
            } else {
                c38693IVi3.A0V = z;
            }
            AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
            enumC45451zD = EnumC45451zD.A05;
            C18O.A13(c38390IJnA05, enumC45451zD, anonymousClass277);
            c38390IJnA05.A0Y(1.0f);
            C38390IJn.A06(c38390IJnA05);
            c38390IJnA05.A0D();
            c2h1 = c38390IJnA05.A01;
        } else {
            if (string == null || string.length() == 0) {
                string = c41681s6.A0C.getResources().getString(2132032706);
            }
            C29T c29t = C29T.A09;
            C29V c29v = C29V.A0B;
            migColorScheme = c479829g.A00;
            C29Y c29y = C29X.A02;
            enumC45451zD = EnumC45451zD.A05;
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, new C29X(new C29X(null, new C61682qx(C0RG.A1G, 0, Double.doubleToRawLongBits(enumC45451zD.A00()))), new C61672qw(C0RG.A01, 1.0f, 1)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
        }
        EnumC49622Gn enumC49622Gn = z2 ? EnumC49622Gn.FLEX_START : EnumC49622Gn.SPACE_BETWEEN;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1t(AnonymousClass277.HORIZONTAL, EnumC45451zD.A03.A00());
        c26uA01.A1t(AnonymousClass277.BOTTOM, f != null ? f.floatValue() : A0E);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1a(!z3 ? c41681s6.A06(C1GE.A03, C29h.class, "SearchBar", null, -1351902487) : null);
        anonymousClass273A01.A28("android.widget.Button");
        C24750yX.A0C(c41681s6.A0C);
        anonymousClass273A01.A1Q(AbstractC50172Iv.A03(C0CS.A00(r8, 20.0f), migColorScheme.CsG(EnumC41021qm.A0D), migColorScheme.CsG(EnumC50162Iu.A04)));
        anonymousClass273A01.A1t(AnonymousClass277.START, EnumC45451zD.A04.A00());
        anonymousClass273A01.A1t(AnonymousClass277.END, enumC45451zD.A00());
        anonymousClass273A01.A0a(40.0f);
        anonymousClass273A01.A1t(AnonymousClass277.VERTICAL, interfaceC82763se != null ? 0 : 8);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A2S(enumC49622Gn);
        if (z2) {
            c1gb = c1gb2;
        } else {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A1o(c28u);
            c2ggA05.A2S(((C45761zk) C272118f.A01(16710)).A05(EnumC34131dQ.A4s, EnumC45771zl.SIZE_32));
            c2ggA05.A2P(migColorScheme.CsG(EnumC45781zm.A0K));
            c2ggA05.A0a(24.0f);
            c2ggA05.A0p(24.0f);
            c2ggA05.A29("tooltip_anchor_key");
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c2ggA05.A0D();
            }
            c1gb = c2ggA05.A00;
        }
        anonymousClass273A01.A2P(c1gb);
        anonymousClass273A01.A2P(c2h1);
        if (!z2) {
            c1gb3 = c1gb2;
        }
        anonymousClass273A01.A2P(c1gb3);
        anonymousClass273A01.A29("row1_layout_key");
        c26uA01.A2P(anonymousClass273A01.A00);
        c26uA01.A1l(c41681s6.A06(C1GE.A03, C29h.class, "SearchBar", null, -1505368922));
        c26uA01.A29("column_layout_key");
        c26uA01.A0U(z3 ? 0.34f : 1.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A08, Boolean.valueOf(this.A0B), this.A05, this.A01, this.A06, this.A0A, Integer.valueOf(this.A00), Boolean.valueOf(this.A0C), this.A03, Boolean.valueOf(this.A0D), this.A09, this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C29h c29h = (C29h) super.makeShallowCopy();
        C1GB c1gb = c29h.A02;
        c29h.A02 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c29h.A03;
        c29h.A03 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c29h;
    }
}
