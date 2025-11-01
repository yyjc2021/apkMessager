package p000X;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* renamed from: X.QxR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC54162QxR implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C51849P6g A00;
    public final /* synthetic */ boolean A01;

    public TextureViewSurfaceTextureListenerC54162QxR(C51849P6g c51849P6g, boolean z) {
        this.A00 = c51849P6g;
        this.A01 = z;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        C51849P6g c51849P6g = this.A00;
        c51849P6g.A02();
        c51849P6g.A00.onSurfaceTextureAvailable(surfaceTexture, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C24750yX.A0G(surfaceTexture, 0);
        if (this.A01) {
            this.A00.A01();
        }
        this.A00.A00.onSurfaceTextureDestroyed(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        this.A00.A00.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C24750yX.A0G(surfaceTexture, 0);
        this.A00.A00.onSurfaceTextureUpdated(surfaceTexture);
    }
}
