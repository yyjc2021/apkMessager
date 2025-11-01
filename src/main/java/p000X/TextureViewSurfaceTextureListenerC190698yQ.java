package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* renamed from: X.8yQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class TextureViewSurfaceTextureListenerC190698yQ extends AbstractC190668yN implements TextureView.SurfaceTextureListener {
    public Surface A00;
    public TextureView.SurfaceTextureListener A01;
    public TextureView A02;
    public EnumC52169Pdz A03;
    public C8DT A04;
    public InterfaceC22088AfV A05;
    public volatile boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean ADS(long j, long j2) {
        boolean z;
        Surface surface;
        if (!super.ADS(j, j2) || (surface = this.A00) == null) {
            z = false;
        } else {
            boolean zIsValid = surface.isValid();
            z = true;
            if (!zIsValid) {
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return "TextureViewOutput";
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22252AiY
    public synchronized void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        InterfaceC22088AfV interfaceC22088AfV2;
        this.A05 = interfaceC22088AfV;
        if (this.A00 == null) {
            TextureView textureView = this.A02;
            if (textureView.isAvailable()) {
                this.A00 = new Surface(textureView.getSurfaceTexture());
            }
        }
        Surface surface = this.A00;
        if (surface != null && (interfaceC22088AfV2 = this.A05) != null) {
            interfaceC22088AfV2.DEL(surface, this);
        }
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized boolean Bi3() {
        boolean zBi3;
        zBi3 = super.Bi3();
        if (this.A06) {
            this.A06 = false;
            swapBuffers();
        }
        return zBi3;
    }

    @Override // p000X.InterfaceC22252AiY
    public synchronized void destroy() {
        release();
        this.A02.setSurfaceTextureListener(this.A01);
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized int getHeight() {
        int height;
        height = super.getHeight();
        if (height <= 0) {
            height = this.A02.getHeight();
        }
        return height;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized int getWidth() {
        int width;
        width = super.getWidth();
        if (width <= 0) {
            width = this.A02.getWidth();
        }
        return width;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = this.A00;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.A00 = surface2;
        InterfaceC22088AfV interfaceC22088AfV = this.A05;
        if (interfaceC22088AfV != null) {
            interfaceC22088AfV.DEL(surface2, this);
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A01;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        InterfaceC22088AfV interfaceC22088AfV;
        if (this.A00 != null && (interfaceC22088AfV = this.A05) != null) {
            interfaceC22088AfV.DEM(this);
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A01;
        if (surfaceTextureListener == null) {
            return true;
        }
        surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.A06 = true;
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A01;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A01;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized void release() {
        Surface surface = this.A00;
        if (surface != null) {
            surface.release();
            this.A00 = null;
        }
        super.release();
        this.A05 = null;
    }
}
