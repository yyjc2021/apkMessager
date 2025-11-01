package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Bxh */
/* loaded from: classes6.dex */
public final class C25505Bxh extends AbstractC63432tz {
    public static final CallerContext A0A = CallerContext.A0B("QuicksilverSeparateProcessNavBarSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB9 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25505Bxh() {
        super("QuicksilverSeparateProcessNavBar");
        this.A09 = false;
    }

    public static final void A05(C4KA c4ka, C41681s6 c41681s6) {
        c4ka.A2P(new C25029BpK(c41681s6.A0E(C25505Bxh.class, "QuicksilverSeparateProcessNavBar", 980189452), null, C01892.fb_ic_camera_filled_24, 0, 0, 0, 252));
    }

    public static final void A06(C4KA c4ka, C41681s6 c41681s6) {
        c4ka.A2P(new C25029BpK(c41681s6.A0E(C25505Bxh.class, "QuicksilverSeparateProcessNavBar", -72169690), null, C01892.fb_ic_trophy_filled_24, 0, 0, 0, 252));
    }

    public static final void A07(C4KA c4ka, C41681s6 c41681s6, String str) {
        C89744Gn c89744GnA0E = c41681s6.A0E(C25505Bxh.class, "QuicksilverSeparateProcessNavBar", -1613216430);
        C29Y c29y = C29X.A02;
        c4ka.A2P(new C25029BpK(c89744GnA0E, C61692qy.A01(null, C0RG.A0N, str, 0), C01892.ic_share_button, 0, 0, 0, 124));
    }

