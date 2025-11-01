package p000X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;

/* loaded from: classes8.dex */
public final class IUI extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0C("PaymentInvoiceBmsIncentiveBannerComponentSpec", "payment_banner");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOC A01;

    public IUI() {
        super("PaymentInvoiceBmsIncentiveBannerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1255971908 && i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        SpannableString spannableStringA0d;
        C58462jc c58462jc = this.A00;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C53E c53eA06 = C53C.A06(c41681s6);
        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0Q());
        AbstractC22354AkF.A1G(c53eA06, c58462jc.A0t(-877823861));
        c53eA06.A2T(A02);
        c53eA06.A1A(C01882._name_removed__res_0x7f19002a);
        c53eA06.A0G();
        c53eA06.A0D();
        anonymousClass273A012.A2P(c53eA06.A00);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f03f9);
        c2imA05.A36(false);
        c2imA05.A34(c58462jc.A0q());
        c2imA05.A0F();
        c26uA01.A2O(c2imA05);
        C2IM c2imA052 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0406);
        c2imA052.A36(false);
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 176286925, -1586336358);
        if (ht4A0J == null) {
            spannableStringA0d = AbstractC36435HSq.A0d(c58462jc.A0i());
        } else {
            String strA0i = c58462jc.A0i();
            String strA0q = ht4A0J.A0q();
            spannableStringA0d = AbstractC36435HSq.A0d(AbstractC10760Rg.A0k(strA0i, " ", strA0q));
            int length = strA0i.length();
            spannableStringA0d.setSpan(new ForegroundColorSpan(c41681s6.A0C.getColor(C01872._name_removed__res_0x7f180067)), length, strA0q.length() + length + 1, 0);
        }
        c2imA052.A34(spannableStringA0d);
        c2imA052.A1O(C01882._name_removed__res_0x7f19001f);
        c2imA052.A0F();
        c26uA01.A2O(c2imA052);
        c26uA01.A2Q(C28u.SPACE_BETWEEN);
        c26uA01.A1O(C01882._name_removed__res_0x7f19000d);
        c26uA01.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19000a);
        anonymousClass273A01.A2P(AbstractC22352AkD.A0S(c26uA01.A00, anonymousClass273A012));
        anonymousClass273A01.A16(C01872._name_removed__res_0x7f1801a0);
        anonymousClass273A01.A1P(C01882._name_removed__res_0x7f190004);
        AbstractC22354AkF.A1H(anonymousClass273A01, c41681s6, IUI.class, "PaymentInvoiceBmsIncentiveBannerComponent", -1255971908);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A01.A1o(C28u.STRETCH);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
