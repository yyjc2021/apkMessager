package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.marketplace.banner.messagingcommerce.MarkAsShippedShipmentDetailsFragment;
import com.facebook.payments.p2m.logging.McomThreadIds;

/* loaded from: classes8.dex */
public final class IUE extends AbstractC63432tz {
    public static final CallerContext A0B = CallerContext.A0B("MarketplaceBannerMarkAsShippedInterstitialBottomSheetComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    public IUE() {
        super("MarketplaceBannerMarkAsShippedInterstitialBottomSheetComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        int i;
        int i2 = c89744Gn.A01;
        if (i2 != -2045263308) {
            if (i2 != -1676405796) {
                if (i2 != -1048037474) {
                    return null;
                }
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            IUE iue = (IUE) c89744Gn.A00.A01;
            View.OnClickListener onClickListener = iue.A00;
            String str = iue.A09;
            C135256Vv c135256Vv = (C135256Vv) AbstractC272018e.A05(69316);
            onClickListener.onClick(null);
            c135256Vv.A03(C0RG.A0D, str);
            return null;
        }
        IUE iue2 = (IUE) c89744Gn.A00.A01;
        FbUserSession fbUserSession = iue2.A02;
        C58462jc c58462jc = iue2.A03;
        String str2 = iue2.A08;
        String str3 = iue2.A09;
        String str4 = iue2.A06;
        String str5 = iue2.A05;
        String str6 = iue2.A07;
        String str7 = iue2.A04;
        C0X0 c0x0 = iue2.A01;
        String str8 = iue2.A0A;
        View.OnClickListener onClickListener2 = iue2.A00;
        C135256Vv c135256Vv2 = (C135256Vv) AbstractC272018e.A05(69316);
        NLB nlb = (NLB) C272118f.A01(115349);
        onClickListener2.onClick(null);
        c135256Vv2.A03(C0RG.A0E, str3);
        try {
            i = Integer.parseInt(str4);
        } catch (NumberFormatException unused) {
            i = -1;
        }
        String strA0m = c58462jc.A0m();
        C2N6.A07(str8, "sessionId");
        C2N6.A07(str2, "messageThreadId");
        C2N6.A07(strA0m, "messageThreadGraphQLId");
        C2N6.A07(str6, "listingInventoryType");
        nlb.A02(fbUserSession, ML0.CLICK, ML2.MARK_AS_SHIPPED, new McomThreadIds(str7, str6, strA0m, i, str2, str3, str8), null, AbstractC93724aA.A00(1309));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList(AbstractC93724aA.A00(236), AnonymousClass001.A0v(AbstractC42030JuA.A01(c58462jc)));
        bundleA0G.putString(AbstractC93724aA.A00(238), str2);
        bundleA0G.putString(AbstractC93724aA.A00(233), str7);
        bundleA0G.putString(AbstractC93724aA.A00(239), str8);
        bundleA0G.putString(AbstractC93724aA.A00(234), str5);
        bundleA0G.putString(AbstractC93724aA.A00(237), str6);
        bundleA0G.putInt(AbstractC93724aA.A00(235), i);
        bundleA0G.putBoolean(AbstractC93724aA.A00(240), false);
        MarkAsShippedShipmentDetailsFragment markAsShippedShipmentDetailsFragment = new MarkAsShippedShipmentDetailsFragment();
        markAsShippedShipmentDetailsFragment.setArguments(bundleA0G);
        markAsShippedShipmentDetailsFragment.A0x(c0x0, AbstractC93724aA.A00(776));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A05;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        String strA0l = AbstractC93744aC.A0l(AbstractC165607oQ.A09(c41681s6), str, 2132025187);
        if (strA0l == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = strA0l;
        C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, EnumC40022Iym.A06);
        c41921JrmA09.A06(EnumC41571rt.A20);
        AbstractC42040JuP.A0N(i14A08, c41921JrmA09);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        i14A08.A0s(anonymousClass277, AbstractC165607oQ.A02(enumC45451zD));
        CallerContext callerContext = A0B;
        AbstractC42040JuP.A0B(callerContext, i14A08, c26uA01);
        I12 i12 = new I12(c41681s6);
        I0R i0r = new I0R(c41681s6);
        AbstractC42040JuP.A0G(i0r, c41681s6, IUE.class, "MarketplaceBannerMarkAsShippedInterstitialBottomSheetComponent", -2045263308);
        i0r.A0q(2132025186);
        ((I1C) i0r).A03 = EnumC39945IxS.A02;
        i12.A0q(i0r);
        I0R i0r2 = new I0R(c41681s6);
        AbstractC42040JuP.A0G(i0r2, c41681s6, IUE.class, "MarketplaceBannerMarkAsShippedInterstitialBottomSheetComponent", -1676405796);
        i0r2.A0q(2132025185);
        ((I1C) i0r2).A03 = EnumC39945IxS.A06;
        i12.A0r(i0r2);
        AbstractC42040JuP.A0I(i12, enumC45451zD, AnonymousClass277.HORIZONTAL);
        AbstractC42040JuP.A0I(i12, enumC45451zD, AnonymousClass277.TOP);
        AbstractC42040JuP.A0I(i12, EnumC45451zD.A06, AnonymousClass277.BOTTOM);
        AbstractC42040JuP.A0B(callerContext, i12, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A05, this.A06, this.A00, this.A02, this.A01, this.A07, this.A03, this.A08, this.A09, this.A0A};
    }
}
