package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* loaded from: classes8.dex */
public final class IUN extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("PaymentInvoiceBannerComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOC A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40349JAs A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public IUN() {
        super("PaymentInvoiceBannerWithProgressBarComponent");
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
        C1GB c1gbA0P;
        C1GB c1gbA0P2;
        C2IM c2imA0h;
        C58462jc c58462jc = this.A00;
        C40349JAs c40349JAs = this.A02;
        JOC joc = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A04;
        AbstractC272018e.A05(114852);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        IIP iipA05 = IVN.A05(c41681s6);
        BitSet bitSet = iipA05.A02;
        bitSet.set(0);
        IVN ivn = iipA05.A01;
        AbstractC36441HSw.A0c(c58462jc, joc, ivn, bitSet, false);
        ivn.A04 = z2;
        bitSet.set(5);
        ivn.A03 = false;
        bitSet.set(4);
        c26uA01.A2O(iipA05);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        BZ8 bz8A05 = C25471Bx9.A05(c41681s6);
        bz8A05.A2Q(c40349JAs.A00);
        String strA00 = c40349JAs.A00();
        boolean zEquals = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA00);
        Context context = c41681s6.A0C;
        bz8A05.A00.A06 = new int[]{!zEquals ? AbstractC33465Fq4.A00(context, strA00) : context.getColor(C01872._name_removed__res_0x7f180031)};
        bz8A05.A00.A02 = context.getColor(C01872._name_removed__res_0x7f180362);
        bz8A05.A0J();
        String str = c40349JAs.A06;
        if (str != null) {
            C53E c53eA06 = C53C.A06(c41681s6);
            AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0Q());
            AbstractC22354AkF.A1G(c53eA06, str);
            c53eA06.A2T(A05);
            AbstractC22356AkH.A1C(c53eA06);
            c53eA06.A0w(-12.0f);
            c53eA06.A0s(-6.0f);
            c53eA06.A0D();
            c1gbA0P = c53eA06.A00;
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        bz8A05.A00.A03 = AbstractC165627oS.A0U(c1gbA0P);
        bz8A05.A0G();
        bz8A05.A00.A05 = true;
        anonymousClass273A01.A2O(bz8A05);
        String str2 = c40349JAs.A04;
        if (str2 != null) {
            C2IM c2imA0h2 = AbstractC165607oQ.A0h(c41681s6, str2, 0);
            c2imA0h2.A2t(C01882._name_removed__res_0x7f19001d);
            c2imA0h2.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f190004);
            c1gbA0P2 = c2imA0h2.A2N();
        } else {
            c1gbA0P2 = AbstractC22352AkD.A0P();
        }
        anonymousClass273A01.A2P(c1gbA0P2);
        anonymousClass273A01.A2V();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        anonymousClass273A01.A1z(anonymousClass277, C01882._name_removed__res_0x7f190004);
        c26uA012.A2O(anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(c40349JAs.A03);
        c2imA05.A2t(C01882._name_removed__res_0x7f190017);
        anonymousClass273A012.A2O(c2imA05);
        C2IM c2imA052 = C2IK.A05(c41681s6, 0);
        c2imA052.A34(c40349JAs.A02);
        c2imA052.A2t(C01882._name_removed__res_0x7f190017);
        c2imA052.A2u(1);
        anonymousClass273A012.A2O(c2imA052);
        C2IM c2imA053 = C2IK.A05(c41681s6, 0);
        c2imA053.A34(c40349JAs.A07);
        c2imA053.A2t(C01882._name_removed__res_0x7f190017);
        anonymousClass273A012.A2O(c2imA053);
        anonymousClass273A012.A2S(EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A012.A0T();
        AbstractC165607oQ.A1K(c26uA012, anonymousClass273A012);
        String str3 = c40349JAs.A05;
        if (str3 != null) {
            c2imA0h = AbstractC165607oQ.A0h(c41681s6, str3, 0);
            c2imA0h.A2t(C01882._name_removed__res_0x7f190017);
            c2imA0h.A2o(C41962JsX.A00(context.getApplicationContext()));
            c2imA0h.A0G();
        } else {
            c2imA0h = null;
        }
        c26uA012.A2O(c2imA0h);
        c26uA012.A1P(C01882._name_removed__res_0x7f190004);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        IIO iioA05 = IUH.A05(c41681s6);
        BitSet bitSet2 = iioA05.A02;
        bitSet2.set(0);
        iioA05.A01.A00 = c58462jc;
        bitSet2.set(1);
        AbstractC88894Cm.A00(bitSet2, iioA05.A03);
        iioA05.A0D();
        c26uA01.A2P(iioA05.A01);
        String strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 2036780306);
        c26uA01.A15(!"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v) ? AbstractC33465Fq4.A00(context, strA0v) : context.getColor(C01872._name_removed__res_0x7f180361));
        c26uA01.A1P(C01882._name_removed__res_0x7f190004);
        AbstractC22354AkF.A1H(c26uA01, c41681s6, IUN.class, "PaymentInvoiceBannerWithProgressBarComponent", -1255971908);
        if (z) {
            AbstractC36441HSw.A0d(new C1287564u(c41681s6), c26uA01, anonymousClass277);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A01, this.A02, Boolean.valueOf(this.A03), Boolean.valueOf(this.A04)};
    }
}
