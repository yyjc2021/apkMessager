package p000X;

import android.graphics.SurfaceTexture;

/* renamed from: X.RVz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54991RVz implements Runnable {
    public static final String __redex_internal_original_name = "RendererSurfacePipeComponent$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ C51776P2h A05;
    public final /* synthetic */ C53777Qau A06;
    public final /* synthetic */ boolean A07;

    public RunnableC54991RVz(C51776P2h c51776P2h, C53777Qau c53777Qau, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A05 = c51776P2h;
        this.A06 = c53777Qau;
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A04 = i4;
        this.A00 = i5;
        this.A07 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51776P2h c51776P2h = this.A05;
        C53777Qau c53777Qau = this.A06;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A02;
        int i4 = this.A04;
        int i5 = this.A00;
        boolean z = this.A07;
        c51776P2h.A03 = i;
        c51776P2h.A01 = i2;
        c51776P2h.A02 = i3;
        c51776P2h.A04 = i4;
        c51776P2h.A00 = i5;
        c51776P2h.A06 = z;
        if (c51776P2h.A0K == null) {
            c51776P2h.A0K = new C54110QpV(c51776P2h.A0F);
            C51776P2h.A00(c51776P2h);
        }
        C53777Qau c53777Qau2 = c51776P2h.A0L;
        if (c53777Qau2 != null && c53777Qau2 != c53777Qau) {
            C54110QpV c54110QpV = c51776P2h.A0K;
            if (c54110QpV != null) {
                c54110QpV.A00();
            }
            c53777Qau2.A01();
        }
        c51776P2h.A0L = c53777Qau;
        C54110QpV c54110QpV2 = c51776P2h.A0K;
        InterfaceC55934Rsl interfaceC55934Rsl = c51776P2h.A0J;
        if (c54110QpV2 != null) {
            SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener = interfaceC55934Rsl != null ? c51776P2h.A0C : c54110QpV2;
            synchronized (c54110QpV2) {
                if (!c54110QpV2.A02.A03()) {
                    c54110QpV2.A03.A02(onFrameAvailableListener, c53777Qau);
                }
            }
        }
        C51776P2h.A01(c51776P2h);
    }
}
