package p000X;

import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R8K implements InterfaceC56020RuQ {
    public QZk A00;
    public boolean A01;
    public final R8R A04;
    public WeakReference A03 = AbstractC93734aB.A1C(null);
    public WeakReference A02 = AbstractC93734aB.A1C(null);

    public R8K() {
        R8Y r8y = new R8Y(this);
        R8R r8r = new R8R();
        C54469R7c c54469R7c = new C54469R7c(r8r);
        r8r.A05 = c54469R7c;
        r8r.A06 = new N2I(c54469R7c);
        r8r.A07 = r8y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = r8r;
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
        SurfaceTexture surfaceTexture;
        QZk qZk = this.A00;
        if (qZk != null) {
            qZk.A01();
            this.A00 = null;
        }
        if (!this.A01) {
            return (SurfaceTexture) this.A03.get();
        }
        QZk qZk2 = new QZk();
        this.A00 = qZk2;
        int i9 = i;
        int i10 = i2;
        if (i4 % 180 != 0) {
            i9 = i2;
            i10 = i;
        }
        SurfaceTexture surfaceTexture2 = (SurfaceTexture) this.A03.get();
        if (surfaceTexture2 == null) {
            Surface surface = (Surface) this.A02.get();
            if (surface != null) {
                synchronized (qZk2) {
                    C53776Qat c53776Qat = qZk2.A03;
                    if (!c53776Qat.A03()) {
                        C52887Pv9 c52887Pv9 = qZk2.A01;
                        if (c52887Pv9 != null) {
                            c52887Pv9.A02();
                        }
                        qZk2.A01 = null;
                        qZk2.A01 = c53776Qat.A00(new C53777Qau(surface, false));
                    }
                }
            }
            return null;
        }
        surfaceTexture2.setDefaultBufferSize(i9, i10);
        QZk qZk3 = this.A00;
        synchronized (qZk3) {
            C53776Qat c53776Qat2 = qZk3.A03;
            if (!c53776Qat2.A03()) {
                C52887Pv9 c52887Pv92 = qZk3.A01;
                if (c52887Pv92 != null) {
                    c52887Pv92.A02();
                }
                qZk3.A01 = null;
                qZk3.A01 = c53776Qat2.A00(new C53777Qau(surfaceTexture2, false));
            }
        }
        R8R r8r = this.A04;
        r8r.A03 = i9;
        r8r.A01 = i10;
        r8r.A02 = 0;
        r8r.A00 = 0;
        QZk qZk4 = this.A00;
        synchronized (qZk4) {
            if (qZk4.A03.A03()) {
                surfaceTexture = null;
            } else {
                C53756QaP c53756QaP = qZk4.A04;
                C53777Qau c53777Qau = c53756QaP.A07;
                if (c53777Qau != null) {
                    c53756QaP.A01();
                    c53777Qau.A01();
                }
                surfaceTexture = new SurfaceTexture(c53756QaP.A00);
                surfaceTexture.setOnFrameAvailableListener(qZk4.A02);
                C53777Qau c53777Qau2 = new C53777Qau(surfaceTexture, true);
                c53777Qau2.A02(i, i2, i4, false);
                c53756QaP.A02(null, c53777Qau2);
            }
        }
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i, i2);
            return surfaceTexture;
        }
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Surface BHF() {
        return (Surface) this.A02.get();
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
    public InterfaceC55867RrL BNT() {
        if (this.A00 != null) {
            return this.A04;
        }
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
    public void CRg(Surface surface, int i, int i2) {
        this.A02 = AbstractC93734aB.A1C(surface);
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRh(SurfaceTexture surfaceTexture) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRi(Surface surface) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Cn5(SurfaceTexture surfaceTexture) {
        QZk qZk = this.A00;
        if (qZk != null) {
            qZk.A01();
            this.A00 = null;
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void D3R(boolean z) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ boolean DLo() {
        return false;
    }
}
