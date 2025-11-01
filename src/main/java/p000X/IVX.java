package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVX extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("ZeroFlexOptinInterstitialRedesignComponent");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44475KxH A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39299Ild A02;

    public IVX() {
        super("ZeroFlexOptinInterstitialRedesignComponent");
    }

    public static C26T A05(C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C28u c28u = C28u.CENTER;
        c49312FhA05.A1o(c28u);
        c49312FhA05.A2R(C01892.connectivity_free_facebook_assets_opt_in);
        c49312FhA05.A2T(ImageView.ScaleType.FIT_START);
        c49312FhA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190009);
        c49312FhA05.A1M(2132344837);
        c26uA01.A2O(c49312FhA05);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
        c1071951tA05.A1o(c28u);
        c1071951tA05.A1K(C01882._name_removed__res_0x7f190002);
        c1071951tA05.A1A(C01882._name_removed__res_0x7f190002);
        c1071951tA05.A2O();
        anonymousClass273A01.A2O(c1071951tA05);
        anonymousClass273A01.A0Y(0.67f);
        anonymousClass273A01.A2V();
        c26uA01.A2O(anonymousClass273A01);
        c26uA01.A2R(c28u);
        AbstractC36440HSv.A14(c26uA01, c41681s6);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -411249613) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            InterfaceC44475KxH interfaceC44475KxH = ((IVX) c4aq).A01;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:ZeroFlexOptinInterstitialRedesignComponent.setShouldShowSpinner");
            }
            interfaceC44475KxH.CSV();
            return null;
        }
        if (i == 826983461) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            InterfaceC44475KxH interfaceC44475KxH2 = ((IVX) c4aq2).A01;
            if (c41681s62.A02 != null) {
                c41681s62.A0S(AbstractC22359AkK.A0N(), "updateState:ZeroFlexOptinInterstitialRedesignComponent.setShouldShowSpinner");
            }
            interfaceC44475KxH2.CMO();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Context context;
        SpannableString spannableStringA0d;
        IWG iwg = (IWG) AbstractC165617oR.A0K(c41681s6);
        C39299Ild c39299Ild = this.A02;
        if (iwg.A00) {
            return A05(c41681s6);
        }
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A03();
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        c41921JrmA00.A09(enumC49722Gy);
        C40831JUi c40831JUiA02 = c41921JrmA00.A02();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2A("optin_container");
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C28u c28u = C28u.CENTER;
        c49312FhA05.A1o(c28u);
        c49312FhA05.A2R(C01892.connectivity_free_facebook_assets_opt_in);
        c49312FhA05.A2T(ImageView.ScaleType.FIT_START);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c49312FhA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f190009);
        c49312FhA05.A1M(2132344837);
        c26uA01.A2O(c49312FhA05);
        I14 i14 = new I14(c41681s6);
        String str = c39299Ild.A0D;
        if (str == null) {
            ((AbstractC42040JuP) i14).A00 = true;
        }
        i14.A06 = str;
        i14.A04 = EnumC40022Iym.A0F;
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.ALL;
        i14.A0v(anonymousClass2772, C01882._name_removed__res_0x7f19000e);
        i14.A89(c28u);
        i14.A05 = c40831JUiA02;
        CallerContext callerContext = A03;
        AbstractC42040JuP.A0B(callerContext, i14, c26uA01);
        I14 i142 = new I14(c41681s6);
        String str2 = ((AbstractC41912Jrb) c39299Ild).A06;
        if (str2 == null) {
            ((AbstractC42040JuP) i142).A00 = true;
        }
        i142.A06 = str2;
        AbstractC42040JuP.A0L(EnumC41571rt.A20, i142, AbstractC42040JuP.A0A(i142, EnumC40022Iym.A04, c28u, anonymousClass2772), enumC49722Gy);
        AbstractC42040JuP.A0B(callerContext, i142, c26uA01);
        I14 i143 = new I14(c41681s6);
        synchronized (K4P.class) {
            String str3 = ((AbstractC41912Jrb) c39299Ild).A04;
            C40924JYd c40924JYd = new C40924JYd(0, str3 != null ? str3.length() : 0);
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43229KbG(c41681s6, 12));
            Integer num = C0RG.A0N;
            J48 j48 = new J48();
            j48.A00 = c40924JYd;
            j48.A02 = num;
            j48.A01 = c49332FjA0b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) j48);
            context = c41681s6.A0C;
            C24750yX.A0G(context, 0);
            C41601rw c41601rw = new C41601rw(context, null);
            C24750yX.A0G(str3, 0);
            C24750yX.A0G(immutableListM411of, 1);
            spannableStringA0d = AbstractC36435HSq.A0d(str3);
            C4GG c4ggA0e = C18N.A0e(immutableListM411of);
            while (c4ggA0e.hasNext()) {
                J48 j482 = (J48) c4ggA0e.next();
                Integer num2 = j482.A02;
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    throw AnonymousClass001.A0R("colorType");
                }
                if (iIntValue == 1) {
                    throw AnonymousClass001.A0R(TraceFieldType.Uri);
                }
                if (iIntValue == 2) {
                    throw AnonymousClass001.A0R("drawable");
                }
                if (iIntValue != 3) {
                    throw AbstractC10760Rg.A04("Unknown span type: ", JCO.A00(num2));
                }
                C89744Gn c89744Gn = j482.A01;
                Integer num3 = C0RG.A00;
                C24750yX.A0G(num3, 5);
                C37173Hjr c37173Hjr = new C37173Hjr();
                c37173Hjr.A01 = c41601rw;
                c37173Hjr.A02 = c89744Gn;
                c37173Hjr.A03 = num3;
                c37173Hjr.A00 = C43911wQ.A01(context, num);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C40924JYd c40924JYd2 = j482.A00;
                int i = c40924JYd2.A01;
                spannableStringA0d.setSpan(c37173Hjr, i, c40924JYd2.A00 + i, 33);
            }
        }
        i143.A06 = spannableStringA0d;
        i143.A04 = EnumC40022Iym.A0G;
        i143.A0v(anonymousClass2772, C01882._name_removed__res_0x7f19000e);
        i143.A89(c28u);
        i143.A05 = c40831JUiA02;
        AbstractC42040JuP.A0B(callerContext, i143, c26uA01);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2R(c26uA01.A00);
        C26u c26uA04 = AbstractC36441HSw.A04(c41681s6, c22826AsKA05);
        I0O i0o = new I0O(c41681s6);
        i0o.A0n("optin_primary_button");
        i0o.A0t(((AbstractC41912Jrb) c39299Ild).A09);
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        AbstractC42040JuP.A0G(i0o, c41681s6, IVX.class, "ZeroFlexOptinInterstitialRedesignComponent", 826983461);
        i0o.A0i(anonymousClass277, 2132344837);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.HORIZONTAL;
        i0o.A0i(anonymousClass2773, C01882._name_removed__res_0x7f19000e);
        AbstractC42040JuP.A0B(callerContext, i0o, c26uA04);
        I0O i0o2 = new I0O(c41681s6);
        i0o2.A0n("optin_secondary_button");
        i0o2.A0t(c39299Ild.A0B);
        ((I1C) i0o2).A03 = EnumC39945IxS.A06;
        AbstractC42040JuP.A0G(i0o2, c41681s6, IVX.class, "ZeroFlexOptinInterstitialRedesignComponent", -411249613);
        i0o2.A0i(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19000e);
        i0o2.A0i(anonymousClass2773, C01882._name_removed__res_0x7f19000e);
        AbstractC42040JuP.A0B(callerContext, i0o2, c26uA04);
        c26uA04.A15(AbstractC36435HSq.A0H(context));
        return c26uA04.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWG();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((IWG) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
