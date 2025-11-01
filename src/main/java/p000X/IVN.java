package p000X;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVN extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("PaymentInvoiceBannerComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOC A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public IVN() {
        super("PaymentInvoiceBannerComponent");
    }

    public static IIP A05(C41681s6 c41681s6) {
        IVN ivn = new IVN();
        IIP iip = new IIP(ivn, c41681s6, 0, 0);
        iip.A03 = new String[]{"fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "withBorderSeparator", "withButtons", "withCloseButton"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        iip.A02 = bitSetA1D;
        iip.A01 = ivn;
        iip.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iip;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != -40421984 && i == 1046174140) {
            ((IVN) c89744Gn.A00.A01).A01.A00.A00.removeAllViews();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53C c53c;
        AnonymousClass271 anonymousClass271A0S;
        AnonymousClass271 anonymousClass271;
        C58462jc c58462jc = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        AbstractC272018e.A05(114852);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 2036780306);
        c26uA01.A15(!"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v) ? AbstractC33465Fq4.A00(c41681s6.A0C, strA0v) : -1);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        String strA0t = c58462jc.A0t(-877823861);
        if (strA0t == null) {
            c53c = null;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0Q());
            AbstractC22354AkF.A1G(c53eA06, strA0t);
            c53eA06.A2T(A05);
            c53eA06.A1K(C01882._name_removed__res_0x7f19003c);
            c53eA06.A0D();
            c53c = c53eA06.A00;
        }
        anonymousClass273A012.A2P(c53c);
        KA9 ka9 = new KA9(c41681s6);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        I2N i2n = (I2N) c58462jc.A0L(281035123, I2N.class, -516810980);
        if (i2n != null) {
            C38392IJp c38392IJpA06 = C38688IVd.A06(c41681s6, 0);
            c38392IJpA06.A2O(i2n);
            C38688IVd c38688IVd = c38392IJpA06.A01;
            c38688IVd.A0H = ka9;
            c38688IVd.A0B = ((AbstractC88894Cm) c38392IJpA06).A02.A05(C01882._name_removed__res_0x7f1900c6);
            int iA00 = C41962JsX.A00(c41681s6.A0C.getApplicationContext());
            C38688IVd c38688IVd2 = c38392IJpA06.A01;
            c38688IVd2.A08 = iA00;
            c38688IVd2.A0A = 0;
            c38392IJpA06.A01.A0D = Typeface.create((String) null, 1);
            c26uA012.A2O(c38392IJpA06);
        }
        I2N i2n2 = (I2N) c58462jc.A0L(-324052173, I2N.class, -516810980);
        if (i2n2 != null) {
            C38392IJp c38392IJpA062 = C38688IVd.A06(c41681s6, 0);
            c38392IJpA062.A2O(i2n2);
            C38688IVd c38688IVd3 = c38392IJpA062.A01;
            c38688IVd3.A0H = ka9;
            C41731sB c41731sB = ((AbstractC88894Cm) c38392IJpA062).A02;
            c38688IVd3.A07 = c41731sB.A03(C01872._name_removed__res_0x7f180348);
            c38392IJpA062.A01.A0B = c41731sB.A05(C01882._name_removed__res_0x7f190017);
            int iA002 = C41962JsX.A00(c41681s6.A0C.getApplicationContext());
            C38688IVd c38688IVd4 = c38392IJpA062.A01;
            c38688IVd4.A08 = iA002;
            c38688IVd4.A0A = 0;
            c38688IVd4.A01 = 5;
            c38688IVd4.A0F = TextUtils.TruncateAt.END;
            c26uA012.A2O(c38392IJpA062);
        }
        c26uA012.A2S(EnumC49622Gn.SPACE_AROUND);
        c26uA012.A21(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190079);
        anonymousClass273A012.A2P(c26uA012.A00);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        anonymousClass273A012.A21(anonymousClass277, C01882._name_removed__res_0x7f19000d);
        anonymousClass273A01.A2P(anonymousClass273A012.A00);
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 176286925, -1586336358);
        if (ht4A0J == null) {
            anonymousClass271A0S = null;
        } else {
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            C94094an c94094anA05 = C94084am.A05(c41681s6);
            String strA0q = ht4A0J.A0q();
            c94094anA05.A00.A0G = strA0q;
            c94094anA05.A2L(strA0q);
            c94094anA05.A00.A00 = c94094anA05.A02.A03(C01872._name_removed__res_0x7f180346);
            c94094anA05.A2Q(C01882._name_removed__res_0x7f1900c6);
            c94094anA05.A1a(c41681s6.A0G(IVN.class, "PaymentInvoiceBannerComponent", new Object[]{ht4A0J}, -40421984));
            c94094anA05.A21(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f190079);
            c94094anA05.A0D();
            anonymousClass271A0S = AbstractC22352AkD.A0S(c94094anA05.A00, anonymousClass273A013);
        }
        anonymousClass273A01.A2P(anonymousClass271A0S);
        if (z2) {
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(C01892.fb_ic_cross_outline_24);
            c2ggA05.A1K(C01882._name_removed__res_0x7f190009);
            c2ggA05.A1A(C01882._name_removed__res_0x7f190009);
            c2ggA05.A2Q(R.attr._name_removed__res_0x7f0404dc);
            c2ggA05.A17(2132021596);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, IVN.class, "PaymentInvoiceBannerComponent", 1046174140);
            anonymousClass273A014.A2O(c2ggA05);
            anonymousClass273A014.A2Q(C28u.FLEX_START);
            anonymousClass273A014.A1r(AnonymousClass277.END);
            anonymousClass271 = anonymousClass273A014.A00;
        } else {
            anonymousClass271 = null;
        }
        anonymousClass273A01.A2P(anonymousClass271);
        anonymousClass273A01.A1O(C01882._name_removed__res_0x7f190004);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        c26uA01.A2O(anonymousClass273A01);
        if (z3) {
            IIO iioA05 = IUH.A05(c41681s6);
            BitSet bitSet = iioA05.A02;
            bitSet.set(0);
            iioA05.A01.A00 = c58462jc;
            bitSet.set(1);
            iioA05.A21(anonymousClass277, C01882._name_removed__res_0x7f190004);
            iioA05.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f190004);
            AbstractC88894Cm.A00(iioA05.A02, iioA05.A03);
            iioA05.A0D();
            c26uA01.A2P(iioA05.A01);
        }
        if (z) {
            AbstractC36441HSw.A0d(AbstractC22356AkH.A0K(c41681s6, 0), c26uA01, AnonymousClass277.BOTTOM);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A01, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04)};
    }
}
