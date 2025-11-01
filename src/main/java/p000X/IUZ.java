package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IUZ extends AbstractC63432tz {
    public static final CallerContext A06 = CallerContext.A0B("MarketplaceBannerMarkAsPaidInterstitialBottomSheetComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public IUZ() {
        super("MarketplaceBannerMarkAsPaidInterstitialBottomSheetComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -2045263308) {
            if (i != -1676405796) {
                if (i != -1048037474) {
                    return null;
                }
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            IUZ iuz = (IUZ) c89744Gn.A00.A01;
            View.OnClickListener onClickListener = iuz.A00;
            String str = iuz.A05;
            C135256Vv c135256Vv = (C135256Vv) AbstractC272018e.A05(69316);
            onClickListener.onClick(null);
            c135256Vv.A03(C0RG.A05, str);
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        IUZ iuz2 = (IUZ) c4aq;
        C38710IVz c38710IVz = (C38710IVz) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = iuz2.A01;
        View.OnClickListener onClickListener2 = iuz2.A00;
        String str2 = iuz2.A03;
        String str3 = iuz2.A04;
        String str4 = iuz2.A05;
        C6WO c6wo = c38710IVz.A00;
        C135256Vv c135256Vv2 = (C135256Vv) AbstractC272018e.A05(69316);
        onClickListener2.onClick(null);
        c6wo.A00(c41681s6.A0C, fbUserSession, C18N.A0g(), str2, str3, str4);
        c135256Vv2.A03(C0RG.A06, str4);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A02;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        String strA0l = AbstractC93744aC.A0l(AbstractC165607oQ.A09(c41681s6), str, 2132025178);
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
        CallerContext callerContext = A06;
        AbstractC42040JuP.A0B(callerContext, i14A08, c26uA01);
        I12 i12 = new I12(c41681s6);
        I0R i0r = new I0R(c41681s6);
        AbstractC42040JuP.A0G(i0r, c41681s6, IUZ.class, "MarketplaceBannerMarkAsPaidInterstitialBottomSheetComponent", -2045263308);
        i0r.A0q(2132025177);
        ((I1C) i0r).A03 = EnumC39945IxS.A02;
        i12.A0q(i0r);
        I0R i0r2 = new I0R(c41681s6);
        AbstractC42040JuP.A0G(i0r2, c41681s6, IUZ.class, "MarketplaceBannerMarkAsPaidInterstitialBottomSheetComponent", -1676405796);
        i0r2.A0q(2132025176);
        ((I1C) i0r2).A03 = EnumC39945IxS.A06;
        i12.A0r(i0r2);
        AbstractC42040JuP.A0I(i12, enumC45451zD, AnonymousClass277.HORIZONTAL);
        AbstractC42040JuP.A0I(i12, enumC45451zD, AnonymousClass277.TOP);
        AbstractC42040JuP.A0I(i12, EnumC45451zD.A06, AnonymousClass277.BOTTOM);
        AbstractC42040JuP.A0B(callerContext, i12, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38710IVz();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38710IVz c38710IVz = (C38710IVz) abstractC64162vT;
        Object objA07 = AbstractC272018e.A07(c41681s6.A0C, 49351);
        if (objA07 != null) {
            c38710IVz.A00 = (C6WO) objA07;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03, this.A04, this.A05};
    }
}
