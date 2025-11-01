package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVl */
/* loaded from: classes8.dex */
public final class C38696IVl extends AbstractC63432tz {
    public static final CallerContext A09 = CallerContext.A0C("InboxAdsImageCardComponentSpec", "InboxAdsImageCardComponent");
    public static final EnumC26001CMv A0A = EnumC26001CMv.DEFAULT;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsMediaInfo A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC26001CMv A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsPostclickRenderState A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C38696IVl() {
        super("InboxAdsImageCardComponent");
        this.A03 = A0A;
        this.A00 = 0;
    }

    public static C89744Gn A05(C41681s6 c41681s6, C65K c65k) {
        return c41681s6.A0F(C38696IVl.class, "InboxAdsImageCardComponent", new Object[]{c65k});
    }

    public static C89744Gn A06(C41681s6 c41681s6, C65K c65k) {
        return c41681s6.A0G(C38696IVl.class, "InboxAdsImageCardComponent", new Object[]{c65k}, -1823397085);
    }

    public static IH1 A07(C41681s6 c41681s6) {
        C38696IVl c38696IVl = new C38696IVl();
        IH1 ih1 = new IH1(c38696IVl, c41681s6, 0, 0);
        ih1.A03 = new String[]{"clickListener", "colorScheme", "fbUserSession", "mediaInfo", "renderState"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        ih1.A02 = bitSetA1D;
        ih1.A01 = c38696IVl;
        ih1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ih1;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1823397085) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object obj2 = c89744Gn.A03[0];
            float f = ((C2KK) obj).A00;
            C38696IVl c38696IVl = (C38696IVl) c4aq;
            boolean z = c38696IVl.A08;
            JVD jvd = c38696IVl.A05;
            if (f >= 100.0f && jvd != null) {
                AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                jvd.A00(obj2.toString());
                return null;
            }
        } else {
            if (i == -1351902487) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                C38696IVl c38696IVl2 = (C38696IVl) c4aq2;
                c38696IVl2.A04.A03((C65K) c89744Gn.A03[0], c38696IVl2.A00);
                return null;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C53E c53eA06;
        C2HE c2heA0i;
        C2HE c2heA0i2;
        C2HE c2heA05;
        C26u c26uA01;
        C22824AsI c22824AsIA05;
        boolean z;
        C26u c26uA012;
        String str;
        InboxAdsMediaInfo inboxAdsMediaInfo = this.A02;
        MigColorScheme migColorScheme = this.A07;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A06;
        EnumC26001CMv enumC26001CMv = this.A03;
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A15(migColorScheme.Az7());
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        InboxAdsImage inboxAdsImage = inboxAdsMediaInfo.A05;
        if (inboxAdsImage == null) {
            c53eA06 = null;
        } else {
            c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2P(inboxAdsImage.A00());
            c53eA06.A2T(A09);
            c53eA06.A17(2132026175);
            c53eA06.A2O((float) inboxAdsMediaInfo.A00);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            C62O c62o = new C62O();
            c62o.setColor(migColorScheme.Aw9());
            c53gA0E.A07(c62o);
            c53gA0E.A01(InterfaceC84623wX.A01);
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2A("inbox_ad_postclick_image");
            C65K c65k = C65K.A0H;
            c53eA06.A1a(A05(c41681s6, c65k));
            c53eA06.A1k(A06(c41681s6, c65k));
        }
        c26uA014.A2O(c53eA06);
        String str2 = inboxAdsMediaInfo.A0H;
        if (str2 == null || AbstractC36438HSt.A1a(str2)) {
            c2heA0i = null;
        } else {
            c2heA0i = AbstractC22359AkK.A0i(c41681s6, str2, false);
            c2heA0i.A2d();
            c2heA0i.A2U();
            c2heA0i.A2p(migColorScheme);
            c2heA0i.A2A("inbox_ad_postclick_headline");
            C65K c65k2 = C65K.A0D;
            c2heA0i.A1k(A06(c41681s6, c65k2));
            c2heA0i.A1a(A05(c41681s6, c65k2));
        }
        String str3 = inboxAdsMediaInfo.A0D;
        if (str3 == null || AbstractC36438HSt.A1a(str3)) {
            c2heA0i2 = null;
        } else {
            c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str3, false);
            c2heA0i2.A2Z();
            c2heA0i2.A2V();
            c2heA0i2.A2p(migColorScheme);
            c2heA0i2.A2A("inbox_ad_postclick_card_description");
            C65K c65k3 = C65K.A02;
            c2heA0i2.A1k(A06(c41681s6, c65k3));
            c2heA0i2.A1a(A05(c41681s6, c65k3));
        }
        AdCallToAction adCallToAction = inboxAdsMediaInfo.A04;
        if (adCallToAction == null || (str = adCallToAction.A01) == null || AbstractC36438HSt.A1a(str) || C65H.A00(inboxAdsMediaInfo) || !inboxAdsMediaInfo.A0J) {
            c2heA05 = null;
        } else {
            c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2v(false);
            c2heA05.A2q(str);
            c2heA05.A2Z();
            c2heA05.A2V();
            c2heA05.A2g(1);
            c2heA05.A2p(migColorScheme);
            c2heA05.A2A("inbox_ad_postclick_normalized_domain");
            C65K c65k4 = C65K.A0J;
            c2heA05.A1k(A06(c41681s6, c65k4));
            c2heA05.A1a(A05(c41681s6, c65k4));
        }
        int i = 2;
        if (c2heA0i2 != null) {
            if (c2heA0i != null) {
                i = 1;
                c2heA0i.A2g(1);
            }
            c2heA0i2.A2g(i);
        } else {
            if (c2heA0i == null) {
                if (c2heA05 == null) {
                    c26uA01 = null;
                }
                if (adCallToAction != null || inboxAdsPostclickRenderState.A08) {
                    c22824AsIA05 = null;
                } else {
                    c22824AsIA05 = C22825AsJ.A05(c41681s6);
                    c22824AsIA05.A2L("");
                    c22824AsIA05.A2T(adCallToAction.A00());
                    c22824AsIA05.A2R(migColorScheme);
                    c22824AsIA05.A2A("inbox_ad_postclick_cta");
                    C65K c65k5 = C65K.A05;
                    c22824AsIA05.A1k(A06(c41681s6, c65k5));
                    c22824AsIA05.A1a(A05(c41681s6, c65k5));
                    c22824AsIA05.A0L();
                }
                if (c26uA01 == null || c22824AsIA05 != null) {
                    if (c26uA01 != null) {
                        z = true;
                        if (c22824AsIA05 == null) {
                        }
                        c26uA012 = C26D.A01(c41681s6, null, 0);
                        if (z) {
                            c26uA01 = C26D.A01(c41681s6, null, 0);
                            c26uA01.A0K();
                        }
                        c26uA012.A2O(c26uA01);
                        c26uA012.A2O(c22824AsIA05);
                        c26uA012.A1s(AnonymousClass277.ALL, 12.0f);
                        c26uA012.A0K();
                    } else if (c22824AsIA05 != null) {
                        c26uA01.A0r(12.0f);
                        c26uA01.A0K();
                    }
                    z = false;
                    c26uA012 = C26D.A01(c41681s6, null, 0);
                    if (z) {
                    }
                    c26uA012.A2O(c26uA01);
                    c26uA012.A2O(c22824AsIA05);
                    c26uA012.A1s(AnonymousClass277.ALL, 12.0f);
                    c26uA012.A0K();
                } else {
                    c26uA012 = null;
                }
                c26uA014.A2O(c26uA012);
                c26uA014.A0K();
                c26uA013.A2O(c26uA014);
                c26uA013.A2A("inbox_ad_postclick_card");
                C65K c65k6 = C65K.A0I;
                c26uA013.A1a(A05(c41681s6, c65k6));
                c26uA013.A1k(A06(c41681s6, c65k6));
                c26uA013.A0K();
                EnumC26001CMv.A01(c26uA013, c41681s6, enumC26001CMv, migColorScheme);
                return c26uA013.A00;
            }
            c2heA0i.A2g(2);
        }
        c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2O(c2heA0i);
        c26uA01.A2O(c2heA0i2);
        c26uA01.A2O(c2heA05);
        if (adCallToAction != null) {
            c22824AsIA05 = null;
        }
        if (c26uA01 == null) {
            if (c26uA01 != null) {
            }
            z = false;
            c26uA012 = C26D.A01(c41681s6, null, 0);
            if (z) {
            }
            c26uA012.A2O(c26uA01);
            c26uA012.A2O(c22824AsIA05);
            c26uA012.A1s(AnonymousClass277.ALL, 12.0f);
            c26uA012.A0K();
        }
        c26uA014.A2O(c26uA012);
        c26uA014.A0K();
        c26uA013.A2O(c26uA014);
        c26uA013.A2A("inbox_ad_postclick_card");
        C65K c65k62 = C65K.A0I;
        c26uA013.A1a(A05(c41681s6, c65k62));
        c26uA013.A1k(A06(c41681s6, c65k62));
        c26uA013.A0K();
        EnumC26001CMv.A01(c26uA013, c41681s6, enumC26001CMv, migColorScheme);
        return c26uA013.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A07, this.A03, this.A01, Integer.valueOf(this.A00), this.A02, this.A06, this.A05, Boolean.valueOf(this.A08)};
    }
}
