package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.zero.cms.ZeroCmsUtil;

/* loaded from: classes8.dex */
public final class IU5 extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("AutoFlexNewResExpirationDialogComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44144Kro A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    public IU5() {
        super("AutoFlexNewResExpirationDialogComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 826983461) {
            DialogC39083Ifu dialogC39083Ifu = (DialogC39083Ifu) ((IU5) c89744Gn.A00.A01).A01;
            C49322Nm4 c49322Nm4 = (C49322Nm4) dialogC39083Ifu.A02.get();
            FbUserSession fbUserSession = dialogC39083Ifu.A00;
            KJX kjxA01 = KJX.A01(dialogC39083Ifu, 41);
            Bundle bundleA0G = C18N.A0G();
            String strA00 = C18M.A00(447);
            C1E6.A0C(c49322Nm4.A02, kjxA01, C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C49322Nm4.class), (BlueServiceOperationFactory) c49322Nm4.A01.get(), strA00, -1967478664), true));
            dialogC39083Ifu.dismiss();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0P;
        String str;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        C36881iW c36881iW = (C36881iW) AbstractC272018e.A05(65997);
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) C272118f.A01(49602);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String strA0B = c36881iW.A0B(C1O2.DIALTONE);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C53E c53eA06 = C53C.A06(c41681s6);
        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0P());
        C28u c28u = C28u.FLEX_START;
        c53eA06.A1o(c28u);
        CallerContext callerContext = A03;
        c53eA06.A2T(callerContext);
        AbstractC22354AkF.A1G(c53eA06, strA0B);
        c53eA06.A1t(AnonymousClass277.LEFT, 24.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c53eA06.A1t(anonymousClass277, 24.0f);
        c53eA06.A0D();
        anonymousClass273A01.A2P(c53eA06.A00);
        anonymousClass273A01.A0a(70.0f);
        c26uA01.A2O(anonymousClass273A01);
        String strA04 = zeroCmsUtil.A04(fbUserSession, "new_res_expiration_notice_title", c41681s6.A0P(2132029103));
        I14 i14 = new I14(c41681s6);
        if (strA04 == null) {
            ((AbstractC42040JuP) i14).A00 = true;
        }
        i14.A06 = strA04;
        i14.A04 = EnumC40022Iym.A0I;
        i14.A0o(true);
        i14.A89(c28u);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        i14.A0s(anonymousClass2772, 24.0f);
        i14.A0s(anonymousClass277, 16.0f);
        AbstractC42040JuP.A0B(callerContext, i14, c26uA01);
        if (z) {
            strA0P = c41681s6.A0P(2132029102);
            str = "new_res_expiration_notice_description";
        } else {
            strA0P = c41681s6.A0P(2132018925);
            str = "interstitial_zero_balance_description";
        }
        String strA042 = zeroCmsUtil.A04(fbUserSession, str, strA0P);
        I14 i142 = new I14(c41681s6);
        if (strA042 == null) {
            ((AbstractC42040JuP) i142).A00 = true;
        }
        i142.A06 = strA042;
        i142.A04 = EnumC40022Iym.A0J;
        i142.A0o(true);
        i142.A0s(anonymousClass2772, 24.0f);
        i142.A0s(anonymousClass277, 10.0f);
        AbstractC42040JuP.A0B(callerContext, i142, c26uA01);
        String strA0P2 = z ? c41681s6.A0P(2132018933) : zeroCmsUtil.A04(fbUserSession, "autoflex_new_res_expiration_zb_button", c41681s6.A0P(2132018894));
        I0O i0o = new I0O(c41681s6);
        i0o.A89(C28u.FLEX_END);
        AbstractC42040JuP.A0G(i0o, c41681s6, IU5.class, "AutoFlexNewResExpirationDialogComponent", 826983461);
        i0o.A0e(AnonymousClass277.VERTICAL, 8.0f);
        i0o.A0e(AnonymousClass277.RIGHT, 12.0f);
        i0o.A0t(strA0P2);
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        ((I1C) i0o).A02 = EnumC39935IxI.A03;
        AbstractC42040JuP.A0B(CallerContext.A08, i0o, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), this.A01};
    }
}
