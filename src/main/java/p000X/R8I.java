package p000X;

import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class R8I implements InterfaceC56020RuQ {
    public WeakReference A00 = AbstractC93734aB.A1C(null);
    public WeakReference A01;

    public R8I(SurfaceTexture surfaceTexture) {
        this.A01 = AbstractC93734aB.A1C(surfaceTexture);
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Pair Anj() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Object B3Q(Q6J q6j) {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ C52595Pq2 B5S() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHE(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return (SurfaceTexture) this.A01.get();
    }

    @Override // p000X.InterfaceC56020RuQ
    public Surface BHF() {
        return (Surface) this.A00.get();
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHG() {
        return (SurfaceTexture) this.A01.get();
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Surface BHH(int i, int i2, int i3, int i4, int i5, boolean z) {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ InterfaceC55867RrL BNT() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void Bsv(int i) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void C0S(int i) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRe(int i, int i2) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRf(SurfaceTexture surfaceTexture, int i, int i2) {
        this.A01 = AbstractC93734aB.A1C(surfaceTexture);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRg(Surface surface, int i, int i2) {
        this.A00 = AbstractC93734aB.A1C(surface);
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRh(SurfaceTexture surfaceTexture) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRi(Surface surface) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void Cn5(SurfaceTexture surfaceTexture) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void D3R(boolean z) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public boolean DLo() {
        return false;
    }
}
