package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.PixelCopy;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R8U implements InterfaceC56017RuN {
    public int A00;
    public int A01;
    public SurfaceView A03;
    public C54043Qmt A05;
    public boolean A06;
    public boolean A07;
    public View.OnAttachStateChangeListener A04 = new ViewOnAttachStateChangeListenerC54164QxT(this, 1);
    public SurfaceHolder.Callback A02 = new SurfaceHolderCallbackC54153QxF(this, 2);

    public R8U() {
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
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.A03.getWidth(), this.A03.getHeight(), Bitmap.Config.ARGB_8888);
            SurfaceView surfaceView = this.A03;
            PixelCopy.request(surfaceView, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC54149QxB(bitmapCreateBitmap, qqj, 3), surfaceView.getHandler());
        } catch (Throwable th) {
            qqj.A03(AbstractC50863Ofy.A0h("Failed to acquire bitmap", th));
        }
    }

    @Override // p000X.InterfaceC56017RuN
    public Bitmap B71() {
        return null;
    }

    @Override // p000X.InterfaceC56017RuN
    public View BNo() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56017RuN
    public boolean BVY() {
        SurfaceView surfaceView = this.A03;
        if (surfaceView != null) {
            this.A06 = true;
            SurfaceHolder holder = surfaceView.getHolder();
            if (holder.getSurface() != null && holder.getSurface().isValid()) {
                this.A02.surfaceCreated(holder);
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC56017RuN
    public boolean BYa() {
        C54043Qmt c54043Qmt = this.A05;
        return !c54043Qmt.A0H && this.A07 && c54043Qmt.A0F && this.A03.isAttachedToWindow();
    }

    @Override // p000X.InterfaceC56017RuN
    public void Cx9(C54043Qmt c54043Qmt) {
        this.A05 = c54043Qmt;
    }

    @Override // p000X.InterfaceC56017RuN
    public void CxA(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC56017RuN
    public void D5j(Matrix matrix) {
    }

    @Override // p000X.InterfaceC56017RuN
    public void D5l(boolean z) {
    }

    @Override // p000X.InterfaceC56017RuN
    public void D6b(View view) {
        if (!(view instanceof SurfaceView)) {
            throw AnonymousClass001.A0L("Camera view must be a SurfaceView");
        }
        this.A06 = false;
        SurfaceView surfaceView = (SurfaceView) view;
        this.A03 = surfaceView;
        surfaceView.addOnAttachStateChangeListener(this.A04);
        this.A03.getHolder().addCallback(this.A02);
    }

    @Override // p000X.InterfaceC56017RuN
    public Context getContext() {
        return this.A03.getContext();
    }

    @Override // p000X.InterfaceC56017RuN
    public int getHeight() {
        return this.A03.getHeight() > 0 ? this.A03.getHeight() : this.A00;
    }

    @Override // p000X.InterfaceC56017RuN
    public int getWidth() {
        return this.A03.getWidth() > 0 ? this.A03.getWidth() : this.A01;
    }

    @Override // p000X.InterfaceC56017RuN
    public void release() {
        this.A06 = false;
        SurfaceView surfaceView = this.A03;
        if (surfaceView != null) {
            surfaceView.removeOnAttachStateChangeListener(this.A04);
            this.A03.getHolder().removeCallback(this.A02);
        }
    }
}
