package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class IVY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOC A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public J82 A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public IVY() {
        super("PaymentInvoiceBannerWithCountdownComponent");
    }

    public static String A05(int i) {
        int iA06 = i - ((int) AnonymousClass001.A06());
        if (iA06 <= 0) {
            return "00:00:00:00";
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long j = iA06;
        long days = timeUnit.toDays(j);
        long seconds = (int) (j - TimeUnit.DAYS.toSeconds(days));
        long hours = timeUnit.toHours(seconds);
        return AbstractC10760Rg.A15(A06(days), ":", A06(hours), ":", A06(timeUnit.toMinutes((int) (seconds - TimeUnit.HOURS.toSeconds(hours)))), ":", A06((int) (r8 - TimeUnit.MINUTES.toSeconds(r2))));
    }

    public static String A06(long j) {
        String string = Long.toString(j);
        return 2 - string.length() == 1 ? AbstractC10760Rg.A0Z(ConstantsKt.CAMERA_ID_FRONT, string) : string;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1932591986:
                C38729IWs c38729IWs = (C38729IWs) AbstractC165617oR.A0K(c89744Gn.A00.A00);
                c38729IWs.A01.A01(c38729IWs.A00);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1803022739:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                IVY ivy = (IVY) c4aq;
                C38729IWs c38729IWs2 = (C38729IWs) AbstractC165617oR.A0K(c41681s6);
                J82 j82 = ivy.A02;
                JOC joc = ivy.A01;
                C41677Jlc c41677Jlc = c38729IWs2.A01;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22352AkD.A0U(new Object[]{c41681s6, c41677Jlc, j82, joc}, 1), "updateState:PaymentInvoiceBannerWithCountdownComponent.onRegisterListener");
                    return null;
                }
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C38729IWs c38729IWs = (C38729IWs) AbstractC165617oR.A0K(c41681s6);
        C58462jc c58462jc = this.A00;
        JOC joc = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A04;
        String str = c38729IWs.A02;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        IIP iipA05 = IVN.A05(c41681s6);
        BitSet bitSet = iipA05.A02;
        bitSet.set(0);
        IVN ivn = iipA05.A01;
        AbstractC36441HSw.A0c(c58462jc, joc, ivn, bitSet, false);
        ivn.A03 = false;
        bitSet.set(4);
        ivn.A04 = z2;
        bitSet.set(5);
        c26uA01.A2O(iipA05);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, str, 0);
        c2imA0h.A2i(24.0f);
        c26uA012.A2O(c2imA0h);
        c26uA012.A10(70.0f);
        c26uA012.A1O(C01882._name_removed__res_0x7f190004);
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
        c26uA01.A15(!"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v) ? AbstractC33465Fq4.A00(c41681s6.A0C, strA0v) : -1);
        c26uA01.A1P(C01882._name_removed__res_0x7f190004);
        AbstractC22354AkF.A1H(c26uA01, c41681s6, IUN.class, "PaymentInvoiceBannerWithProgressBarComponent", -1255971908);
        c26uA01.A1l(c41681s6.A0C(IVY.class, "PaymentInvoiceBannerWithCountdownComponent"));
        if (z) {
            AbstractC36441HSw.A0d(new C1287564u(c41681s6), c26uA01, AnonymousClass277.BOTTOM);
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38729IWs();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38729IWs c38729IWs = (C38729IWs) abstractC64162vT;
        J82 j82 = this.A02;
        Object objA05 = AbstractC272018e.A05(115070);
        String strA05 = A05(j82.A00);
        if (strA05 != null) {
            c38729IWs.A02 = strA05;
        }
        if (objA05 != null) {
            c38729IWs.A01 = (C41677Jlc) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, null, this.A00, this.A01, Boolean.valueOf(this.A03), Boolean.valueOf(this.A04)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