    public static final void A08(C4KA c4ka, C41681s6 c41681s6, boolean z) {
        C4KA c4kaA00 = z ? AbstractC474926y.A00(c41681s6) : C26D.A00(c41681s6);
        c4kaA00.A2Q(C28u.CENTER);
        c4kaA00.A2S(EnumC49622Gn.CENTER);
        AbstractC22354AkF.A1H(c4kaA00, c41681s6, C25505Bxh.class, "QuicksilverSeparateProcessNavBar", -1982213279);
        I1P i1pA00 = AbstractC40394JCl.A00(AbstractC22352AkD.A0L(AbstractC41929Jru.A01(C41681s6.A00(c41681s6))));
        i1pA00.A0q(SY2.ADI);
        i1pA00.A0r(EnumC40081Izv.OUTLINE);
        ((AbstractC37923I0t) i1pA00).A02 = EnumC40079Izt.SIZE_24;
        ((AbstractC37923I0t) i1pA00).A00 = 36;
        ((AbstractC37923I0t) i1pA00).A04 = new C41673JlX(EnumC41571rt.A07);
        ((AbstractC37923I0t) i1pA00).A03 = new C41673JlX(EnumC41571rt.A1m);
        c4kaA00.A2P(i1pA00.A0T(A0A));
        c4ka.A2O(c4kaA00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1982213279:
                EB9 eb9 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb9 != null) {
                    eb9.BwL();
                    return null;
                }
                return null;
            case -1613216430:
                EB9 eb92 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb92 != null) {
                    eb92.CUC();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -744544163:
                EB9 eb93 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb93 != null) {
                    eb93.BpP();
                    return null;
                }
                return null;
            case -513663253:
                EB9 eb94 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb94 != null) {
                    eb94.Bvx();
                    return null;
                }
                return null;
            case -72169690:
                EB9 eb95 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb95 != null) {
                    eb95.Cal();
                    return null;
                }
                return null;
            case 980189452:
                EB9 eb96 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb96 != null) {
                    eb96.CZB();
                    return null;
                }
                return null;
            case 1577686927:
                EB9 eb97 = ((C25505Bxh) c89744Gn.A00.A01).A01;
                if (eb97 != null) {
                    eb97.CNn();
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        Context context;
        C1GB c1gb;
        FbUserSession fbUserSession = this.A00;
        boolean z2 = this.A06;
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A02;
        boolean z3 = this.A05;
        boolean z4 = this.A08;
        boolean z5 = this.A09;
        boolean z6 = this.A07;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, fbUserSession, str, str2);
        C24750yX.A0G(str3, 5);
        if (z2) {
            C26u c26uA00 = C26D.A00(c41681s6);
            c26uA00.A0K();
            C4A5 c4a5A03 = C1CO.A03();
            z = true;
            if (z6) {
                A08(c26uA00, c41681s6, true);
            }
            if (z3 && !C18N.A1X(c4a5A03, 72343166414300811L)) {
                A07(c26uA00, c41681s6, str2);
            }
            if (z5 && !C18N.A1X(c4a5A03, 72343166413973127L)) {
                A06(c26uA00, c41681s6);
            }
            if (z4) {
                A05(c26uA00, c41681s6);
            }
            C26u c26uA002 = C26D.A00(c41681s6);
            c26uA002.A2S(EnumC49622Gn.FLEX_START);
            c26uA002.A2U();
            context = c41681s6.A0C;
            c26uA002.A15(context.getColor(C01872._name_removed__res_0x7f180369));
            c26uA002.A0N();
            c26uA002.A2O(c26uA00);
            c1gb = c26uA002.A00;
        } else {
            z = false;
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A1L(2132344832);
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A002.A1L(2132344832);
            C4A5 c4a5A032 = C1CO.A03();
            if (z5 && !C18N.A1X(c4a5A032, 72343166413973127L)) {
                A06(anonymousClass273A00, c41681s6);
            }
            if (z4) {
                A05(anonymousClass273A00, c41681s6);
            }
            if (z3 && !C18N.A1X(c4a5A032, 72343166414300811L)) {
                A07(anonymousClass273A00, c41681s6, str2);
            }
            if (z6) {
                A08(anonymousClass273A00, c41681s6, false);
            }
            AnonymousClass273 anonymousClass273A003 = AbstractC474926y.A00(c41681s6);
            AnonymousClass273 anonymousClass273A004 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A004.A0K();
            anonymousClass273A004.A2O(anonymousClass273A002);
            anonymousClass273A003.A2O(anonymousClass273A004);
            AnonymousClass273 anonymousClass273A005 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A005.A0K();
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
            anonymousClass273A005.A2S(enumC49622Gn);
            anonymousClass273A005.A2O(anonymousClass273A00);
            anonymousClass273A003.A2O(anonymousClass273A005);
            anonymousClass273A003.A0p(0.0f);
            anonymousClass273A003.A0K();
            AnonymousClass273 anonymousClass273A006 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A006.A2S(enumC49622Gn);
            anonymousClass273A006.A2U();
            anonymousClass273A006.A0K();
            context = c41681s6.A0C;
            anonymousClass273A006.A15(context.getColor(C01872._name_removed__res_0x7f180369));
            anonymousClass273A006.A2O(anonymousClass273A003);
            c1gb = anonymousClass273A006.A00;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA01.A2Q(c28u);
        c26uA01.A2V();
        C89744Gn c89744GnA0E = c41681s6.A0E(C25505Bxh.class, "QuicksilverSeparateProcessNavBar", -513663253);
        C29Y c29y = C29X.A02;
        C25029BpK c25029BpK = new C25029BpK(c89744GnA0E, AbstractC165637oT.A0U(AbstractC165637oT.A0T(null, C0RG.A08, "quicksilver_close_button"), str, 0), C01892.ic_close_button, 0, 0, 0, 124);
        int color = context.getColor(C01872._name_removed__res_0x7f18002f);
        float fA00 = C0CS.A00(context, 2.132345E9f);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2R(c28u);
        c26uA012.A2V();
        AbstractC22357AkI.A1F(c26uA012);
        c26uA012.A0L();
        c26uA012.A1Q(AbstractC26566Cfp.A00(fA00, color));
        AbstractC22355AkG.A1C(c26uA012, c26uA01, c25029BpK);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A10(8.0f);
        anonymousClass273A01.A0y(z ? 8.0f : 0.0f);
        anonymousClass273A01.A0x(z ? 8.0f : 0.0f);
        AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(new C25152BrJ(fbUserSession, null, false), anonymousClass273A01);
        if (!z) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0J();
            anonymousClass273A012.A10(12.0f);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A0J();
            anonymousClass273A013.A2R(c28u);
            anonymousClass273A013.A2O(c26uA01);
            anonymousClass273A013.A2P(anonymousClass271A0S);
            anonymousClass273A012.A2O(anonymousClass273A013);
            return AbstractC22352AkD.A0S(c1gb, anonymousClass273A012);
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0J();
        c26uA013.A11(16.0f);
        c26uA013.A2P(c1gb);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A0J();
        c26uA014.A0L();
        c26uA014.A2R(c28u);
        c26uA014.A2P(anonymousClass271A0S);
        c26uA014.A2O(c26uA01);
        c26uA013.A2O(c26uA014);
        return c26uA013.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Boolean.valueOf(this.A05), this.A02, this.A00, this.A03, this.A04, Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), Boolean.valueOf(this.A09)};
    }
}
