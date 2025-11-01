package p000X;

import java.util.Arrays;

/* renamed from: X.6L5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6L5 implements InterfaceC163387kN {
    public int A00;
    public int A01 = 0;
    public C6L6[] A02 = new C6L6[100];
    public int A03;

    public synchronized void A00() {
        A01(0);
    }

    public synchronized void A01(int i) {
        boolean z = i < this.A03;
        this.A03 = i;
        if (z) {
            DFz();
        }
    }

    @Override // p000X.InterfaceC163387kN
    public synchronized int BKO() {
        return this.A00 * 65536;
    }

    @Override // p000X.InterfaceC163387kN
    public synchronized void DFz() {
        int iMax = Math.max(0, (((this.A03 + 65536) - 1) / 65536) - this.A00);
        int i = this.A01;
        if (iMax < i) {
            Arrays.fill(this.A02, iMax, i, (Object) null);
            this.A01 = iMax;
        }
    }
}
