package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.QxN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC54158QxN implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C51383Os8 A00;

    public TextureViewSurfaceTextureListenerC54158QxN(C51383Os8 c51383Os8) {
        this.A00 = c51383Os8;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        int i3 = c51383Os8.A07;
        Surface surface = new Surface(surfaceTexture);
        c51383Os8.A01 = surface;
        c51383Os8.A08.A0O(surface);
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            C54037Qmk c54037Qmk = qg4.A00;
            int i4 = c54037Qmk.A00 % 2;
            if (i3 != i4 || c54037Qmk.A05) {
                return;
            }
            C51383Os8 c51383Os82 = c54037Qmk.A0D[i4];
            c51383Os82.setAlpha(1.0f);
            c51383Os82.bringToFront();
            C118835ih c118835ih = c51383Os82.A08;
            c118835ih.A0E();
            if (c118835ih.A0E() >= 0) {
                c51383Os82.A00(0L);
            }
            c118835ih.A0J();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        c51383Os8.A08.A0O(null);
        Surface surface = c51383Os8.A01;
        if (surface == null) {
            return false;
        }
        surface.release();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
