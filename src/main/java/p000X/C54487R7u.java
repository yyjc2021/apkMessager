package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.R7u */
/* loaded from: classes10.dex */
public final class C54487R7u implements InterfaceC55699Rn0 {
    public int A00;
    public InterfaceC55699Rn0 A01;
    public final C177158Rg A02;

    public C54487R7u(C177158Rg c177158Rg) {
        C24750yX.A0G(c177158Rg, 1);
        this.A02 = c177158Rg;
        Integer numA03 = c177158Rg.A03();
        int iIntValue = numA03 != null ? numA03.intValue() : 30;
        this.A00 = iIntValue;
        C42626KEv c42626KEv = new C42626KEv();
        c42626KEv.A00 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c42626KEv;
    }

    @Override // p000X.InterfaceC55699Rn0
    public int[] B70(List list) {
        C24750yX.A0G(list, 1);
        Integer numA03 = this.A02.A03();
        if (numA03 != null) {
            int i = this.A00;
            int iIntValue = numA03.intValue();
            if (iIntValue != i) {
                this.A00 = iIntValue;
                C42626KEv c42626KEv = new C42626KEv();
                c42626KEv.A00 = iIntValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = c42626KEv;
            }
        }
        int[] iArrB70 = this.A01.B70(list);
        C24750yX.A0C(iArrB70);
        return iArrB70;
    }
}
