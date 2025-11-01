package p000X;

import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public final class IVF extends AbstractC63432tz {
    public static final EnumC49622Gn A05 = EnumC49622Gn.FLEX_START;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49622Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public IVF() {
        super("FrownCloudErrorComponent");
        this.A00 = 8;
        this.A02 = A05;
        this.A01 = C01942._name_removed__res_0x7f1f046b;
    }

    public static C38380IJd A05(C41681s6 c41681s6) {
        IVF ivf = new IVF();
        C38380IJd c38380IJd = new C38380IJd(ivf, c41681s6, 0, 0);
        c38380IJd.A03 = new String[]{"errorMessage"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38380IJd.A02 = bitSetA1D;
        c38380IJd.A01 = ivf;
        c38380IJd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38380IJd;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 881081412356415L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C195059Ic c195059IcA05;
        String str = this.A03;
        int i = this.A00;
        int i2 = this.A01;
        EnumC49622Gn enumC49622Gn = this.A02;
        boolean z = this.A04;
        C18O.A1N(c41681s6, 0, enumC49622Gn);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2S(enumC49622Gn);
        c26uA00.A2U();
        c26uA00.A1Q(c41681s6.A0C.getDrawable(C01903.generic_pressed_state_background));
        c26uA00.A11(i);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER);
        c49312FhA05.A2R(C01892.frowncloud);
        c49312FhA05.A0r(4.0f);
        c26uA00.A2O(c49312FhA05);
        C2IM c2imA05 = C2IK.A05(c41681s6, i2);
        c2imA05.A36(false);
        c2imA05.A2W();
        c2imA05.A34(str);
        c2imA05.A0r(4.0f);
        c26uA00.A2O(c2imA05);
        if (z) {
            c195059IcA05 = null;
        } else {
            c195059IcA05 = C197029Pv.A05(c41681s6, 0);
            C2IM c2imA052 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f047b);
            c2imA052.A36(false);
            c2imA052.A2r(2132023220);
            c195059IcA05.A00.A02 = c2imA052.A2N();
            c195059IcA05.A02.set(0);
            C197029Pv c197029Pv = c195059IcA05.A00;
            C41731sB c41731sB = ((AbstractC88894Cm) c195059IcA05).A02;
            c197029Pv.A01 = c41731sB.A00.getDrawable(C01892.loading_retry_icon);
            c195059IcA05.A00.A00 = c41731sB.A01(4.0f);
        }
        c26uA00.A2O(c195059IcA05);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, Integer.valueOf(this.A00), Boolean.valueOf(this.A04), this.A03, this.A02, Integer.valueOf(this.A01)};
    }
}
