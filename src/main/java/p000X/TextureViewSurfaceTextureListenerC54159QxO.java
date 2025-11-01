package p000X;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* renamed from: X.QxO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC54159QxO implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ AbstractC51382Os7 A00;

    public TextureViewSurfaceTextureListenerC54159QxO(AbstractC51382Os7 abstractC51382Os7) {
        this.A00 = abstractC51382Os7;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        C55199RcL c55199RcL = this.A00.A05;
        if (c55199RcL != null) {
            QO2 qo2 = AbstractC51382Os7.A09;
            synchronized (qo2) {
                c55199RcL.A06 = true;
                c55199RcL.A04 = false;
                qo2.notifyAll();
                while (c55199RcL.A0D && !c55199RcL.A04 && !c55199RcL.A03) {
                    try {
                        qo2.wait();
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C24750yX.A0G(surfaceTexture, 0);
        C55199RcL c55199RcL = this.A00.A05;
        if (c55199RcL == null) {
            return true;
        }
        QO2 qo2 = AbstractC51382Os7.A09;
        synchronized (qo2) {
            c55199RcL.A06 = false;
            qo2.notifyAll();
            while (!c55199RcL.A0D && !c55199RcL.A03) {
                try {
                    qo2.wait();
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        C55199RcL c55199RcL = this.A00.A05;
        if (c55199RcL != null) {
            c55199RcL.A03(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
