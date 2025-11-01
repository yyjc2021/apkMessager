package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxj */
/* loaded from: classes6.dex */
public final class C25507Bxj extends AbstractC63432tz {
    public static final Typeface A0D;
    public static final C37205HkN A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C124755u4 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C124755u4 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB9 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        C24750yX.A0C(typefaceCreate);
        A0D = typefaceCreate;
        A0E = new C37205HkN();
    }

    public C25507Bxj() {
        super("InstantGameArcadeNavBarComponent");
    }

    public static final C1H4 A05(FbUserSession fbUserSession, C29X c29x, boolean z) {
        if (!C18N.A1X(new C27190CqL(fbUserSession).A01, 72343166414038664L)) {
            return new C25152BrJ(fbUserSession, c29x, z);
        }
        C24899BnE c24899BnE = new C24899BnE();
        c24899BnE.A01 = c29x;
        c24899BnE.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24899BnE;
    }

    public static BYT A06(C41681s6 c41681s6) {
        C25507Bxj c25507Bxj = new C25507Bxj();
        BYT byt = new BYT(c25507Bxj, c41681s6, 0, 0);
        byt.A03 = new String[]{"callback", "fbUserSession", "isLandscape", "isLandscapeGame", "shouldSeeScreenshotIcon", "showGameIcon"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        byt.A02 = bitSetA1D;
        byt.A01 = c25507Bxj;
        byt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byt;
    }

    public static final void A07(C4KA c4ka, C41681s6 c41681s6, boolean z) {
        if (z) {
            return;
        }
        C272118f.A01(131140);
        Context context = c41681s6.A0C;
        int color = context.getColor(C01872._name_removed__res_0x7f180030);
        float fA00 = C0CS.A00(context, 2.1323448E9f);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2V();
        AbstractC22357AkI.A1F(anonymousClass273A01);
        anonymousClass273A01.A1Q(AbstractC26566Cfp.A00(fA00, color));
        anonymousClass273A01.A1z(AnonymousClass277.VERTICAL, 2132344837);
        anonymousClass273A01.A1L(2132344837);
        C89744Gn c89744GnA0E = c41681s6.A0E(C25507Bxj.class, "InstantGameArcadeNavBarComponent", -1982213279);
        C29Y c29y = C29X.A02;
        anonymousClass273A01.A2P(new C25029BpK(c89744GnA0E, AbstractC165637oT.A0U(null, c41681s6.A0P(2132031288), 0), C01892.fb_ic_navicon_outline_24, 0, 24, 0, 116));
        c4ka.A2O(anonymousClass273A01);
    }

    public static void A08(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        Object objA01 = C28231Dh.A01(context, 115097);
        Object objA012 = C272118f.A01(16424);
        if (objA01 == null || objA012 == null) {
            return;
        }
        new C9CK(objA01, 0).A01(new Object[0]);
    }

    public static final void A09(C41681s6 c41681s6, @Prop EB9 eb9) {
        C24750yX.A0G(c41681s6, 0);
        C41717JmN c41717JmN = (C41717JmN) AbstractC22356AkH.A0m(c41681s6, 115097);
        if (c41717JmN != null) {
            c41717JmN.A01("open_arcade", "nav_menu_controller_button");
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22359AkK.A0M(), "updateState:InstantGameArcadeNavBarComponent.onGameIconClicked");
        }
        if (eb9 != null) {
            eb9.BpP();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1982213279:
                EB9 eb9 = ((C25507Bxj) c89744Gn.A00.A01).A04;
                if (eb9 != null) {
                    eb9.BwL();
                    return null;
                }
                return null;
            case -1671581625:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c1gf.A00.A0I();
                EB9 eb92 = ((C25507Bxj) c4aq).A04;
                if (eb92 != null) {
                    eb92.Cal();
                    return null;
                }
                return null;
            case -1491953753:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c1gf2.A00.A0I();
                EB9 eb93 = ((C25507Bxj) c4aq2).A04;
                if (eb93 != null) {
                    eb93.CA6();
                    return null;
                }
                return null;
            case -1362504617:
                EB9 eb94 = ((C25507Bxj) c89744Gn.A00.A01).A04;
                if (eb94 != null) {
                    eb94.CV7();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -1047175806:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s6 = c1gf3.A00;
                EB9 eb95 = ((C25507Bxj) c4aq3).A04;
                C24750yX.A0G(c41681s6, 0);
                C41717JmN c41717JmN = (C41717JmN) AbstractC22356AkH.A0m(c41681s6, 115097);
                if (c41717JmN != null) {
                    c41717JmN.A01("resume_game", "top_bar");
                }
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(new Object[0], 2), "updateState:InstantGameArcadeNavBarComponent.onContinueClicked");
                }
                if (eb95 != null) {
                    eb95.ByL();
                    return null;
                }
                return null;
            case -1005641366:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s62 = c1gf4.A00;
                C25589Bz3 c25589Bz3 = (C25589Bz3) AbstractC165617oR.A0K(c41681s62);
                EB9 eb96 = ((C25507Bxj) c4aq4).A04;
                boolean z = c25589Bz3.A03;
                C27801Bb c27801Bb = new C27801Bb(C41681s6.A00(c41681s62), 115097);
                if (!z) {
                    C41717JmN c41717JmN2 = (C41717JmN) c27801Bb.get();
                    if (c41717JmN2 != null) {
                        c41717JmN2.A01("take_screenshot", "nav_menu_screenshot_button");
                    }
                    if (eb96 != null) {
                        Boolean boolA0K = AnonymousClass001.A0K();
                        if (c41681s62.A02 != null) {
                            c41681s62.A0S(AbstractC22360AkL.A0S(boolA0K), "updateState:InstantGameArcadeNavBarComponent.toggleIsScreenshotIconClicked");
                        }
                        eb96.CRm(new DUW(c41681s62));
                        return null;
                    }
                }
                return null;
            case -42760930:
                C1GF c1gf5 = c89744Gn.A00;
                A09(c1gf5.A00, ((C25507Bxj) c1gf5.A01).A04);
                return null;
            case 958633854:
                EB9 eb97 = ((C25507Bxj) c89744Gn.A00.A01).A04;
                if (eb97 != null) {
                    eb97.CFX();
                    return null;
                }
                return null;
            case 1278303427:
                C1GF c1gf6 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf6.A01;
                C41681s6 c41681s63 = c1gf6.A00;
                C25507Bxj c25507Bxj = (C25507Bxj) c4aq5;
                FbUserSession fbUserSession = c25507Bxj.A01;
                EB9 eb98 = c25507Bxj.A04;
                C24750yX.A0I(c41681s63, fbUserSession);
                A08(c41681s63);
                if (eb98 != null) {
                    eb98.CNm();
                    return null;
                }
                return null;
            case 1577686927:
                C1GF c1gf7 = c89744Gn.A00;
                C4AQ c4aq6 = c1gf7.A01;
                C41681s6 c41681s64 = c1gf7.A00;
                C25507Bxj c25507Bxj2 = (C25507Bxj) c4aq6;
                FbUserSession fbUserSession2 = c25507Bxj2.A01;
                EB9 eb99 = c25507Bxj2.A04;
                C24750yX.A0I(c41681s64, fbUserSession2);
                A08(c41681s64);
                if (eb99 != null) {
                    eb99.CNn();
                    return null;
                }
                return null;
            case 1941584776:
                C1GF c1gf8 = c89744Gn.A00;
                C4AQ c4aq7 = c1gf8.A01;
                C41681s6 c41681s65 = c1gf8.A00;
                C25507Bxj c25507Bxj3 = (C25507Bxj) c4aq7;
                FbUserSession fbUserSession3 = c25507Bxj3.A01;
                EB9 eb910 = c25507Bxj3.A04;
                C24750yX.A0I(c41681s65, fbUserSession3);
                A08(c41681s65);
                if (eb910 != null) {
                    eb910.CNl();
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04e1  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C4KA c4kaA01;
        C28u c28u;
        C4KA c4ka;
        EnumC49622Gn enumC49622Gn;
        C1GB c1gb;
        C4KA c4ka2;
        int i;
        int i2;
        Typeface typeface;
        C1GB c1gbA0X;
        C25589Bz3 c25589Bz3 = (C25589Bz3) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        EB9 eb9 = this.A04;
        boolean z = this.A09;
        boolean z2 = this.A0B;
        boolean z3 = this.A08;
        C124755u4 c124755u4 = this.A02;
        C124755u4 c124755u42 = this.A03;
        int i3 = this.A00;
        String str = this.A06;
        InterfaceC78183kB interfaceC78183kB = this.A05;
        boolean z4 = this.A07;
        boolean z5 = c25589Bz3.A02;
        boolean z6 = c25589Bz3.A03;
        boolean z7 = c25589Bz3.A01;
        int i4 = c25589Bz3.A00;
        C24750yX.A0G(fbUserSession, 1);
        C271918d c271918dA00 = C271918d.A00(98361);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67894);
        if (z5) {
            C272118f.A01(132785);
            K4Z k4z = (K4Z) C272118f.A01(115091);
            C272118f.A01(65727);
            C4KA c4kaA012 = z ? C26D.A01(c41681s6, null, 0) : AbstractC474926y.A01(c41681s6, null);
            Context contextA00 = C41681s6.A00(c41681s6);
            Drawable drawableA05 = k4z.A05(contextA00, SY2.A5N, EnumC40079Izt.SIZE_20, EnumC40081Izv.FILLED);
            C4KA c4kaA013 = z ? C26D.A01(c41681s6, null, 0) : AbstractC474926y.A01(c41681s6, null);
            c4kaA013.A28("android.widget.Button");
            c4kaA013.A2L(c41681s6.A0P(2132024237));
            AbstractC22354AkF.A1H(c4kaA013, c41681s6, C25507Bxj.class, "InstantGameArcadeNavBarComponent", -1047175806);
            int color = contextA00.getColor(C01872._name_removed__res_0x7f18002f);
            float fA00 = C0CS.A00(contextA00, 2.132345E9f);
            C28u c28u2 = C28u.CENTER;
            c4kaA013.A2R(c28u2);
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
            c4kaA013.A2S(enumC49622Gn2);
            c4kaA013.A1Q(AbstractC26566Cfp.A00(fA00, color));
            c4kaA013.A1L(2132344837);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
            c4kaA013.A1z(anonymousClass277, 2132344837);
            c4kaA013.A0S();
            c4kaA013.A2C("continue_transition_key");
            if (z) {
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A2R(c28u2);
                c26uA01.A2S(EnumC49622Gn.SPACE_BETWEEN);
                c26uA01.A1L(2132344837);
                c26uA01.A1z(anonymousClass277, 2132344837);
                c26uA01.A0g(120.0f);
                c26uA01.A0h(120.0f);
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A0K();
                c26uA012.A2R(c28u2);
                c26uA012.A2S(enumC49622Gn2);
                c26uA012.A0j(270.0f);
                C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A2r(2132024237);
                i = C01872._name_removed__res_0x7f180025;
                c2imA05.A2q(C01872._name_removed__res_0x7f180025);
                i2 = C01882._name_removed__res_0x7f19004d;
                c2imA05.A2t(C01882._name_removed__res_0x7f19004d);
                typeface = A0D;
                c2imA05.A2v(typeface);
                AbstractC22355AkG.A1C(c26uA012, c26uA01, c2imA05.A2N());
                c4kaA013.A2P(c26uA01.A00);
                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                c26uA013.A2R(c28u2);
                c26uA013.A2S(enumC49622Gn2);
                c26uA013.A1M(2132344837);
                c26uA013.A0j(270.0f);
                C2GG c2ggA05 = C2GF.A05(c41681s6);
                c2ggA05.A2T(drawableA05);
                c2ggA05.A2R(C01872._name_removed__res_0x7f18002e);
                c1gbA0X = AbstractC165607oQ.A0X(c26uA013, AbstractC22352AkD.A0E(c2ggA05));
            } else {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2R(c28u2);
                anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
                anonymousClass273A01.A1L(2132344837);
                anonymousClass273A01.A0h(120.0f);
                anonymousClass273A01.A0g(36.0f);
                C2GG c2ggA052 = C2GF.A05(c41681s6);
                c2ggA052.A2T(drawableA05);
                c2ggA052.A2R(C01872._name_removed__res_0x7f18002e);
                anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA052));
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0K();
                anonymousClass273A012.A2R(c28u2);
                anonymousClass273A012.A2S(enumC49622Gn2);
                C2IM c2imA052 = C2IK.A05(c41681s6, 0);
                c2imA052.A2l(1);
                c2imA052.A2r(2132024237);
                i = C01872._name_removed__res_0x7f180025;
                c2imA052.A2q(C01872._name_removed__res_0x7f180025);
                i2 = C01882._name_removed__res_0x7f19004d;
                c2imA052.A2t(C01882._name_removed__res_0x7f19004d);
                typeface = A0D;
                c2imA052.A2v(typeface);
                anonymousClass273A012.A2P(c2imA052.A2N());
                AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
                c1gbA0X = anonymousClass273A01.A00;
            }
            c4kaA013.A2P(c1gbA0X);
            c4kaA012.A2P(c4kaA013.A2N());
            c4kaA012.A2S(EnumC49622Gn.FLEX_END);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A0K();
            int color2 = contextA00.getColor(C01872._name_removed__res_0x7f180034);
            float fA002 = C0CS.A00(contextA00, 2.132345E9f);
            anonymousClass273A013.A2R(c28u2);
            AbstractC22354AkF.A1H(anonymousClass273A013, c41681s6, C25507Bxj.class, "InstantGameArcadeNavBarComponent", 1941584776);
            anonymousClass273A013.A2S(enumC49622Gn2);
            anonymousClass273A013.A0g(36.0f);
            anonymousClass273A013.A28("android.widget.Button");
            anonymousClass273A013.A2L(c41681s6.A0P(2132024238));
            anonymousClass273A013.A1Q(AbstractC26566Cfp.A00(fA002, color2));
            anonymousClass273A013.A1z(anonymousClass277, 2132344837);
            anonymousClass273A013.A1L(2132344837);
            anonymousClass273A013.A0S();
            anonymousClass273A013.A2C("quit_transition_key");
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A014.A2R(c28u2);
            anonymousClass273A014.A2S(enumC49622Gn2);
            anonymousClass273A014.A0j(z ? 270 : 0);
            anonymousClass273A014.A0h(145.0f);
            C2IM c2imA053 = C2IK.A05(c41681s6, 0);
            c2imA053.A2r(2132024238);
            c2imA053.A2q(i);
            c2imA053.A2t(i2);
            c2imA053.A2v(typeface);
            anonymousClass273A013.A2P(AbstractC22352AkD.A0S(c2imA053.A2N(), anonymousClass273A014));
            c4kaA012.A2P(anonymousClass273A013.A2N());
            c4ka2 = c4kaA012;
        } else {
            C4KA c4kaA0Q = z ? AbstractC22353AkE.A0Q(c41681s6, 0) : AbstractC474926y.A01(c41681s6, null);
            K4Z k4z2 = (K4Z) C272118f.A01(115091);
            C272118f.A01(132785);
            C45611zV c45611zV = (C45611zV) c271918dA00.get();
            C8IE c8ie = (C8IE) c29931LmA0L.get();
            Object objA01 = C272118f.A01(131141);
            C1BN.A09();
            boolean zA1X = C18N.A1X(C1CO.A08(), 36320429595967842L);
            c4kaA0Q.A2S(EnumC49622Gn.SPACE_BETWEEN);
            if (z) {
                c4kaA01 = C26D.A01(c41681s6, null, 0);
                c28u = C28u.CENTER;
                c4kaA01.A2R(c28u);
                C4KA c4kaA014 = C26D.A01(c41681s6, null, 0);
                c4kaA014.A2R(c28u);
                c4ka = c4kaA014;
            } else {
                c4kaA01 = AbstractC474926y.A01(c41681s6, null);
                c4kaA01.A0Y(1.0f);
                C4KA c4kaA015 = AbstractC474926y.A01(c41681s6, null);
                c28u = C28u.CENTER;
                c4kaA015.A2R(c28u);
                c4ka = c4kaA015;
            }
            if (zA1X) {
                c4kaA01.A1s(z ? AnonymousClass277.VERTICAL : AnonymousClass277.HORIZONTAL, 4.0f);
                c4ka.A1s(z ? AnonymousClass277.VERTICAL : AnonymousClass277.HORIZONTAL, 4.0f);
            }
            if (z3 && objA01 == C02P.A0Q && c45611zV.A0I() && c8ie.A0H) {
                InterfaceC89594Fw interfaceC89594Fw = C38512IOf.A02;
                Handler handlerA09 = AnonymousClass001.A09();
                C38512IOf c38512IOf = new C38512IOf();
                c38512IOf.A01 = fbUserSession;
                c38512IOf.A00 = handlerA09;
                c1gb = c38512IOf;
            } else if (zA1X) {
                C22688Apo c22688Apo = new C22688Apo(18, c41681s6, eb9);
                C24154BbD c24154BbD = new C24154BbD();
                c24154BbD.A00 = fbUserSession;
                c24154BbD.A01 = c22688Apo;
                c1gb = c24154BbD;
            } else {
                C29Y c29y = C29X.A02;
                c4ka.A2P(A05(fbUserSession, C61682qx.A00(null, z ? C0RG.A0H : C0RG.A0G, 0, AbstractC165627oS.A0B()), false));
                if (z) {
                    if (!zA1X) {
                        A07(c4kaA01, c41681s6, z4);
                    }
                    enumC49622Gn = EnumC49622Gn.FLEX_END;
                } else {
                    enumC49622Gn = EnumC49622Gn.FLEX_START;
                }
                c4kaA01.A2S(enumC49622Gn);
                if (z && !zA1X) {
                    BYV byvA05 = C25446Bwk.A05(c41681s6);
                    byvA05.A01.A00 = fbUserSession;
                    byvA05.A02.set(1);
                    AbstractC22354AkF.A1H(byvA05, c41681s6, C25507Bxj.class, "InstantGameArcadeNavBarComponent", -42760930);
                    C25446Bwk c25446Bwk = byvA05.A01;
                    c25446Bwk.A01 = k4z2;
                    BitSet bitSet = byvA05.A02;
                    bitSet.set(0);
                    c25446Bwk.A02 = z;
                    bitSet.set(2);
                    byvA05.A0S();
                    byvA05.A2C("game_icon_transition_key");
                    AbstractC88894Cm.A03(bitSet, byvA05.A03);
                    byvA05.A0D();
                    c4kaA01.A2P(byvA05.A01);
                }
                C25317Buf c25317Buf = new C25317Buf();
                BYU byu = new BYU(c25317Buf, c41681s6, 0, 0);
                String[] strArr = {"fbUserSession"};
                byu.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                byu.A02 = bitSetA1D;
                byu.A01 = c25317Buf;
                byu.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25317Buf.A00 = fbUserSession;
                bitSetA1D.set(0);
                c25317Buf.A01 = c124755u4;
                c25317Buf.A03 = str;
                c25317Buf.A02 = interfaceC78183kB;
                AbstractC88894Cm.A05(bitSetA1D, strArr, 1);
                byu.A0D();
                c4kaA01.A2P(byu.A01);
                if (c124755u4 != null) {
                    int i5 = i4 + i3;
                    if (c41681s6.A02 != null) {
                        AbstractC165617oR.A1M(c41681s6, AnonymousClass001.A1Z(i5), Process.WAIT_RESULT_STOPPED);
                    }
                    if (c41681s6.A02 != null) {
                        AbstractC22364AkP.A10(c41681s6, false);
                    }
                }
                if (c124755u42 != null) {
                    C29Y c29y2 = C29X.A02;
                    C29X c29xA0P = AbstractC22361AkM.A0P(null, new C55045RYi(1, AbstractC165617oR.A0K(c41681s6), c41681s6, c41681s6.A02));
                    C24302Bdb c24302Bdb = new C24302Bdb();
                    c24302Bdb.A00 = fbUserSession;
                    c24302Bdb.A01 = c124755u42;
                    c24302Bdb.A02 = c29xA0P;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4kaA01.A2P(c24302Bdb);
                }
                if (z2 && z3) {
                    AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                    C89744Gn c89744GnA0E = c41681s6.A0E(C25507Bxj.class, "InstantGameArcadeNavBarComponent", -1005641366);
                    C24301Bda c24301Bda = new C24301Bda();
                    c24301Bda.A00 = c89744GnA0E;
                    c24301Bda.A01 = z;
                    c24301Bda.A02 = z6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass273A015.A2P(c24301Bda);
                    anonymousClass273A015.A0S();
                    anonymousClass273A015.A2C("screenshot_icon_transition_key");
                    anonymousClass273A015.A1S(A0E);
                    anonymousClass273A015.A2A("GS_SHARE_TAKE_SCREENSHOT_ICON_ARCADE");
                    c4kaA01.A2P(anonymousClass273A015.A00);
                }
                if (!z && !zA1X) {
                    BYV byvA052 = C25446Bwk.A05(c41681s6);
                    byvA052.A01.A00 = fbUserSession;
                    byvA052.A02.set(1);
                    AbstractC22354AkF.A1H(byvA052, c41681s6, C25507Bxj.class, "InstantGameArcadeNavBarComponent", -42760930);
                    C25446Bwk c25446Bwk2 = byvA052.A01;
                    c25446Bwk2.A01 = k4z2;
                    BitSet bitSet2 = byvA052.A02;
                    bitSet2.set(0);
                    c25446Bwk2.A02 = false;
                    bitSet2.set(2);
                    byvA052.A0S();
                    byvA052.A2C("game_icon_transition_key");
                    AbstractC88894Cm.A03(bitSet2, byvA052.A03);
                    byvA052.A0D();
                    c4kaA01.A2P(byvA052.A01);
                }
                if (!z7 && i4 > 0) {
                    C78993ln c78993lnA05 = C78983lm.A05(c41681s6);
                    c78993lnA05.A2Q(8.0f);
                    c78993lnA05.A2S(C01872._name_removed__res_0x7f180031);
                    c78993lnA05.A00.A00 = ((AbstractC88894Cm) c78993lnA05).A02.A03(C01872._name_removed__res_0x7f18002d);
                    c78993lnA05.A2P(1.0f);
                    c78993lnA05.A0R();
                    c78993lnA05.A1v(AnonymousClass277.RIGHT, 10.0f);
                    c78993lnA05.A13(10.0f);
                    c4kaA01.A2P(c78993lnA05.A2O());
                }
                if (z) {
                    if (!zA1X) {
                        c4kaA0Q.A2O(c4ka);
                        if (zA1X) {
                            c4kaA01.A0Y(0.0f);
                            c4kaA01.A0q(45.0f);
                            c4ka.A0q(45.0f);
                            AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                            anonymousClass273A016.A2R(c28u);
                            anonymousClass273A016.A2V();
                            anonymousClass273A016.A0q(10.0f);
                            c4kaA0Q.A2P(AbstractC22352AkD.A0S(A05(fbUserSession, null, true), anonymousClass273A016));
                        }
                        c4kaA0Q.A2O(c4kaA01);
                        c4ka2 = c4kaA0Q;
                        c4ka2 = c4kaA0Q;
                        if (z && !zA1X) {
                            c4kaA0Q.A2O(c4ka);
                            c4ka2 = c4kaA0Q;
                        }
                    }
                }
                if (zA1X) {
                    c4ka.A0b(40.0f);
                    c4kaA01.A0b(40.0f);
                    c4kaA01.A2S(EnumC49622Gn.FLEX_END);
                    c4kaA0Q.A2O(c4ka);
                    C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                    c26uA014.A2Q(c28u);
                    c26uA014.A2V();
                    c26uA014.A0b(20.0f);
                    c4kaA0Q.A2P(AbstractC165607oQ.A0X(c26uA014, A05(fbUserSession, null, true)));
                }
                A07(c4kaA01, c41681s6, z4);
                if (!z) {
                }
                c4kaA0Q.A2O(c4kaA01);
                c4ka2 = c4kaA0Q;
                c4ka2 = c4kaA0Q;
                if (z) {
                    c4kaA0Q.A2O(c4ka);
                    c4ka2 = c4kaA0Q;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4ka.A2P(c1gb);
            if (z) {
            }
            c4kaA01.A2S(enumC49622Gn);
            if (z) {
                BYV byvA053 = C25446Bwk.A05(c41681s6);
                byvA053.A01.A00 = fbUserSession;
                byvA053.A02.set(1);
                AbstractC22354AkF.A1H(byvA053, c41681s6, C25507Bxj.class, "InstantGameArcadeNavBarComponent", -42760930);
                C25446Bwk c25446Bwk3 = byvA053.A01;
                c25446Bwk3.A01 = k4z2;
                BitSet bitSet3 = byvA053.A02;
                bitSet3.set(0);
                c25446Bwk3.A02 = z;
                bitSet3.set(2);
                byvA053.A0S();
                byvA053.A2C("game_icon_transition_key");
                AbstractC88894Cm.A03(bitSet3, byvA053.A03);
                byvA053.A0D();
                c4kaA01.A2P(byvA053.A01);
            }
            C25317Buf c25317Buf2 = new C25317Buf();
            BYU byu2 = new BYU(c25317Buf2, c41681s6, 0, 0);
            String[] strArr2 = {"fbUserSession"};
            byu2.A03 = strArr2;
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
            byu2.A02 = bitSetA1D2;
            byu2.A01 = c25317Buf2;
            byu2.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25317Buf2.A00 = fbUserSession;
            bitSetA1D2.set(0);
            c25317Buf2.A01 = c124755u4;
            c25317Buf2.A03 = str;
            c25317Buf2.A02 = interfaceC78183kB;
            AbstractC88894Cm.A05(bitSetA1D2, strArr2, 1);
            byu2.A0D();
            c4kaA01.A2P(byu2.A01);
            if (c124755u4 != null) {
            }
            if (c124755u42 != null) {
            }
            if (z2) {
                AnonymousClass273 anonymousClass273A0152 = AbstractC474926y.A01(c41681s6, null);
                C89744Gn c89744GnA0E2 = c41681s6.A0E(C25507Bxj.class, "InstantGameArcadeNavBarComponent", -1005641366);
                C24301Bda c24301Bda2 = new C24301Bda();
                c24301Bda2.A00 = c89744GnA0E2;
                c24301Bda2.A01 = z;
                c24301Bda2.A02 = z6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A0152.A2P(c24301Bda2);
                anonymousClass273A0152.A0S();
                anonymousClass273A0152.A2C("screenshot_icon_transition_key");
                anonymousClass273A0152.A1S(A0E);
                anonymousClass273A0152.A2A("GS_SHARE_TAKE_SCREENSHOT_ICON_ARCADE");
                c4kaA01.A2P(anonymousClass273A0152.A00);
            }
            if (!z) {
                BYV byvA0522 = C25446Bwk.A05(c41681s6);
                byvA0522.A01.A00 = fbUserSession;
                byvA0522.A02.set(1);
                AbstractC22354AkF.A1H(byvA0522, c41681s6, C25507Bxj.class, "InstantGameArcadeNavBarComponent", -42760930);
                C25446Bwk c25446Bwk22 = byvA0522.A01;
                c25446Bwk22.A01 = k4z2;
                BitSet bitSet22 = byvA0522.A02;
                bitSet22.set(0);
                c25446Bwk22.A02 = false;
                bitSet22.set(2);
                byvA0522.A0S();
                byvA0522.A2C("game_icon_transition_key");
                AbstractC88894Cm.A03(bitSet22, byvA0522.A03);
                byvA0522.A0D();
                c4kaA01.A2P(byvA0522.A01);
            }
            if (!z7) {
                C78993ln c78993lnA052 = C78983lm.A05(c41681s6);
                c78993lnA052.A2Q(8.0f);
                c78993lnA052.A2S(C01872._name_removed__res_0x7f180031);
                c78993lnA052.A00.A00 = ((AbstractC88894Cm) c78993lnA052).A02.A03(C01872._name_removed__res_0x7f18002d);
                c78993lnA052.A2P(1.0f);
                c78993lnA052.A0R();
                c78993lnA052.A1v(AnonymousClass277.RIGHT, 10.0f);
                c78993lnA052.A13(10.0f);
                c4kaA01.A2P(c78993lnA052.A2O());
            }
            if (z) {
            }
            A07(c4kaA01, c41681s6, z4);
            if (!z) {
            }
            c4kaA0Q.A2O(c4kaA01);
            c4ka2 = c4kaA0Q;
            c4ka2 = c4kaA0Q;
            if (z) {
            }
        }
        C1GB c1gbA2N = c4ka2.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25589Bz3();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25589Bz3 c25589Bz3 = (C25589Bz3) abstractC64162vT;
        boolean z = !this.A0C;
        if (Boolean.valueOf(z) != null) {
            c25589Bz3.A02 = z;
        }
        c25589Bz3.A01 = false;
        c25589Bz3.A03 = false;
        c25589Bz3.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Integer numValueOf = Integer.valueOf(this.A00);
        EB9 eb9 = this.A04;
        FbUserSession fbUserSession = this.A01;
        Boolean boolValueOf = Boolean.valueOf(this.A07);
        Boolean boolValueOf2 = Boolean.valueOf(this.A08);
        Boolean boolValueOf3 = Boolean.valueOf(this.A09);
        Boolean boolValueOf4 = Boolean.valueOf(this.A0A);
        String str = this.A06;
        Boolean boolA0g = C18N.A0g();
        return new Object[]{numValueOf, eb9, fbUserSession, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, str, boolA0g, Boolean.valueOf(this.A0B), boolA0g, Boolean.valueOf(this.A0C), this.A05, this.A02, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
