package p000X;

/* loaded from: classes10.dex */
public abstract class QTo {
    public static final QNR A00(Integer num, Integer num2, String str, InterfaceC44503Kxl interfaceC44503Kxl, boolean z) {
        int iIntValue;
        AbstractC22360AkL.A1O(interfaceC44503Kxl, str);
        int iIntValue2 = (num != null ? num.intValue() : 1) + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iMin = Math.min(iIntValue, 0);
        if (iIntValue2 >= iMin) {
            return A01(str, interfaceC44503Kxl, iIntValue2, iIntValue, z);
        }
        QNR qnrA01 = A01(str, interfaceC44503Kxl, iIntValue2, iIntValue2, z);
        while (iIntValue2 < iMin) {
            C17700kr c17700kr = C17700kr.A00;
            iIntValue2++;
            qnrA01 = new QNR(c17700kr, AbstractC16250gj.A1H(A01(str, interfaceC44503Kxl, iIntValue2, iIntValue2, z), AbstractC53812Qbm.A00(AbstractC16250gj.A1H(new QNR(C24750yX.A07(new C43264Kbt(" ")), c17700kr), qnrA01))));
        }
        return 0 > iIntValue ? AbstractC53812Qbm.A00(AbstractC16250gj.A1H(new QNR(C24750yX.A07(new C43264Kbt(AbstractC18140lj.A0X(" ", -iIntValue))), C17700kr.A00), qnrA01)) : 0 != iIntValue ? new QNR(C17700kr.A00, AbstractC16250gj.A1H(A01(str, interfaceC44503Kxl, 1, iIntValue, z), qnrA01)) : qnrA01;
    }

    public static final QNR A01(String str, InterfaceC44503Kxl interfaceC44503Kxl, int i, int i2, boolean z) {
        if (i2 < (z ? 1 : 0) + 1) {
            throw C18N.A0k();
        }
        C09H c09hA1O = AbstractC16950jO.A1O();
        if (z) {
            c09hA1O.add(new C43264Kbt("-"));
        }
        c09hA1O.add(new C43265Kbu(C24750yX.A07(new C55409RhP(Integer.valueOf(i - (z ? 1 : 0)), Integer.valueOf(i2 - (z ? 1 : 0)), str, interfaceC44503Kxl, z))));
        return new QNR(AbstractC16950jO.A1P(c09hA1O), C17700kr.A00);
    }
}
