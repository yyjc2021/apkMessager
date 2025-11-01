package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.confirmation.SubscriptionConfirmationViewParam;
import com.facebook.payments.confirmation.SubscriptionInfoConfirmationRowView;

/* loaded from: classes8.dex */
public final class IUL extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0C("SubscriptionInfoConfirmationComponentSpec", "PaymentConfirmation");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public SubscriptionConfirmationViewParam A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOE A02;

    public IUL() {
        super("SubscriptionInfoConfirmationComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1507371315) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        SubscriptionInfoConfirmationRowView subscriptionInfoConfirmationRowView = ((IUL) c89744Gn.A00.A01).A02.A00;
        HQV hqv = subscriptionInfoConfirmationRowView.A02;
        Context context = subscriptionInfoConfirmationRowView.getContext();
        AbstractC10200Or.A09(context, hqv.Au8(context, C33651cP.A11));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        C1GB c1gbA2N2;
        SubscriptionConfirmationViewParam subscriptionConfirmationViewParam = this.A01;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C38388IJl c38388IJlA05 = IVM.A05(c41681s6);
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A19(36);
        c53eA06.A1J(36);
        AbstractC22354AkF.A1G(c53eA06, subscriptionConfirmationViewParam.A03);
        c53eA06.A2T(A03);
        c38388IJlA05.A00.A04 = c53eA06.A2N();
        c38388IJlA05.A00.A02 = AbstractC22352AkD.A01(c38388IJlA05, 36.0f);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        c2imA05.A1t(anonymousClass277, 12.0f);
        c2imA05.A34(subscriptionConfirmationViewParam.A06);
        c2imA05.A2t(C01882._name_removed__res_0x7f190017);
        c2imA05.A2u(1);
        c2imA05.A2p(R.attr._name_removed__res_0x7f040526);
        c38388IJlA05.A2R(c2imA05.A2N());
        Lf3 lf3 = subscriptionConfirmationViewParam.A01;
        if (lf3 != null) {
            C38392IJp c38392IJpA06 = C38688IVd.A06(c41681s6, C01942._name_removed__res_0x7f1f0406);
            c38392IJpA06.A1t(anonymousClass277, 12.0f);
            c38392IJpA06.A2O(lf3);
            c38392IJpA06.A01.A07 = ((AbstractC88894Cm) c38392IJpA06).A02.A08(R.attr._name_removed__res_0x7f040526, 0);
            c1gbA2N = C38392IJp.A06(c38392IJpA06);
        } else {
            C2IM c2imA052 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0406);
            c2imA052.A36(false);
            c2imA052.A1t(anonymousClass277, 12.0f);
            c2imA052.A34(subscriptionConfirmationViewParam.A05);
            c2imA052.A2p(R.attr._name_removed__res_0x7f040526);
            c1gbA2N = c2imA052.A2N();
        }
        c38388IJlA05.A2R(c1gbA2N);
        c38388IJlA05.A2P(4.0f);
        c38388IJlA05.A0D();
        c26uA01.A2P(c38388IJlA05.A00);
        C2IM c2imA053 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0412);
        c2imA053.A0y(12.0f);
        c2imA053.A34(subscriptionConfirmationViewParam.A04);
        c2imA053.A2p(R.attr._name_removed__res_0x7f0404e9);
        c26uA01.A2P(c2imA053.A2N());
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0y(12.0f);
        Lf3 lf32 = subscriptionConfirmationViewParam.A00;
        if (lf32 != null) {
            C38392IJp c38392IJpA062 = C38688IVd.A06(c41681s6, 0);
            C38688IVd c38688IVd = c38392IJpA062.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) c38392IJpA062).A02;
            c38688IVd.A0B = c41731sB.A05(C01882._name_removed__res_0x7f190030);
            c38392IJpA062.A01.A09 = c41731sB.A05(C01882._name_removed__res_0x7f190030);
            c38392IJpA062.A2O(lf32);
            c38392IJpA062.A01.A08 = c41731sB.A08(R.attr._name_removed__res_0x7f04053e, 0);
            c38392IJpA062.A01.A07 = c41731sB.A08(R.attr._name_removed__res_0x7f0404e5, 0);
            c38392IJpA062.A0K();
            c1gbA2N2 = C38392IJp.A06(c38392IJpA062);
        } else {
            C2IM c2imA054 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f041c);
            c2imA054.A34(subscriptionConfirmationViewParam.A02);
            c2imA054.A2p(R.attr._name_removed__res_0x7f0404e5);
            c2imA054.A0K();
            c1gbA2N2 = c2imA054.A2N();
        }
        anonymousClass273A01.A2P(c1gbA2N2);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(C01892.fb_ic_chevron_right_outline_16);
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1A;
        C41611rx c41611rx = C41601rw.A02;
        c2ggA05.A2P(c41611rx.A03(context, enumC41571rt));
        anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        AbstractC22354AkF.A1H(anonymousClass273A01, c41681s6, IUL.class, "SubscriptionInfoConfirmationComponent", -1507371315);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        c26uA01.A1t(AnonymousClass277.ALL, 16.0f);
        c26uA01.A15(c41611rx.A00(context));
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }
}
