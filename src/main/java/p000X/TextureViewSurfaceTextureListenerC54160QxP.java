package p000X;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import redex.C$StoreFenceHelper;

/* renamed from: X.QxP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC54160QxP implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ InterfaceC56149Rwo A00;
    public final /* synthetic */ InterfaceC56152Rwr A01;

    public TextureViewSurfaceTextureListenerC54160QxP(InterfaceC56149Rwo interfaceC56149Rwo, InterfaceC56152Rwr interfaceC56152Rwr) {
        this.A01 = interfaceC56152Rwr;
        this.A00 = interfaceC56149Rwo;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        InterfaceC56152Rwr interfaceC56152Rwr = this.A01;
        C53777Qau c53777Qau = new C53777Qau();
        c53777Qau.A08 = 0;
        c53777Qau.A0C = surfaceTexture;
        c53777Qau.A02 = false;
        c53777Qau.A01 = true;
        c53777Qau.A0D = true;
        c53777Qau.A0E = false;
        c53777Qau.A0F = false;
        c53777Qau.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC56152Rwr.A7B(c53777Qau);
        this.A00.DIl(0, i, i2, i, i2, true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
