package p000X;

import android.util.SparseArray;
import androidx.media3.common.util.Util;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0S implements C7B7 {
    public SparseArray A00;
    public C7B7 A01;
    public InterfaceC56081RvW A02;
    public boolean A03;

    @Override // p000X.C7B7
    public void ARX() {
        this.A01.ARX();
        if (!this.A03) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.A00;
            if (i >= sparseArray.size()) {
                return;
            }
            ((C54311R0f) sparseArray.valueAt(i)).A06 = true;
            i++;
        }
    }

    @Override // p000X.C7B7
    public void CuU(InterfaceC164077lX interfaceC164077lX) {
        this.A01.CuU(interfaceC164077lX);
    }

    @Override // p000X.C7B7
    public InterfaceC55965RtN DFP(int i, int i2) {
        if (i2 != 3) {
            this.A03 = true;
            return this.A01.DFP(i, i2);
        }
        SparseArray sparseArray = this.A00;
        C54311R0f c54311R0f = (C54311R0f) sparseArray.get(i);
        if (c54311R0f != null) {
            return c54311R0f;
        }
        InterfaceC55965RtN interfaceC55965RtNDFP = this.A01.DFP(i, i2);
        InterfaceC56081RvW interfaceC56081RvW = this.A02;
        C54311R0f c54311R0f2 = new C54311R0f();
        c54311R0f2.A04 = interfaceC55965RtNDFP;
        c54311R0f2.A05 = interfaceC56081RvW;
        c54311R0f2.A01 = 0;
        c54311R0f2.A00 = 0;
        c54311R0f2.A07 = Util.A07;
        c54311R0f2.A03 = AbstractC50863Ofy.A0Q();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArray.put(i, c54311R0f2);
        return c54311R0f2;
    }
}
