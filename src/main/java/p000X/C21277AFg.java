package p000X;

import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;
import java.lang.ref.WeakReference;

/* renamed from: X.AFg */
/* loaded from: classes5.dex */
public final class C21277AFg implements InterfaceC56020RuQ {
    public A70 A00;
    public InterfaceC56094Rvj A01;
    public InterfaceC56056Rv4 A02;
    public WeakReference A03 = AbstractC93734aB.A1C(null);

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Pair Anj() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Object B3Q(Q6J q6j) {
        if (q6j == InterfaceC56056Rv4.A00) {
            return this.A02;
        }
        if (q6j == InterfaceC56094Rvj.A00) {
            return this.A01;
        }
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ C52595Pq2 B5S() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHE(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        A6J a6j;
        A70 a70 = this.A00;
        if (a70 == null) {
            return (SurfaceTexture) this.A03.get();
        }
        synchronized (a70.A02) {
            SurfaceTexture surfaceTexture = a70.A00;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                a70.A00 = null;
            }
            a6j = a70.A03;
            QPw qPw = a6j.A0d;
            if (qPw != null) {
                C18960nH.A0E("ar-session", "regular surface created");
                SurfaceTexture surfaceTexture2 = new SurfaceTexture(qPw.A00);
                a70.A00 = surfaceTexture2;
                surfaceTexture2.setOnFrameAvailableListener(a70);
            }
        }
        R85 r85 = a6j.A0S;
        if (r85 != null) {
            r85.A01 = a70;
            R85.A00(r85);
        }
        return a70.A00;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Surface BHF() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHG() {
        return (SurfaceTexture) this.A03.get();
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
        this.A03 = AbstractC93734aB.A1C(surfaceTexture);
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRg(Surface surface, int i, int i2) {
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
