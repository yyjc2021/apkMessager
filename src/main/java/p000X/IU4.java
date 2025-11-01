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
public final class IU4 extends AbstractC63432tz {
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

    public IU4() {
        super("ZeroFlexOptinInterstitialAlignedComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -411249613) {
            ((IU4) c89744Gn.A00.A01).A01.CSV();
            return null;
        }
        if (i == 826983461) {
            ((IU4) c89744Gn.A00.A01).A01.CMO();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        SpannableString spannableStringA0d;
        C39299Ild c39299Ild = this.A02;
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A03();
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        c41921JrmA00.A09(enumC49722Gy);
        C40831JUi c40831JUiA02 = c41921JrmA00.A02();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2A("optin_container");
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C28u c28u = C28u.CENTER;
        c49312FhA05.A1o(c28u);
        c49312FhA05.A2R(C01892.connectivity_free_facebook_assets_opt_in);
        c49312FhA05.A2T(ImageView.ScaleType.FIT_START);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c49312FhA05.A1t(anonymousClass277, 32.0f);
        c49312FhA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f190009);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c49312FhA05.A1z(anonymousClass2772, 2132344837);
        c26uA012.A2O(c49312FhA05);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        String str = c39299Ild.A0D;
        if (str == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = str;
        i14A08.A04 = EnumC40022Iym.A0F;
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.ALL;
        i14A08.A0v(anonymousClass2773, C01882._name_removed__res_0x7f19000e);
        i14A08.A89(c28u);
        i14A08.A05 = c40831JUiA02;
        CallerContext callerContext = A03;
        AbstractC42040JuP.A0B(callerContext, i14A08, c26uA013);
        I14 i14A082 = AbstractC42040JuP.A08(c41681s6, 0);
        String str2 = ((AbstractC41912Jrb) c39299Ild).A06;
        if (str2 == null) {
            ((AbstractC42040JuP) i14A082).A00 = true;
        }
        i14A082.A06 = str2;
        EnumC40022Iym enumC40022Iym = EnumC40022Iym.A04;
        C41921Jrm c41921JrmA0A = AbstractC42040JuP.A0A(i14A082, enumC40022Iym, c28u, anonymousClass2773);
        EnumC41571rt enumC41571rt = EnumC41571rt.A20;
        AbstractC42040JuP.A0L(enumC41571rt, i14A082, c41921JrmA0A, enumC49722Gy);
        AbstractC42040JuP.A0B(callerContext, i14A082, c26uA013);
        I14 i14A083 = AbstractC42040JuP.A08(c41681s6, 0);
        String str3 = ((AbstractC41912Jrb) c39299Ild).A07;
        if (str3 == null) {
            ((AbstractC42040JuP) i14A083).A00 = true;
        }
        i14A083.A06 = str3;
        AbstractC42040JuP.A0L(enumC41571rt, i14A083, AbstractC42040JuP.A0A(i14A083, enumC40022Iym, c28u, anonymousClass2773), enumC49722Gy);
        AbstractC42040JuP.A0B(callerContext, i14A083, c26uA013);
        c26uA013.A0P();
        AbstractC22352AkD.A1G(c26uA013, c26uA01);
        Context context = c41681s6.A0C;
        C41611rx c41611rx = C41601rw.A02;
        c26uA01.A15(c41611rx.A00(context));
        C26T c26t = c26uA01.A00;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2R(c26t);
        C26u c26uA04 = AbstractC36441HSw.A04(c41681s6, c22826AsKA05);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        String str4 = c39299Ild.A0C;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2V();
        anonymousClass273A01.A1s(anonymousClass2772, 32.0f);
        I14 i14 = new I14(c41681s6);
        String strA0Z = AbstractC10760Rg.A0Z(str4, " ");
        if (strA0Z == null) {
            ((AbstractC42040JuP) i14).A00 = true;
        }
        i14.A06 = strA0Z;
        C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14, EnumC40022Iym.A06);
        c41921JrmA09.A06(enumC41571rt);
        AbstractC42040JuP.A0N(i14, c41921JrmA09);
        AbstractC42040JuP.A0D(callerContext, i14, anonymousClass273A01);
        I14 i142 = new I14(c41681s6);
        synchronized (K4O.class) {
            String str5 = ((AbstractC41912Jrb) c39299Ild).A04;
            C40924JYd c40924JYd = new C40924JYd(0, str5 != null ? str5.length() : 0);
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43229KbG(c41681s6, 11));
            Integer num = C0RG.A0N;
            J48 j48 = new J48();
            j48.A00 = c40924JYd;
            j48.A02 = num;
            j48.A01 = c49332FjA0b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) j48);
            C24750yX.A0G(context, 0);
            C41601rw c41601rw = new C41601rw(context, null);
            C24750yX.A0G(str5, 0);
            C24750yX.A0G(immutableListM411of, 1);
            spannableStringA0d = AbstractC36435HSq.A0d(str5);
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
        i142.A06 = spannableStringA0d;
        AbstractC42040JuP.A0K(EnumC41571rt.A0B, i142, AbstractC42040JuP.A09(i142, EnumC40022Iym.A07));
        AbstractC22355AkG.A1D(c26uA014, i142.A0T(callerContext), anonymousClass273A01);
        I0O i0o = new I0O(c41681s6);
        i0o.A0n("optin_primary_button");
        i0o.A0t(((AbstractC41912Jrb) c39299Ild).A09);
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        AbstractC42040JuP.A0G(i0o, c41681s6, IU4.class, "ZeroFlexOptinInterstitialAlignedComponent", 826983461);
        i0o.A0e(anonymousClass2772, 8.0f);
        AbstractC42040JuP.A0B(callerContext, i0o, c26uA014);
        I0O i0o2 = new I0O(c41681s6);
        i0o2.A0n("optin_secondary_button");
        i0o2.A0t(c39299Ild.A0B);
        ((I1C) i0o2).A03 = EnumC39945IxS.A06;
        AbstractC42040JuP.A0G(i0o2, c41681s6, IU4.class, "ZeroFlexOptinInterstitialAlignedComponent", -411249613);
        AbstractC42040JuP.A0B(callerContext, i0o2, c26uA014);
        c26uA014.A0P();
        c26uA014.A1t(anonymousClass2772, 32.0f);
        AbstractC22352AkD.A1G(c26uA014, c26uA04);
        c26uA04.A15(c41611rx.A00(context));
        return c26uA04.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
