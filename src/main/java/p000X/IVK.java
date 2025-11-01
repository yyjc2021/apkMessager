package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class IVK extends AbstractC63432tz {
    public static final CallerContext A08 = CallerContext.A0C("InboxAdsEndCardComponentSpec", "InboxAdsEndCardComponent");
    public static final EnumC26001CMv A09 = EnumC26001CMv.CAROUSEL_END;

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
    public MigColorScheme A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public IVK() {
        super("InboxAdsEndCardComponent");
        this.A03 = A09;
        this.A00 = 0;
    }

    public static C89744Gn A05(C41681s6 c41681s6, C65K c65k) {
        return c41681s6.A0G(IVK.class, "InboxAdsEndCardComponent", new Object[]{c65k}, -1823397085);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1823397085) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object obj2 = c89744Gn.A03[0];
            float f = ((C2KK) obj).A00;
            IVK ivk = (IVK) c4aq;
            boolean z = ivk.A07;
            JVD jvd = ivk.A05;
            if (f >= 100.0f && jvd != null) {
                AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                jvd.A00(obj2.toString());
                return null;
            }
        } else {
            if (i == -1351902487) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                IVK ivk2 = (IVK) c4aq2;
                ivk2.A04.A03((C65K) c89744Gn.A03[0], ivk2.A00);
                return null;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53E c53eA06;
        C2HE c2heA0i;
        C2HE c2heA05;
        String str;
        InboxAdsMediaInfo inboxAdsMediaInfo = this.A02;
        MigColorScheme migColorScheme = this.A06;
        EnumC26001CMv enumC26001CMv = this.A03;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(migColorScheme.Az7());
        AbstractC88894Cm abstractC88894CmA01 = C26D.A01(c41681s6, null, 0);
        abstractC88894CmA01.A0Y(2.0f);
        c26uA01.A2O(abstractC88894CmA01);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        InboxAdsImage inboxAdsImage = inboxAdsMediaInfo.A05;
        if (inboxAdsImage == null) {
            c53eA06 = null;
        } else {
            c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A07(AbstractC22352AkD.A06(migColorScheme.Aw9()));
            c53gA0E.A0M = true;
            c53gA0E.A01(InterfaceC84623wX.A01);
            ((HTF) c53gA0E).A05 = C53V.A05;
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2P(inboxAdsImage.A00());
            c53eA06.A2T(A08);
            c53eA06.A17(2132026175);
            c53eA06.A2O(1.0f);
            c53eA06.A0p(100.0f);
            c53eA06.A0a(100.0f);
            c53eA06.A0r(12.0f);
            c53eA06.A2A("inbox_ad_postclick_image");
            C65K c65k = C65K.A0H;
            c53eA06.A1k(A05(c41681s6, c65k));
            AbstractC36436HSr.A1P(c53eA06, c41681s6, IVK.class, "InboxAdsEndCardComponent", new Object[]{c65k});
        }
        c26uA012.A2O(c53eA06);
        String str2 = inboxAdsMediaInfo.A0H;
        if (str2 == null || AbstractC36438HSt.A1a(str2)) {
            c2heA0i = null;
        } else {
            c2heA0i = AbstractC22359AkK.A0i(c41681s6, str2, false);
            c2heA0i.A2d();
            c2heA0i.A2U();
            c2heA0i.A2g(1);
            c2heA0i.A2p(migColorScheme);
            c2heA0i.A2A("inbox_ad_postclick_headline");
            C65K c65k2 = C65K.A0D;
            c2heA0i.A1k(A05(c41681s6, c65k2));
            c2heA0i.A1a(c41681s6.A0F(IVK.class, "InboxAdsEndCardComponent", new Object[]{c65k2}));
        }
        c26uA012.A2O(c2heA0i);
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
            C65K c65k3 = C65K.A0J;
            c2heA05.A1k(A05(c41681s6, c65k3));
            c2heA05.A1a(c41681s6.A0F(IVK.class, "InboxAdsEndCardComponent", new Object[]{c65k3}));
        }
        c26uA012.A2O(c2heA05);
        c26uA012.A2U();
        c26uA012.A0u(12.0f);
        c26uA01.A2O(c26uA012);
        AbstractC88894Cm abstractC88894CmA012 = C26D.A01(c41681s6, null, 0);
        abstractC88894CmA012.A0Y(3.0f);
        c26uA01.A2O(abstractC88894CmA012);
        c26uA01.A2A("inbox_ad_postclick_card");
        C65K c65k4 = C65K.A0I;
        AbstractC36436HSr.A1P(c26uA01, c41681s6, IVK.class, "InboxAdsEndCardComponent", new Object[]{c65k4});
        c26uA01.A1k(A05(c41681s6, c65k4));
        c26uA01.A0K();
        EnumC26001CMv.A01(c26uA01, c41681s6, enumC26001CMv, migColorScheme);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A06, this.A03, this.A01, Integer.valueOf(this.A00), this.A02, this.A05, Boolean.valueOf(this.A07)};
    }
}
