package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes8.dex */
public final class IS6 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC40011Iya A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public IS6() {
        super("AppointmentDetailHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A04;
        EnumC40011Iya enumC40011Iya = this.A00;
        List list = this.A02;
        boolean z2 = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A1r(AnonymousClass277.HORIZONTAL);
        if (z && enumC40011Iya != null) {
            int iOrdinal = enumC40011Iya.ordinal();
            switch (iOrdinal) {
                case 1:
                case 3:
                    i = 2132018655;
                    break;
                case 2:
                    i = 2132018652;
                    break;
                case 5:
                    i = 2132018670;
                    break;
                case 6:
                case 8:
                case 9:
                    i = 2132018700;
                    if (!z2) {
                        i = 2132029933;
                        break;
                    }
                    break;
                case 7:
                    i = 2132018671;
                    break;
            }
            C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0478);
            c2imA05.A1r(AnonymousClass277.TOP);
            c2imA05.A2r(i);
            int i2 = -1;
            switch (iOrdinal) {
                case 1:
                case 3:
                    i2 = C01872._name_removed__res_0x7f180302;
                    break;
                case 2:
                    i2 = C01872._name_removed__res_0x7f180330;
                    break;
                case 4:
                    break;
                case 5:
                    i2 = C01872._name_removed__res_0x7f180027;
                    break;
                case 6:
                default:
                    i2 = C01872._name_removed__res_0x7f18035f;
                    break;
                case 7:
                    i2 = C01872._name_removed__res_0x7f180028;
                    break;
            }
            c2imA05.A2q(i2);
            c26uA00.A2P(c2imA05.A2N());
        }
        if (list != null && !list.isEmpty()) {
            IIG iigA05 = IVB.A05(c41681s6);
            IVB ivb = iigA05.A01;
            ivb.A00 = fbUserSession;
            BitSet bitSet = iigA05.A02;
            bitSet.set(0);
            ivb.A01 = list;
            bitSet.set(zA0Q ? 1 : 0);
            ivb.A02 = zA0Q;
            iigA05.A1N(2132344837);
            AbstractC88894Cm.A00(iigA05.A02, iigA05.A03);
            iigA05.A0D();
            c26uA00.A2P(iigA05.A01);
        }
        C1GB c1gbA2N = c26uA00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A01, Boolean.valueOf(this.A03), this.A02, Boolean.valueOf(this.A04)};
    }
}
