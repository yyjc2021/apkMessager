package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.AsF */
/* loaded from: classes6.dex */
public final class C22821AsF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass984 A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C22821AsF() {
        super("ScreenSharingDrawer");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Context context;
        switch (c89744Gn.A01) {
            case -1215502869:
                AnonymousClass984 anonymousClass984 = ((C22821AsF) c89744Gn.A00.A01).A01;
                C24750yX.A0G(anonymousClass984, 1);
                if (anonymousClass984.A0V().isPresent() && (context = ((EC1) anonymousClass984.A0V().get()).getContext()) != null) {
                    C09a.A00().A09().A0B(context, AnonymousClass001.A08(AnonymousClass000.A00(12)).addCategory(AbstractC93724aA.A00(11)));
                }
                ((InterfaceC22289Aj9) C273418w.A0D(anonymousClass984.A02)).Crs("none");
                C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(anonymousClass984.A05));
                C8Pz.A00(c8Pz).A04(c8Pz.A04, "tap_minimize_call", "SCREEN_SHARING");
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1354657647:
                AnonymousClass984 anonymousClass9842 = ((C22821AsF) c89744Gn.A00.A01).A01;
                C24750yX.A0G(anonymousClass9842, 1);
                Context context2 = ((EC1) anonymousClass9842.A0V().get()).getContext();
                if (context2 != null) {
                    ((C8GT) C273418w.A0D(anonymousClass9842.A07)).A02(context2, (C8QY) C273418w.A0D(anonymousClass9842.A03), ((AbstractC191338zW) anonymousClass9842).A01);
                    return null;
                }
                return null;
            case 1573239687:
                AnonymousClass984 anonymousClass9843 = ((C22821AsF) c89744Gn.A00.A01).A01;
                C24750yX.A0G(anonymousClass9843, 1);
                ((C8GT) C273418w.A0D(anonymousClass9843.A07)).A04(((AbstractC191338zW) anonymousClass9843).A01, C0RG.A00);
                C0M4 c0m4 = anonymousClass9843.A02.A00;
                if (!((InterfaceC22289Aj9) c0m4.get()).Ba7(5)) {
                    ((InterfaceC22289Aj9) c0m4.get()).Crs("none");
                }
                ((InterfaceC22282Aj2) C273418w.A0D(anonymousClass9843.A05)).BhC("drawer_sheet");
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.26u, X.4Cm] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        int i;
        C22824AsI c22824AsIA06;
        int i2;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A05;
        boolean z2 = this.A07;
        boolean z3 = this.A03;
        boolean z4 = this.A04;
        boolean z5 = this.A06;
        boolean z6 = this.A02;
        boolean z7 = this.A08;
        boolean z8 = this.A09;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C2HE c2heA05 = null;
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        c26uA0X.A2U();
        c26uA0X.A2V();
        c26uA0X.A0Y(z4 ? 0.0f : 1.0f);
        if (z6) {
            c1gbA2N = null;
        } else if (z7) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A6c, c45761zkA0O);
            c2ggA05.A2P(-1);
            AbstractC22357AkI.A1E(c2ggA05);
            C18Q.A0O(c2ggA05);
            c1gbA2N = c2ggA05.A00;
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2R(C01892.screen_sharing_illustration_dark);
            if (!z) {
                c49312FhA05.A0a(98.0f);
            }
            c1gbA2N = c49312FhA05.A2N();
        }
        c26uA0X.A2P(c1gbA2N);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2p(migColorSchemeA0d);
        if (z2) {
            i = 2132032098;
        } else {
            i = 2132032356;
            if (z8) {
                i = 2132032376;
            }
        }
        c2heA0o.A2h(i);
        c2heA0o.A2o(z8 ? C29T.A03 : C29T.A0C);
        c2heA0o.A2U();
        c2heA0o.A2Q();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1J(c2heA0o, enumC45451zD, anonymousClass277);
        c2heA0o.A2D(zA0Q);
        c26uA0X.A2O(c2heA0o);
        C22824AsI c22824AsI = null;
        c26uA0X.A1a(z5 ? c41681s6.A0E(C22821AsF.class, "ScreenSharingDrawer", 1354657647) : null);
        if (!z5) {
            c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A0Z(0.0f);
            c2heA05.A2v(false);
            c2heA05.A2p(migColorSchemeA0d);
            if (z2) {
                i2 = 2132032094;
            } else {
                i2 = 2132032355;
                if (z3) {
                    i2 = 2132032380;
                }
            }
            c2heA05.A2h(i2);
            c2heA05.A2o(z8 ? C29T.A04 : C29T.A02);
            c2heA05.A2V();
            c2heA05.A2Q();
            c2heA05.A0u(z ? 32.0f : 0.0f);
            if (z) {
                enumC45451zD = EnumC45451zD.A06;
            }
            AbstractC165617oR.A1G(c2heA05, enumC45451zD);
        }
        c26uA0X.A2O(c2heA05);
        C26T c26t = c26uA0X.A00;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2R(c26t);
        c22826AsKA05.A01.A09 = zA0Q;
        c22826AsKA05.A1B(2);
        c22826AsKA05.A2H(false);
        c22826AsKA05.A2S(!z4);
        C22827AsL c22827AsLA2N = c22826AsKA05.A2N();
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A2S(z4 ? EnumC49622Gn.FLEX_START : EnumC49622Gn.FLEX_END);
        c26uA0Q.A2P(c22827AsLA2N);
        if (z2) {
            ?? A0X = AbstractC22354AkF.A0X(c41681s6);
            A0X.A1L(EnumC45451zD.A03.sizeRes);
            A0X.A1M(enumC45451zD.sizeRes);
            if (z8) {
                C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
                c24068BZpA06.A2R(migColorSchemeA0d);
                c24068BZpA06.A2P(2132032095);
                c24068BZpA06.A17(2132032095);
                AbstractC22354AkF.A1H(c24068BZpA06, c41681s6, C22821AsF.class, "ScreenSharingDrawer", -1215502869);
                c24068BZpA06.A0Y(1.0f);
                c24068BZpA06.A0Z(1.0f);
                c24068BZpA06.A1M(enumC45451zD.sizeRes);
                A0X.A2O(c24068BZpA06);
                c22824AsIA06 = C22824AsI.A06(c41681s6, migColorSchemeA0d);
                c22824AsIA06.A01.A04 = EnumC112645Ps.A02;
                c22824AsIA06.A2Q(2132032097);
                c22824AsIA06.A17(2132032097);
                AbstractC22354AkF.A1H(c22824AsIA06, c41681s6, C22821AsF.class, "ScreenSharingDrawer", 1573239687);
            } else {
                C24068BZp c24068BZpA062 = C24068BZp.A06(fbUserSession, c41681s6);
                c24068BZpA062.A2R(migColorSchemeA0d);
                c24068BZpA062.A2P(2132032097);
                c24068BZpA062.A17(2132032097);
                AbstractC22354AkF.A1H(c24068BZpA062, c41681s6, C22821AsF.class, "ScreenSharingDrawer", 1573239687);
                c24068BZpA062.A0Y(1.0f);
                c24068BZpA062.A0Z(1.0f);
                c24068BZpA062.A1M(EnumC45451zD.A04.sizeRes);
                A0X.A2O(c24068BZpA062);
                c22824AsIA06 = C22824AsI.A06(c41681s6, migColorSchemeA0d);
                c22824AsIA06.A2Q(2132032095);
                c22824AsIA06.A17(2132032095);
                AbstractC22354AkF.A1H(c22824AsIA06, c41681s6, C22821AsF.class, "ScreenSharingDrawer", -1215502869);
            }
            c22824AsIA06.A0Y(1.0f);
            c22824AsIA06.A0Z(1.0f);
            A0X.A2O(c22824AsIA06);
            c22824AsI = A0X;
        } else if (!z5) {
            C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
            c22824AsIA05.A2Q(2132032354);
            c22824AsIA05.A2R(migColorSchemeA0d);
            AbstractC22354AkF.A1H(c22824AsIA05, c41681s6, C22821AsF.class, "ScreenSharingDrawer", 1354657647);
            c22824AsIA05.A17(2132032354);
            c22824AsIA05.A0T();
            c22824AsI = c22824AsIA05;
        }
        c26uA0Q.A2O(c22824AsI);
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A01, C18N.A0g(), Boolean.valueOf(this.A08), Boolean.valueOf(this.A09)};
    }
}
