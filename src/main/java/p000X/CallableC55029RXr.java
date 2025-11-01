package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.RXr */
/* loaded from: classes10.dex */
public final class CallableC55029RXr implements Callable {
    public final /* synthetic */ QQJ A00;
    public final /* synthetic */ R8H A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public CallableC55029RXr(QQJ qqj, R8H r8h, boolean z, boolean z2) {
        this.A01 = r8h;
        this.A02 = z;
        this.A03 = z2;
        this.A00 = qqj;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        R8H r8h = this.A01;
        if (!r8h.isConnected()) {
            throw new C55161RbZ(AbstractC10760Rg.A0Z(AbstractC165597oP.A00(295), AbstractC165597oP.A00(335)));
        }
        QRE qre = r8h.A09;
        if (qre.A07) {
            qre.A06 = true;
            qre.A01();
        }
        boolean z = this.A02;
        if (!z && !this.A03) {
            return null;
        }
        C51803P3i c51803P3iA00 = r8h.A0E.A00(r8h.A00);
        if (z) {
            try {
                AbstractC53851QhI.A03(AbstractC53883Qhv.A0P, c51803P3iA00, false);
            } catch (RuntimeException e) {
                this.A00.A03(e);
                return null;
            }
        }
        if (this.A03) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0R, c51803P3iA00, false);
        }
        c51803P3iA00.A02();
        return null;
    }
}
