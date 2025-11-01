package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes10.dex */
public final class R91 implements InterfaceC55704Rn5 {
    public final /* synthetic */ SurfaceTexture A00;
    public final /* synthetic */ Surface A01;
    public final /* synthetic */ C131836Im A02;
    public final /* synthetic */ Integer A03;

    public R91(SurfaceTexture surfaceTexture, Surface surface, C131836Im c131836Im, Integer num) {
        this.A02 = c131836Im;
        this.A01 = surface;
        this.A00 = surfaceTexture;
        this.A03 = num;
    }

    @Override // p000X.InterfaceC55704Rn5
    public final void AUp() {
        Surface surface = this.A01;
        SurfaceTexture surfaceTexture = this.A00;
        Integer num = this.A03;
        C131836Im.A00(surfaceTexture, surface);
        if (num == C0RG.A01) {
            surfaceTexture.release();
        }
    }
}
