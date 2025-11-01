package p000X;

import android.graphics.SurfaceTexture;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes10.dex */
public final class R4J implements InterfaceC55647RmA {
    public final /* synthetic */ R4H A00;

    public R4J(R4H r4h) {
        this.A00 = r4h;
    }

    @Override // p000X.InterfaceC55647RmA
    public void BsW(int i, int i2) {
        R4H r4h = this.A00;
        ((QKn) C273418w.A0D(r4h.A0D)).A02 = i;
        ((QKn) C273418w.A0D(r4h.A0D)).A01 = i2;
        r4h.A05.A03("countOnCalculatedSizeChanged");
        SurfaceTextureHelper surfaceTextureHelper = r4h.A0J;
        SurfaceTexture surfaceTexture = surfaceTextureHelper != null ? surfaceTextureHelper.surfaceTexture : null;
        C24750yX.A0F(surfaceTexture);
        surfaceTexture.setDefaultBufferSize(i, i2);
    }
}
