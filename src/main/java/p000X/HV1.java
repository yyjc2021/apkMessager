package p000X;

import android.text.Editable;
import android.util.DisplayMetrics;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes8.dex */
public final class HV1 implements InterfaceC89164Ds {

    /* renamed from: $t */
    public final int f2125$t;
    public final Object A00;

    @NeverInline
    public HV1(Object obj, int i) {
        this.f2125$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC89164Ds
    public final List ALt(JTX jtx) {
        Object c39430Iou;
        Object c39430Iou2;
        switch (this.f2125$t) {
            case 0:
                C24750yX.A0G(jtx, 0);
                int iA00 = AbstractC41309JfZ.A00(jtx.A02, jtx.A01, jtx.A00);
                C54212bL c54212bL = (C54212bL) this.A00;
                C127105yr c127105yr = c54212bL.A03;
                if (c127105yr == null || !c127105yr.A03) {
                    Integer num = iA00 == 0 ? C0RG.A00 : C0RG.A01;
                    Integer num2 = jtx.A03;
                    int iIntValue = num2 != null ? num2.intValue() : c54212bL.A01;
                    DisplayMetrics displayMetricsA08 = C18O.A08(c54212bL.A02);
                    C24750yX.A0C(displayMetricsA08);
                    c39430Iou = new C39430Iou(displayMetricsA08, null, num, iA00, iIntValue);
                } else {
                    Integer num3 = iA00 != 0 ? iA00 != 1 ? C0RG.A0N : C0RG.A0C : C0RG.A00;
                    int i = c127105yr.A00;
                    Integer num4 = jtx.A03;
                    int iIntValue2 = num4 != null ? num4.intValue() : c54212bL.A01;
                    DisplayMetrics displayMetricsA082 = C18O.A08(c54212bL.A02);
                    C24750yX.A0C(displayMetricsA082);
                    c39430Iou = new C39429Iot(displayMetricsA082, null, num3, iA00, i, iIntValue2, 0, c54212bL.A0M);
                }
                return C24750yX.A07(c39430Iou);
            case 1:
                C24750yX.A0G(jtx, 0);
                return C09O.A03(C09O.A0A(new C187118rD(this.A00, 11), AbstractC22352AkD.A0y("\\((.*?)\\)").A05(jtx.A02.toString())));
            case 2:
                C24750yX.A0G(jtx, 0);
                Editable editable = jtx.A02;
                int i2 = jtx.A01;
                int i3 = jtx.A00;
                int iA002 = AbstractC41309JfZ.A00(editable, i2, i3);
                Integer num5 = jtx.A03;
                int iIntValue3 = num5 != null ? num5.intValue() : ((C54212bL) this.A00).A01;
                C54212bL c54212bL2 = (C54212bL) this.A00;
                DisplayMetrics displayMetricsA083 = C18O.A08(c54212bL2.A02);
                C24750yX.A0C(displayMetricsA083);
                C127105yr c127105yr2 = c54212bL2.A03;
                return C24750yX.A07(new C39428Ios(editable, displayMetricsA083, iA002, i2, i3, iIntValue3, c127105yr2.A00, 0, c127105yr2.A02, c54212bL2.A0M));
            case 3:
                C24750yX.A0G(jtx, 0);
                Editable editable2 = jtx.A02;
                int i4 = jtx.A01;
                int i5 = jtx.A00;
                Integer num6 = jtx.A03;
                int iIntValue4 = num6 != null ? num6.intValue() : ((C54212bL) this.A00).A01;
                DisplayMetrics displayMetricsA084 = C18O.A08(((C54212bL) this.A00).A02);
                C24750yX.A0C(displayMetricsA084);
                return C24750yX.A07(new C39431Iov(editable2, displayMetricsA084, 0, i4, i5, iIntValue4));
            case 4:
                C24750yX.A0G(jtx, 0);
                return C24750yX.A07(new C1932099p(null, null, C54212bL.A00(AbstractC22356AkH.A0u(jtx.A02, jtx.A01, jtx.A00)), true, false));
            case 5:
                C24750yX.A0G(jtx, 0);
                int iA003 = AbstractC41309JfZ.A00(jtx.A02, jtx.A01, jtx.A00);
                C41957JsS c41957JsS = (C41957JsS) this.A00;
                C40350JAt c40350JAt = c41957JsS.A02;
                JX6 jx6 = null;
                if (c40350JAt == null || !c40350JAt.A09) {
                    Integer num7 = iA003 == 0 ? C0RG.A00 : C0RG.A01;
                    Integer num8 = jtx.A03;
                    int iIntValue5 = num8 != null ? num8.intValue() : c41957JsS.A00;
                    DisplayMetrics displayMetricsA085 = C18O.A08(c41957JsS.A01);
                    C24750yX.A0C(displayMetricsA085);
                    if (c40350JAt != null && c40350JAt.A06) {
                        Float f = c40350JAt.A04;
                        Float f2 = c40350JAt.A05;
                        jx6 = (f == null || f2 == null) ? new JX6(c40350JAt.A00, 0.18f, 0.3f) : new JX6(c40350JAt.A00, f.floatValue(), f2.floatValue());
                    }
                    c39430Iou2 = new C39430Iou(displayMetricsA085, jx6, num7, iA003, iIntValue5);
                } else {
                    Integer num9 = iA003 != 0 ? iA003 != 1 ? C0RG.A0N : C0RG.A0C : C0RG.A00;
                    int i6 = c40350JAt.A02;
                    Integer num10 = jtx.A03;
                    int iIntValue6 = num10 != null ? num10.intValue() : c41957JsS.A00;
                    DisplayMetrics displayMetricsA086 = C18O.A08(c41957JsS.A01);
                    C24750yX.A0C(displayMetricsA086);
                    boolean z = c41957JsS.A0L;
                    int i7 = c40350JAt.A01;
                    if (c40350JAt.A06) {
                        Float f3 = c40350JAt.A04;
                        Float f4 = c40350JAt.A05;
                        jx6 = (f3 == null || f4 == null) ? new JX6(c40350JAt.A00, 0.18f, 0.3f) : new JX6(c40350JAt.A00, f3.floatValue(), f4.floatValue());
                    }
                    c39430Iou2 = new C39429Iot(displayMetricsA086, jx6, num9, iA003, i6, iIntValue6, i7, z);
                }
                return C24750yX.A07(c39430Iou2);
            case 6:
                C24750yX.A0G(jtx, 0);
                return C09O.A03(C09O.A0A(C43991Kom.A01(this.A00, 6), AbstractC22352AkD.A0y("\\((.*?)\\)").A05(jtx.A02.toString())));
            case 7:
                C24750yX.A0G(jtx, 0);
                Editable editable3 = jtx.A02;
                int i8 = jtx.A01;
                int i9 = jtx.A00;
                int iA004 = AbstractC41309JfZ.A00(editable3, i8, i9);
                Integer num11 = jtx.A03;
                int iIntValue7 = num11 != null ? num11.intValue() : ((C41957JsS) this.A00).A00;
                C41957JsS c41957JsS2 = (C41957JsS) this.A00;
                DisplayMetrics displayMetricsA087 = C18O.A08(c41957JsS2.A01);
                C24750yX.A0C(displayMetricsA087);
                C40350JAt c40350JAt2 = c41957JsS2.A02;
                return C24750yX.A07(new C39428Ios(editable3, displayMetricsA087, iA004, i8, i9, iIntValue7, c40350JAt2.A02, c40350JAt2.A01, c40350JAt2.A08, c41957JsS2.A0L));
            case 8:
                C24750yX.A0G(jtx, 0);
                Editable editable4 = jtx.A02;
                int i10 = jtx.A01;
                int i11 = jtx.A00;
                Integer num12 = jtx.A03;
                int iIntValue8 = num12 != null ? num12.intValue() : ((C41957JsS) this.A00).A00;
                DisplayMetrics displayMetricsA088 = C18O.A08(((C41957JsS) this.A00).A01);
                C24750yX.A0C(displayMetricsA088);
                return C24750yX.A07(new C39431Iov(editable4, displayMetricsA088, 0, i10, i11, iIntValue8));
            default:
                C24750yX.A0G(jtx, 0);
                return C24750yX.A07(new C1932099p(null, null, C41957JsS.A00(AbstractC22356AkH.A0u(jtx.A02, jtx.A01, jtx.A00)), true, false));
        }
    }
}
