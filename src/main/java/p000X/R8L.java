package p000X;

import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class R8L implements InterfaceC56020RuQ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public boolean A05;
    public volatile C53777Qau A06;
    public final /* synthetic */ C51776P2h A07;

    public R8L(C51776P2h c51776P2h) {
        this.A07 = c51776P2h;
    }

    private void A00() {
        C53777Qau c53777Qau = this.A06;
        if (c53777Qau != null) {
            C51776P2h c51776P2h = this.A07;
            c51776P2h.A0B.post(new RunnableC54991RVz(c51776P2h, c53777Qau, this.A03, this.A01, this.A02, this.A04, this.A00, this.A05));
        }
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
    public C52595Pq2 B5S() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHE(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.A07.A0B.post(new RunnableC54868RQt(this, countDownLatch));
        try {
            AnonymousClass002.A0I(countDownLatch);
        } catch (InterruptedException e) {
            C18960nH.A0K("RendererSurfacePipeComponent", "Timeout when creating SurfaceNode: %s", e, AbstractC50863Ofy.A1a(e));
        }
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i6;
        this.A04 = i4;
        this.A00 = i5;
        this.A05 = AbstractC93754aD.A1T(i7, 1);
        A00();
        C53777Qau c53777Qau = this.A06;
        if (c53777Qau != null) {
            return c53777Qau.A0C;
        }
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Surface BHF() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ SurfaceTexture BHG() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Surface BHH(int i, int i2, int i3, int i4, int i5, boolean z) {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public InterfaceC55867RrL BNT() {
        return this.A07.A05;
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Bsv(int i) {
        if (this.A02 != i) {
            this.A02 = i;
            A00();
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public void C0S(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            A00();
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRe(int i, int i2) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void CRf(SurfaceTexture surfaceTexture, int i, int i2) {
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
    public void Cn5(SurfaceTexture surfaceTexture) {
        C53777Qau c53777Qau = this.A06;
        this.A06 = null;
        if (c53777Qau != null) {
            c53777Qau.A01();
        }
        A00();
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void D3R(boolean z) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public boolean DLo() {
        return true;
    }
}
