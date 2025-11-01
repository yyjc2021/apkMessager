package p000X;

import android.view.TextureView;

/* renamed from: X.P6g */
/* loaded from: classes10.dex */
public final class C51849P6g extends QRt {
    public final TextureView.SurfaceTextureListener A00;
    public final TextureView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51849P6g(TextureView.SurfaceTextureListener surfaceTextureListener, TextureView textureView, boolean z, boolean z2) {
        super(z, z2);
        C24750yX.A0G(textureView, 1);
        this.A01 = textureView;
        this.A00 = surfaceTextureListener;
        if (!z || surfaceTextureListener == null) {
            return;
        }
        textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC54162QxR(this, z2));
    }
}
