package p000X;

import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class S6O extends AbstractC58722TbZ implements InterfaceC60178UCi, SuspendingPointerInputModifierNode, InterfaceC60172UCc {
    public long A00;
    public TCs A01 = AbstractC57763Sul.A00;
    public PointerInputEventHandler A02;
    public Object A03;
    public TCs A04;
    public InterfaceC880948m A05;
    public final C59779TxW A06;
    public final Object A07;
    public final C59779TxW A08;

    public S6O(PointerInputEventHandler pointerInputEventHandler, Object obj) {
        this.A03 = obj;
        this.A02 = pointerInputEventHandler;
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C0002x1c3886a3[16]);
        this.A06 = c59779TxWA02;
        this.A07 = c59779TxWA02;
        this.A08 = C59779TxW.A02(new C0002x1c3886a3[16]);
        this.A00 = 0L;
    }

    private final void A00(TCs tCs, SUB sub) {
        C59779TxW c59779TxW;
        InterfaceC89104Dm interfaceC89104Dm;
        InterfaceC89104Dm interfaceC89104Dm2;
        synchronized (this.A07) {
            c59779TxW = this.A08;
            c59779TxW.A0B(this.A06, c59779TxW.A00);
        }
        try {
            int iOrdinal = sub.ordinal();
            if (iOrdinal == 0 || iOrdinal == 2) {
                Object[] objArr = c59779TxW.A01;
                int i = c59779TxW.A00;
                for (int i2 = 0; i2 < i; i2++) {
                    C0002x1c3886a3 c0002x1c3886a3 = (C0002x1c3886a3) objArr[i2];
                    if (sub == c0002x1c3886a3.A00 && (interfaceC89104Dm = c0002x1c3886a3.A01) != null) {
                        c0002x1c3886a3.A01 = null;
                        interfaceC89104Dm.resumeWith(tCs);
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                int i3 = c59779TxW.A00 - 1;
                Object[] objArr2 = c59779TxW.A01;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        C0002x1c3886a3 c0002x1c3886a32 = (C0002x1c3886a3) objArr2[i3];
                        if (sub == c0002x1c3886a32.A00 && (interfaceC89104Dm2 = c0002x1c3886a32.A01) != null) {
                            c0002x1c3886a32.A01 = null;
                            interfaceC89104Dm2.resumeWith(tCs);
                        }
                        i3--;
                    }
                }
            }
        } finally {
            c59779TxW.A08();
        }
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return TVU.A02(this).A0H.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return TVU.A02(this).A0H.ApI();
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean BUQ() {
        return false;
    }

    @Override // p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        TCs tCs = this.A04;
        if (tCs != null) {
            List list = tCs.A03;
            int size = list.size();
            int iA09 = 0;
            for (int i = 0; i < size; i++) {
                if (AbstractC56225RyY.A0Y(list, i).A0D) {
                    List list2 = tCs.A03;
                    ArrayList arrayListA0r = C18O.A0r(list2);
                    int size2 = list2.size();
                    while (iA09 < size2) {
                        C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list2, iA09);
                        long j = c57329SlTA0Y.A02;
                        long j2 = c57329SlTA0Y.A04;
                        long j3 = c57329SlTA0Y.A08;
                        float f = c57329SlTA0Y.A00;
                        boolean z = c57329SlTA0Y.A0D;
                        int i2 = c57329SlTA0Y.A01;
                        C57329SlT c57329SlT = new C57329SlT();
                        c57329SlT.A02 = j;
                        c57329SlT.A08 = j3;
                        c57329SlT.A04 = j2;
                        c57329SlT.A0D = false;
                        c57329SlT.A00 = f;
                        c57329SlT.A06 = j3;
                        c57329SlT.A05 = j2;
                        c57329SlT.A0E = z;
                        c57329SlT.A01 = i2;
                        c57329SlT.A07 = 0L;
                        c57329SlT.A03 = 0L;
                        c57329SlT.A0B = z;
                        c57329SlT.A0C = z;
                        iA09 = ECK.A09(c57329SlT, arrayListA0r, iA09);
                    }
                    TCs tCs2 = new TCs(null, arrayListA0r);
                    this.A01 = tCs2;
                    A00(tCs2, SUB.A03);
                    A00(tCs2, SUB.A04);
                    A00(tCs2, SUB.A02);
                    this.A04 = null;
                    return;
                }
            }
        }
    }

    @Override // p000X.InterfaceC60170UCa
    public void CL7(TCs tCs, SUB sub, long j) {
        this.A00 = j;
        if (sub == SUB.A03) {
            this.A01 = tCs;
        }
        if (this.A05 == null) {
            this.A05 = AbstractC42681u7.A02(C0RG.A0N, null, new C44832L7p(this, null, 22), A07(), 1);
        }
        A00(tCs, sub);
        List list = tCs.A03;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                tCs = null;
                break;
            }
            C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list, i);
            if (!c57329SlTA0Y.A0E || c57329SlTA0Y.A0D) {
                break;
            } else {
                i++;
            }
        }
        this.A04 = tCs;
    }

    @Override // p000X.InterfaceC60170UCa
    public void CeB() {
        Cs2();
    }

    @Override // androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode
    public void Cs2() {
        InterfaceC880948m interfaceC880948m = this.A05;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(new S6l());
            this.A05 = null;
        }
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean D7G() {
        return false;
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }
}
