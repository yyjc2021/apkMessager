package p000X;

import android.util.SparseArray;

/* loaded from: classes10.dex */
public final class RJF implements InterfaceC55844Rqr {
    public final C133336Oj A00 = new C133336Oj(new byte[4]);
    public final /* synthetic */ RI1 A01;

    public RJF(RI1 ri1) {
        this.A01 = ri1;
    }

    @Override // p000X.InterfaceC55844Rqr
    public void AHt(C6OJ c6oj) {
        if (c6oj.A0B() != 0 || (c6oj.A0B() & 128) == 0) {
            return;
        }
        c6oj.A0Y(6);
        int iA05 = c6oj.A05() / 4;
        for (int i = 0; i < iA05; i++) {
            C133336Oj c133336Oj = this.A00;
            c6oj.A0a(c133336Oj.A03, 0, 4);
            c133336Oj.A06(0);
            int iA03 = c133336Oj.A03(16);
            c133336Oj.A07(3);
            if (iA03 == 0) {
                c133336Oj.A07(13);
            } else {
                int iA032 = c133336Oj.A03(13);
                RI1 ri1 = this.A01;
                SparseArray sparseArray = ri1.A08;
                if (sparseArray.get(iA032) == null) {
                    sparseArray.put(iA032, new RJH(new RJG(ri1, iA032)));
                    ri1.A02++;
                }
            }
        }
        this.A01.A08.remove(0);
    }

    @Override // p000X.InterfaceC55844Rqr
    public void BTE(QS1 qs1, InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
    }
}
