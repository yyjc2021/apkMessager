package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HXn implements InterfaceC44570Kyq {
    public final InterfaceC44570Kyq A00;
    public final List A01;

    public HXn(InterfaceC44570Kyq interfaceC44570Kyq, List list) {
        this.A00 = interfaceC44570Kyq;
        this.A01 = list;
    }

    @Override // p000X.InterfaceC44570Kyq
    public J95 Abx() {
        J95 j95Abx;
        InterfaceC44570Kyq interfaceC44570Kyq = this.A00;
        if (interfaceC44570Kyq == null || (j95Abx = interfaceC44570Kyq.Abx()) == null) {
            return null;
        }
        String strBL2 = BL2();
        String strA0b = (strBL2 == null || strBL2.length() == 0) ? j95Abx.A01 : AbstractC10760Rg.A0b(j95Abx.A01, strBL2, ':');
        InterfaceC44570Kyq interfaceC44570Kyq2 = j95Abx.A00;
        C24750yX.A0G(strA0b, 1);
        J95 j95 = new J95();
        j95.A01 = strA0b;
        j95.A00 = interfaceC44570Kyq2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j95;
    }

    @Override // p000X.InterfaceC44570Kyq
    public String AxA() {
        InterfaceC44570Kyq interfaceC44570Kyq = this.A00;
        if (interfaceC44570Kyq != null) {
            return interfaceC44570Kyq.AxA();
        }
        return null;
    }

    @Override // p000X.InterfaceC44570Kyq
    public InterfaceC44570Kyq B4N() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44570Kyq
    public String BL2() {
        List list = this.A01;
        if (list != null) {
            return C18O.A0j(":", list, null);
        }
        return null;
    }

    @Override // p000X.InterfaceC44570Kyq
    public InterfaceC44570Kyq Bi1(InterfaceC44570Kyq interfaceC44570Kyq) {
        return new HXn(interfaceC44570Kyq, this.A01);
    }
}
