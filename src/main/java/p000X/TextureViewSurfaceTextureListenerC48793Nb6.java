package p000X;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;

/* renamed from: X.Nb6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class TextureViewSurfaceTextureListenerC48793Nb6 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C48017MsA A00;

    public TextureViewSurfaceTextureListenerC48793Nb6(C48017MsA c48017MsA) {
        this.A00 = c48017MsA;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C48017MsA c48017MsA = this.A00;
        c48017MsA.A00 = surfaceTexture;
        C47706Mmq c47706Mmq = c48017MsA.A02;
        if (c47706Mmq != null) {
            C46886MUs c46886MUs = c47706Mmq.A00;
            C47772Mnw c47772Mnw = c46886MUs.A04;
            if (c47772Mnw != null) {
                PartialNuxCameraFragment.A01(c47772Mnw.A00);
            }
            if (c46886MUs.A05) {
                c46886MUs.A02.A07(c46886MUs.A03);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C48017MsA c48017MsA = this.A00;
        c48017MsA.A00 = null;
        C47706Mmq c47706Mmq = c48017MsA.A02;
        if (c47706Mmq == null) {
            return true;
        }
        c47706Mmq.A00.A02.A05();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
