package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R8V implements InterfaceC56017RuN {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Surface A04;
    public C54043Qmt A07;
    public TextureView A09;
    public TextureViewSurfaceTextureListenerC54157QxM A0A;
    public boolean A08 = true;
    public View.OnAttachStateChangeListener A06 = new ViewOnAttachStateChangeListenerC54164QxT(this, 2);
    public TextureView.SurfaceTextureListener A05 = new TextureViewSurfaceTextureListenerC54161QxQ(this, 5);

    public R8V() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56017RuN
    public int Adj() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56017RuN
    public int Adk() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56017RuN
    public void B6x(QQJ qqj) {
        try {
            Surface surface = this.A04;
            if (surface == null) {
                throw AnonymousClass001.A0P("Surface is not ready");
            }
            if (!surface.isValid()) {
                throw AnonymousClass001.A0P(AbstractC93724aA.A00(857));
            }
            if (!this.A09.isAvailable()) {
                throw AnonymousClass001.A0P("CameraView is not available");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.A09.getWidth(), this.A09.getHeight(), Bitmap.Config.ARGB_8888);
            PixelCopy.request(this.A04, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC54149QxB(bitmapCreateBitmap, qqj, 4), this.A09.getHandler());
        } catch (Throwable th) {
            qqj.A03(AbstractC50863Ofy.A0h("Failed to acquire bitmap", th));
        }
    }

    @Override // p000X.InterfaceC56017RuN
    public Bitmap B71() {
        try {
            Bitmap bitmap = this.A09.getBitmap();
            if (bitmap == null) {
                return null;
            }
            if (this.A07.A0M == EnumC52151Pdb.CAMERA1 || !this.A08) {
                return bitmap;
            }
            int width = getWidth();
            int height = getHeight();
            Matrix transform = this.A09.getTransform(null);
            AbstractC11090Sv.A00(bitmap);
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, transform, true);
        } catch (OutOfMemoryError | RuntimeException unused) {
            return null;
        }
    }

    @Override // p000X.InterfaceC56017RuN
    public View BNo() {
        return this.A09;
    }

    @Override // p000X.InterfaceC56017RuN
    public boolean BVY() {
        TextureView textureView = this.A09;
        if (textureView == null) {
            return false;
        }
        if (!textureView.isAvailable()) {
            this.A09.requestLayout();
            return false;
        }
        if (this.A03 == 0 || this.A02 == 0) {
            this.A03 = getWidth();
            this.A02 = getHeight();
            QWR.A00(this.A07).CRf(this.A09.getSurfaceTexture(), this.A03, this.A02);
        }
        return true;
    }

    @Override // p000X.InterfaceC56017RuN
    public boolean BYa() {
        return !this.A07.A0H && this.A09.isAvailable() && this.A07.A0F && this.A09.isAttachedToWindow();
    }

    @Override // p000X.InterfaceC56017RuN
    public void Cx9(C54043Qmt c54043Qmt) {
        this.A07 = c54043Qmt;
    }

    @Override // p000X.InterfaceC56017RuN
    public void CxA(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC56017RuN
    public void D5j(Matrix matrix) {
        if (this.A08) {
            this.A09.setTransform(matrix);
        }
    }

    @Override // p000X.InterfaceC56017RuN
    public void D5l(boolean z) {
        this.A08 = z;
    }

    @Override // p000X.InterfaceC56017RuN
    public void D6b(View view) {
        if (!(view instanceof TextureView)) {
            throw AnonymousClass001.A0L("Camera view must be a TextureView");
        }
        TextureView textureView = (TextureView) view;
        this.A09 = textureView;
        textureView.addOnAttachStateChangeListener(this.A06);
        TextureViewSurfaceTextureListenerC54157QxM textureViewSurfaceTextureListenerC54157QxM = new TextureViewSurfaceTextureListenerC54157QxM();
        this.A0A = textureViewSurfaceTextureListenerC54157QxM;
        textureViewSurfaceTextureListenerC54157QxM.A00 = this.A05;
        this.A09.setSurfaceTextureListener(textureViewSurfaceTextureListenerC54157QxM);
        if (this.A09.isAvailable()) {
            SurfaceTexture surfaceTexture = this.A09.getSurfaceTexture();
            int width = this.A09.getWidth();
            int height = this.A09.getHeight();
            if (surfaceTexture == null || width <= 0 || height <= 0) {
                return;
            }
            this.A04 = new Surface(surfaceTexture);
        }
    }

    @Override // p000X.InterfaceC56017RuN
    public Context getContext() {
        return this.A09.getContext();
    }

    @Override // p000X.InterfaceC56017RuN
    public int getHeight() {
        return this.A09.getHeight() > 0 ? this.A09.getHeight() : this.A00;
    }

    @Override // p000X.InterfaceC56017RuN
    public int getWidth() {
        return this.A09.getWidth() > 0 ? this.A09.getWidth() : this.A01;
    }

    @Override // p000X.InterfaceC56017RuN
    public void release() {
        TextureView textureView = this.A09;
        if (textureView != null) {
            textureView.removeOnAttachStateChangeListener(this.A06);
            TextureViewSurfaceTextureListenerC54157QxM textureViewSurfaceTextureListenerC54157QxM = this.A0A;
            if (textureViewSurfaceTextureListenerC54157QxM != null) {
                textureViewSurfaceTextureListenerC54157QxM.A00 = null;
                this.A0A = null;
            }
        }
        Surface surface = this.A04;
        if (surface != null) {
            surface.release();
            this.A04 = null;
        }
    }
}
