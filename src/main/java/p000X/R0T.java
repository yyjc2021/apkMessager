package p000X;

import android.util.SparseArray;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0T implements C7B7, InterfaceC55607RlU {
    public static final C6O0 A09 = new C6O0();
    public int A00;
    public SparseArray A01;
    public C132756Mc A02;
    public InterfaceC164687mb A03;
    public InterfaceC164077lX A04;
    public C132756Mc[] A05;
    public long A06;
    public InterfaceC55519Rjk A07;
    public boolean A08;

    @Override // p000X.C7B7
    public void ARX() {
        SparseArray sparseArray = this.A01;
        C132756Mc[] c132756McArr = new C132756Mc[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            C132756Mc c132756Mc = ((C54308R0c) sparseArray.valueAt(i)).A02;
            AbstractC116205dI.A02(c132756Mc);
            c132756McArr[i] = c132756Mc;
        }
        this.A05 = c132756McArr;
    }

    @Override // p000X.InterfaceC55607RlU
    public void BTF(InterfaceC55519Rjk interfaceC55519Rjk, long j, long j2) {
        this.A07 = interfaceC55519Rjk;
        this.A06 = j2;
        boolean z = this.A08;
        InterfaceC164687mb interfaceC164687mb = this.A03;
        if (!z) {
            interfaceC164687mb.BTG(this);
            if (j != -9223372036854775807L) {
                interfaceC164687mb.CuT(0L, j);
            }
            this.A08 = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        interfaceC164687mb.CuT(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.A01;
            if (i >= sparseArray.size()) {
                return;
            }
            ((C54308R0c) sparseArray.valueAt(i)).A00(interfaceC55519Rjk, j2);
            i++;
        }
    }

    @Override // p000X.C7B7
    public void CuU(InterfaceC164077lX interfaceC164077lX) {
        this.A04 = interfaceC164077lX;
    }

    @Override // p000X.C7B7
    public InterfaceC55965RtN DFP(int i, int i2) {
        SparseArray sparseArray = this.A01;
        C54308R0c c54308R0c = (C54308R0c) sparseArray.get(i);
        if (c54308R0c != null) {
            return c54308R0c;
        }
        AbstractC116205dI.A06(AnonymousClass001.A1T(this.A05));
        C132756Mc c132756Mc = i2 == this.A00 ? this.A02 : null;
        C54308R0c c54308R0c2 = new C54308R0c();
        c54308R0c2.A00 = i2;
        c54308R0c2.A01 = c132756Mc;
        c54308R0c2.A03 = new C54310R0e();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54308R0c2.A00(this.A07, this.A06);
        sparseArray.put(i, c54308R0c2);
        return c54308R0c2;
    }
}
