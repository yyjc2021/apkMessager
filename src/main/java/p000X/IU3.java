package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.zero.cms.ZeroCmsUtil;

/* loaded from: classes8.dex */
public final class IU3 extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("DialtoneManualSwitcherNuxRedesignComponent");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44082Kqn A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    public IU3() {
        super("DialtoneManualSwitcherNuxRedesignComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            ((FbFragmentActivity) ((IU3) c89744Gn.A00.A01).A01).finish();
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA04;
        int i;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) C272118f.A01(49602);
        String strA042 = zeroCmsUtil.A04(fbUserSession, "switch_between_modes", c41681s6.A0P(2132024682));
        String strA0P = null;
        if (z) {
            strA04 = zeroCmsUtil.A04(fbUserSession, "fb_select_nux_description", c41681s6.A0P(2132022801));
            if (strA04.equals(c41681s6.A0P(2132022801))) {
                i = 2132022802;
                strA0P = c41681s6.A0P(i);
            }
        } else {
            strA04 = zeroCmsUtil.A04(fbUserSession, "zero_nux_subdescription", c41681s6.A0P(2132022795));
            if (strA04.equals(c41681s6.A0P(2132022795))) {
                i = 2132022796;
                strA0P = c41681s6.A0P(i);
            }
        }
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A03();
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        c41921JrmA00.A09(enumC49722Gy);
        C40831JUi c40831JUiA02 = c41921JrmA00.A02();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2A("dialtone_nux_redesign");
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C28u c28u = C28u.CENTER;
        c49312FhA05.A1o(c28u);
        c49312FhA05.A2R(C01892.connectivity_free_facebook_assets_nux);
        c49312FhA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190009);
        c49312FhA05.A1M(2132344837);
        c49312FhA05.A2T(ImageView.ScaleType.FIT_START);
        c26uA01.A2O(c49312FhA05);
        I14 i14 = new I14(c41681s6);
        if (strA042 == null) {
            ((AbstractC42040JuP) i14).A00 = true;
        }
        i14.A06 = strA042;
        i14.A04 = EnumC40022Iym.A0F;
        i14.A0o(true);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        i14.A0v(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        i14.A89(c28u);
        i14.A05 = c40831JUiA02;
        i14.A0n("nux_title");
        CallerContext callerContext = A03;
        AbstractC42040JuP.A0B(callerContext, i14, c26uA01);
        I14 i142 = new I14(c41681s6);
        i142.A06 = strA04;
        EnumC40022Iym enumC40022Iym = EnumC40022Iym.A04;
        C41921Jrm c41921JrmA0A = AbstractC42040JuP.A0A(i142, enumC40022Iym, c28u, anonymousClass277);
        EnumC41571rt enumC41571rt = EnumC41571rt.A20;
        AbstractC42040JuP.A0L(enumC41571rt, i142, c41921JrmA0A, enumC49722Gy);
        i142.A0n("nux_description");
        AbstractC42040JuP.A0B(callerContext, i142, c26uA01);
        if (strA0P != null) {
            I14 i143 = new I14(c41681s6);
            i143.A06 = strA0P;
            AbstractC42040JuP.A0L(enumC41571rt, i143, AbstractC42040JuP.A0A(i143, enumC40022Iym, c28u, anonymousClass277), enumC49722Gy);
            AbstractC42040JuP.A0B(callerContext, i143, c26uA01);
        }
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2R(c26uA01.A00);
        C26u c26uA04 = AbstractC36441HSw.A04(c41681s6, c22826AsKA05);
        I0O i0o = new I0O(c41681s6);
        i0o.A0t(c41681s6.A0P(2132021644));
        i0o.A0n(AbstractC165597oP.A00(662));
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        i0o.A06 = c41681s6.A0B(IU3.class, "DialtoneManualSwitcherNuxRedesignComponent");
        i0o.A0i(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        AbstractC42040JuP.A0B(callerContext, i0o, c26uA04);
        AbstractC36440HSv.A14(c26uA04, c41681s6);
        return c26uA04.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), this.A01};
    }
}
