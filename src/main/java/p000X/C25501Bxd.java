package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.StickerPack;
import com.facebook.xapp.messaging.composer.sticker.event.StickerStoreClickEvent;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25501Bxd extends AbstractC63432tz {
    public static final CallerContext A0F = CallerContext.A0B("StickerTabBarComponent");

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;
    public C89744Gn A08;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A09;
    public C52052Sj A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22548AnS A0B;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    public C25501Bxd() {
        super("StickersTabBarComponent");
    }

    private Drawable A05(C41681s6 c41681s6) throws Resources.NotFoundException {
        String strA0O = c41681s6.A0O();
        FbUserSession fbUserSession = this.A07;
        int i = this.A05;
        CYP cyp = new CYP();
        cyp.A02 = strA0O;
        cyp.A01 = fbUserSession;
        cyp.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable = (Drawable) c41681s6.A0N(cyp, strA0O, 2);
        if (drawable != null) {
            return drawable;
        }
        int i2 = this.A05;
        C45811zp c45811zp = C45801zo.A03;
        Context context = c41681s6.A0C;
        Drawable drawableA02 = c45811zp.A02(C18N.A0F(context), i2, AbstractC41929Jru.A00(context, EnumC41571rt.A2G));
        c41681s6.A0U(cyp, drawableA02, strA0O, 2);
        return drawableA02;
    }

    public static C52082Sn A06(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        CY1 cy1 = new CY1();
        cy1.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52082Sn c52082Sn = (C52082Sn) c41681s6.A0N(cy1, strA0O, 1);
        if (c52082Sn != null) {
            return c52082Sn;
        }
        C52082Sn c52082Sn2 = new C52082Sn();
        c41681s6.A0U(cy1, c52082Sn2, strA0O, 1);
        return c52082Sn2;
    }

    public static void A07(C41681s6 c41681s6, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(", ");
            sb.append(c41681s6.A0P(2132033506));
        }
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        boolean z;
        Context contextA00;
        C1GB c1gbA0E;
        int iCsH;
        Context contextA002;
        C1GB c1gbA0E2;
        ShapeDrawable shapeDrawableA08;
        C89744Gn c89744Gn2;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -89811510:
                C4AQ c4aq = c89744Gn.A00.A01;
                int iA07 = AbstractC22360AkL.A07(c89744Gn.A03);
                C89744Gn c89744Gn3 = ((C25501Bxd) c4aq).A09;
                if (c89744Gn3 != null) {
                    C27076CoT c27076CoT = new C27076CoT();
                    c27076CoT.A00 = iA07;
                    c89744Gn3.A00(c27076CoT);
                    return null;
                }
                return null;
            case -58548122:
                C1GB c1gbA0M = AbstractC22356AkH.A0M(c89744Gn.A00.A00);
                if (c1gbA0M != null && (c89744Gn2 = ((C25501Bxd) c1gbA0M).A08) != null) {
                    C170877yM.A00(c89744Gn2, StickerStoreClickEvent.A03);
                    return null;
                }
                return null;
            case 196898624:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) c2qo.A01;
                int i = c2qo.A00;
                C25501Bxd c25501Bxd = (C25501Bxd) c4aq2;
                int i2 = c25501Bxd.A02;
                int i3 = c25501Bxd.A01;
                Integer num = c25501Bxd.A0D;
                InterfaceC22548AnS interfaceC22548AnS = c25501Bxd.A0B;
                Drawable drawableA05 = c25501Bxd.A05(c41681s6);
                C18O.A1P(c41681s6, 0, abstractC22426AlQ);
                if (abstractC22426AlQ instanceof C25842CGk) {
                    StickerPack stickerPack = ((C25842CGk) abstractC22426AlQ).A00;
                    C53E c53eA06 = C53C.A06(c41681s6);
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    c53gA0E.A0J = true;
                    c53gA0E.A05(drawableA05);
                    c53gA0E.A0D = InterfaceC84623wX.A00;
                    c53gA0E.A01(InterfaceC84623wX.A05);
                    AbstractC165617oR.A18(c53eA06, c53gA0E);
                    c53eA06.A28("android.widget.Button");
                    contextA002 = C41681s6.A00(c41681s6);
                    c53eA06.A1Q(AbstractC168877uz.A01(contextA002, num));
                    c53eA06.A1K(C01882._name_removed__res_0x7f190009);
                    c53eA06.A1A(C01882._name_removed__res_0x7f190009);
                    c53eA06.A2T(A0F);
                    c53eA06.A2P(stickerPack.A05);
                    String str = stickerPack.A0C;
                    c53eA06.A2A(str);
                    boolean zA1P = AnonymousClass001.A1P(i2, i);
                    StringBuilder sbA0n = AnonymousClass001.A0n(str);
                    A07(c41681s6, sbA0n, zA1P);
                    c53eA06.A2L(C24750yX.A03(sbA0n));
                    c1gbA0E2 = AbstractC22352AkD.A0F(c53eA06);
                } else {
                    if (interfaceC22548AnS != null) {
                        iCsH = interfaceC22548AnS.CsH(i2 == i ? C0RG.A0Q : C0RG.A0S);
                    } else if (i2 != i || (iCsH = abstractC22426AlQ.A03) == -1) {
                        iCsH = abstractC22426AlQ.A01;
                    }
                    C2GG c2ggA05 = C2GF.A05(c41681s6);
                    c2ggA05.A28("android.widget.Button");
                    int i4 = abstractC22426AlQ.A00;
                    boolean zA1P2 = AnonymousClass001.A1P(i2, i);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c41681s6.A0P(i4));
                    A07(c41681s6, sbA0k, zA1P2);
                    c2ggA05.A2L(C24750yX.A03(sbA0k));
                    contextA002 = C41681s6.A00(c41681s6);
                    c2ggA05.A1Q(AbstractC168877uz.A01(contextA002, num));
                    c2ggA05.A1K(C01882._name_removed__res_0x7f190009);
                    c2ggA05.A1A(C01882._name_removed__res_0x7f190009);
                    c2ggA05.A2S(abstractC22426AlQ.A02);
                    c2ggA05.A2A(abstractC22426AlQ.A05);
                    c2ggA05.A2P(iCsH);
                    c1gbA0E2 = AbstractC22352AkD.A0E(c2ggA05);
                }
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2P(c1gbA0E2);
                anonymousClass273A01.A2U();
                anonymousClass273A01.A2V();
                if (i2 == i) {
                    shapeDrawableA08 = AbstractC22363AkO.A08(contextA002.getResources(), new float[8], C01882._name_removed__res_0x7f190046);
                    shapeDrawableA08.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
                } else {
                    shapeDrawableA08 = null;
                }
                anonymousClass273A01.A1Q(shapeDrawableA08);
                anonymousClass273A01.A1K(C01882._name_removed__res_0x7f190027);
                anonymousClass273A01.A1A(C01882._name_removed__res_0x7f190020);
                anonymousClass273A01.A1a(c41681s6.A0G(C25501Bxd.class, "StickersTabBarComponent", AnonymousClass001.A1Z(i), -89811510));
                AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A2P(anonymousClass271);
                anonymousClass273A012.A2U();
                anonymousClass273A012.A2V();
                anonymousClass273A012.A1L(2132344832);
                return AbstractC22354AkF.A0d(anonymousClass273A012.A00, c2q5A0X);
            case 239257522:
                C2QO c2qo2 = (C2QO) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                AbstractC22426AlQ abstractC22426AlQ2 = (AbstractC22426AlQ) c2qo2.A01;
                int i5 = c2qo2.A00;
                C25501Bxd c25501Bxd2 = (C25501Bxd) c4aq3;
                int i6 = c25501Bxd2.A02;
                int i7 = c25501Bxd2.A03;
                int i8 = c25501Bxd2.A01;
                Integer num2 = c25501Bxd2.A0D;
                Drawable drawableA052 = c25501Bxd2.A05(c41681s62);
                C18O.A1O(c41681s62, 0, abstractC22426AlQ2);
                if (abstractC22426AlQ2 instanceof C25842CGk) {
                    StickerPack stickerPack2 = ((C25842CGk) abstractC22426AlQ2).A00;
                    C53E c53eA062 = C53C.A06(c41681s62);
                    C53G c53gA0E2 = AbstractC165607oQ.A0E();
                    c53gA0E2.A0J = true;
                    c53gA0E2.A05(drawableA052);
                    c53gA0E2.A0D = InterfaceC84623wX.A00;
                    c53gA0E2.A01(InterfaceC84623wX.A05);
                    AbstractC165617oR.A18(c53eA062, c53gA0E2);
                    c53eA062.A28("android.widget.Button");
                    contextA00 = C41681s6.A00(c41681s62);
                    c53eA062.A1Q(AbstractC168877uz.A01(contextA00, num2));
                    c53eA062.A1K(C01882._name_removed__res_0x7f190043);
                    c53eA062.A0N();
                    c53eA062.A2T(A0F);
                    c53eA062.A2P(stickerPack2.A05);
                    String str2 = stickerPack2.A0C;
                    c53eA062.A2A(str2);
                    c53eA062.A1r(AnonymousClass277.VERTICAL);
                    c53eA062.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19000d);
                    z = i6 == i5;
                    StringBuilder sbA0n2 = AnonymousClass001.A0n(str2);
                    A07(c41681s62, sbA0n2, z);
                    c53eA062.A2L(C24750yX.A03(sbA0n2));
                    c53eA062.A1a(c41681s62.A0G(C25501Bxd.class, "StickersTabBarComponent", AnonymousClass001.A1Z(i5), -89811510));
                    c1gbA0E = AbstractC22352AkD.A0F(c53eA062);
                } else {
                    C2GG c2ggA052 = C2GF.A05(c41681s62);
                    c2ggA052.A28("android.widget.Button");
                    int i9 = abstractC22426AlQ2.A00;
                    z = i6 == i5;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append(c41681s62.A0P(i9));
                    A07(c41681s62, sbA0k2, z);
                    c2ggA052.A2L(C24750yX.A03(sbA0k2));
                    contextA00 = C41681s6.A00(c41681s62);
                    c2ggA052.A1Q(AbstractC168877uz.A01(contextA00, num2));
                    c2ggA052.A1K(C01882._name_removed__res_0x7f190043);
                    c2ggA052.A0N();
                    c2ggA052.A2S(abstractC22426AlQ2.A02);
                    c2ggA052.A2P(abstractC22426AlQ2.A01);
                    c2ggA052.A2A(abstractC22426AlQ2.A05);
                    c2ggA052.A1P(C01882._name_removed__res_0x7f190079);
                    c2ggA052.A1a(c41681s62.A0G(C25501Bxd.class, "StickersTabBarComponent", AnonymousClass001.A1Z(i5), -89811510));
                    c1gbA0E = AbstractC22352AkD.A0E(c2ggA052);
                }
                C1GB c1gb = c1gbA0E;
                C2Q5 c2q5A0X2 = AbstractC22352AkD.A0X();
                C1GB c1gb2 = c1gbA0E;
                if (i6 == i5) {
                    Drawable drawableA01 = AbstractC168877uz.A01(contextA00, num2);
                    C24446Bfv c24446Bfv = new C24446Bfv();
                    c24446Bfv.A03 = c1gb;
                    c24446Bfv.A01 = i8;
                    c24446Bfv.A00 = i7;
                    c24446Bfv.A02 = drawableA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gb2 = c24446Bfv;
                }
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X2);
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                AbstractC22426AlQ abstractC22426AlQ3 = (AbstractC22426AlQ) c2qd.A01;
                AbstractC22426AlQ abstractC22426AlQ4 = (AbstractC22426AlQ) c2qd.A00;
                C18P.A1I(abstractC22426AlQ3, abstractC22426AlQ4);
                return Boolean.valueOf(C24750yX.areEqual(abstractC22426AlQ3.A05, abstractC22426AlQ4.A05));
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C51532Py c51532PyA2N;
        C51542Pz c51542PzA05;
        FbUserSession fbUserSession = this.A07;
        ImmutableList immutableList = this.A0C;
        float f = this.A00;
        int i = this.A04;
        Integer num = this.A0D;
        InterfaceC22548AnS interfaceC22548AnS = this.A0B;
        int i2 = this.A01;
        int i3 = this.A06;
        boolean z = this.A0E;
        String strA0O = c41681s6.A0O();
        CY2 cy2 = new CY2();
        cy2.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC44603KzN interfaceC44603KzNACS = (InterfaceC44603KzN) c41681s6.A0N(cy2, strA0O, 0);
        if (interfaceC44603KzNACS == null) {
            C2SW c2sw = new C2SW();
            c2sw.A01 = 0;
            interfaceC44603KzNACS = c2sw.ACS();
            c41681s6.A0U(cy2, interfaceC44603KzNACS, strA0O, 0);
        }
        C52082Sn c52082SnA06 = A06(c41681s6);
        C24750yX.A0G(fbUserSession, 1);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1A(C01882._name_removed__res_0x7f190043);
        c26uA01.A0q(100.0f);
        c26uA01.A0L();
        if (z) {
            c51532PyA2N = null;
        } else {
            C51542Pz c51542PzA052 = C51532Py.A05(c41681s6);
            c51542PzA052.A2R(0);
            c51542PzA052.A2Q(-3355444);
            c51542PzA052.A2P(2.0f);
            c51542PzA052.A22(AnonymousClass277.TOP, 0);
            c51542PzA052.A22(AnonymousClass277.LEFT, 0);
            c51542PzA052.A22(AnonymousClass277.RIGHT, 0);
            c51542PzA052.A0R();
            c51532PyA2N = c51542PzA052.A2N();
        }
        c26uA01.A2P(c51532PyA2N);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0b(100.0f);
        anonymousClass273A01.A0q(100.0f);
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A0K();
        c2SdA05.A2a(true);
        c2SdA05.A0b(100.0f);
        c2SdA05.A2Y(interfaceC44603KzNACS);
        c2SdA05.A2X(c52082SnA06);
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(new C44101wk(c41681s6), immutableList);
        c2q1A0U.A05(z ? c41681s6.A0D(C25501Bxd.class, "StickersTabBarComponent", 196898624) : c41681s6.A0D(C25501Bxd.class, "StickersTabBarComponent", 239257522));
        c2q1A0U.A04(c41681s6.A0D(C25501Bxd.class, "StickersTabBarComponent", 947264300));
        c2SdA05.A2W(c2q1A0U.A01());
        anonymousClass273A01.A2P(c2SdA05.A2N());
        if (z) {
            c51542PzA05 = null;
        } else {
            c51542PzA05 = C51532Py.A05(c41681s6);
            c51542PzA05.A2R(1);
            c51542PzA05.A2Q(-3355444);
            c51542PzA05.A0b(70.0f);
            c51542PzA05.A00.A02 = 1;
            c51542PzA05.A0G();
        }
        anonymousClass273A01.A2O(c51542PzA05);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num2 = C0RG.A00;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61692qy.A01(null, num2, c28u, 1), num2, AbstractC168877uz.A01(C41681s6.A00(c41681s6), num), 2), new C28925Dj0(c41681s6, 4), 2);
        C24711BkC c24711BkC = new C24711BkC();
        c24711BkC.A04 = fbUserSession;
        c24711BkC.A03 = i3;
        c24711BkC.A01 = i;
        c24711BkC.A00 = f;
        c24711BkC.A02 = i2;
        c24711BkC.A06 = interfaceC22548AnS;
        c24711BkC.A05 = c29xA0W;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22355AkG.A1D(c26uA01, c24711BkC, anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 73593826) {
            C41681s6 c41681s6 = c52052Sj.A00;
            int i = ((C27076CoT) obj).A00;
            AbstractC165627oS.A0N().A08(new RunnableC28781Dgg(A06(c41681s6), i), 100L);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A0A;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0D, this.A0B, Boolean.valueOf(this.A0E), this.A07, Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A09, Integer.valueOf(this.A03), Float.valueOf(this.A00), Integer.valueOf(this.A04), Integer.valueOf(this.A05), this.A0C, Integer.valueOf(this.A06)};
    }
}
