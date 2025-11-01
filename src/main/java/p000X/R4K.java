package p000X;

import android.graphics.SurfaceTexture;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes10.dex */
public final class R4K implements InterfaceC55647RmA {
    public final /* synthetic */ R4I A00;

    public R4K(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // p000X.InterfaceC55647RmA
    public void BsW(int i, int i2) {
        R4I r4i = this.A00;
        r4i.A01 = i;
        r4i.A00 = i2;
        r4i.A0C.A03("countOnCalculatedSizeChanged");
        SurfaceTextureHelper surfaceTextureHelper = r4i.A0O;
        SurfaceTexture surfaceTexture = surfaceTextureHelper != null ? surfaceTextureHelper.surfaceTexture : null;
        C24750yX.A0F(surfaceTexture);
        surfaceTexture.setDefaultBufferSize(i, i2);
    }
}
