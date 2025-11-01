package p000X;

import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;

/* loaded from: classes10.dex */
public final class R8J implements InterfaceC56020RuQ {
    public final InterfaceC56020RuQ A00;
    public final /* synthetic */ QWR A01;

    public R8J(InterfaceC56020RuQ interfaceC56020RuQ, QWR qwr) {
        this.A01 = qwr;
        this.A00 = interfaceC56020RuQ;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Pair Anj() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Object B3Q(Q6J q6j) {
        return this.A00.B3Q(q6j);
    }

    @Override // p000X.InterfaceC56020RuQ
    public C52595Pq2 B5S() {
        return this.A00.B5S();
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHE(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        InterfaceC56020RuQ interfaceC56020RuQ = this.A00;
        if (interfaceC56020RuQ instanceof R8K) {
            R8K r8k = (R8K) interfaceC56020RuQ;
            QZk qZk = r8k.A00;
            if (qZk != null) {
                qZk.A01();
                r8k.A00 = null;
            }
            r8k.A01 = true;
        }
        return interfaceC56020RuQ.BHE(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    @Override // p000X.InterfaceC56020RuQ
    public Surface BHF() {
        return this.A00.BHF();
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHG() {
        return this.A00.BHG();
    }

    @Override // p000X.InterfaceC56020RuQ
    public Surface BHH(int i, int i2, int i3, int i4, int i5, boolean z) {
        return this.A00.BHH(i, i2, i3, i4, i5, z);
    }

    @Override // p000X.InterfaceC56020RuQ
    public InterfaceC55867RrL BNT() {
        return this.A00.BNT();
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Bsv(int i) {
        this.A00.Bsv(i);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void C0S(int i) {
        this.A00.C0S(i);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRe(int i, int i2) {
        this.A00.CRe(i, i2);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRf(SurfaceTexture surfaceTexture, int i, int i2) {
        this.A00.CRf(surfaceTexture, i, i2);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRg(Surface surface, int i, int i2) {
        this.A00.CRg(surface, i, i2);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRh(SurfaceTexture surfaceTexture) {
        this.A00.CRh(surfaceTexture);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRi(Surface surface) {
        this.A00.CRi(surface);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Cn5(SurfaceTexture surfaceTexture) {
        this.A00.Cn5(surfaceTexture);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void D3R(boolean z) {
        this.A00.D3R(z);
    }

    @Override // p000X.InterfaceC56020RuQ
    public boolean DLo() {
        return this.A00.DLo();
    }
}
