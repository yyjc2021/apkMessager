package p000X;

import android.util.SparseArray;
import androidx.media3.common.util.Util;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RIE implements InterfaceC56085Rva {
    public boolean A00;
    public final SparseArray A01 = AbstractC36435HSq.A0f();
    public final InterfaceC56085Rva A02;
    public final InterfaceC56086Rvb A03;

    public RIE(InterfaceC56085Rva interfaceC56085Rva, InterfaceC56086Rvb interfaceC56086Rvb) {
        this.A02 = interfaceC56085Rva;
        this.A03 = interfaceC56086Rvb;
    }

    @Override // p000X.InterfaceC56085Rva
    public void ARX() {
        this.A02.ARX();
        if (!this.A00) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.A01;
            if (i >= sparseArray.size()) {
                return;
            }
            ((RIZ) sparseArray.valueAt(i)).A06 = true;
            i++;
        }
    }

    @Override // p000X.InterfaceC56085Rva
    public void CuW(InterfaceC55891Rrs interfaceC55891Rrs) {
        this.A02.CuW(interfaceC55891Rrs);
    }

    @Override // p000X.InterfaceC56085Rva
    public InterfaceC56102Rvs DFQ(int i, int i2) {
        if (i2 != 3) {
            this.A00 = true;
            return this.A02.DFQ(i, i2);
        }
        SparseArray sparseArray = this.A01;
        RIZ riz = (RIZ) sparseArray.get(i);
        if (riz != null) {
            return riz;
        }
        InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A02.DFQ(i, i2);
        InterfaceC56086Rvb interfaceC56086Rvb = this.A03;
        RIZ riz2 = new RIZ();
        riz2.A04 = interfaceC56102RvsDFQ;
        riz2.A05 = interfaceC56086Rvb;
        riz2.A01 = 0;
        riz2.A00 = 0;
        riz2.A07 = Util.A07;
        riz2.A03 = AbstractC50863Ofy.A0Q();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArray.put(i, riz2);
        return riz2;
    }
}
