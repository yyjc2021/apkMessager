package p000X;

import android.graphics.SurfaceTexture;

/* renamed from: X.R6o */
/* loaded from: classes10.dex */
public final class C54455R6o implements InterfaceC55686Rmn, SurfaceTexture.OnFrameAvailableListener {
    public volatile SurfaceTexture A00;
    public final /* synthetic */ C51776P2h A01;

    public C54455R6o(C51776P2h c51776P2h) {
        this.A01 = c51776P2h;
    }

    @Override // p000X.InterfaceC55686Rmn
    public void Cpw() {
        C54110QpV c54110QpV = this.A01.A0K;
        SurfaceTexture surfaceTexture = this.A00;
        if (c54110QpV == null || surfaceTexture == null) {
            return;
        }
        c54110QpV.onFrameAvailable(surfaceTexture);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.A00 = surfaceTexture;
        InterfaceC55934Rsl interfaceC55934Rsl = this.A01.A0J;
        if (interfaceC55934Rsl != null) {
            interfaceC55934Rsl.onFrameAvailable();
        }
    }
}
