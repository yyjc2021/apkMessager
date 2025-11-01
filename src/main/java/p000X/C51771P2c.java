package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.P2c */
/* loaded from: classes10.dex */
public final class C51771P2c extends P38 implements InterfaceC56151Rwq, InterfaceC56052Rv0 {
    public final int A00;
    public final int A01;
    public final SurfaceHolder.Callback A02;
    public final TextureView.SurfaceTextureListener A03;
    public final C8F9 A04;
    public volatile int A05;
    public volatile int A06;
    public volatile View A07;
    public volatile C53777Qau A08;

    public C51771P2c(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A03 = new TextureViewSurfaceTextureListenerC54161QxQ(this, 1);
        this.A02 = new SurfaceHolderCallbackC54153QxF(this, 0);
        this.A04 = AbstractC50863Ofy.A0U();
        QSt qSt = InterfaceC56052Rv0.A01;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) this).A00;
        this.A01 = AnonymousClass001.A01(InterfaceC56103Rvt.A03(qSt, interfaceC56103Rvt2, 0));
        this.A00 = AnonymousClass001.A01(InterfaceC56103Rvt.A03(InterfaceC56052Rv0.A00, interfaceC56103Rvt2, 0));
        View view = (View) interfaceC56103Rvt2.Afr(QDK.A03);
        D3T(view == null ? (View) interfaceC56103Rvt2.Afr(QDK.A02) : view);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.P2c) */
    public static synchronized void A00(C51771P2c c51771P2c) {
        synchronized (c51771P2c) {
            View view = c51771P2c.A07;
            c51771P2c.A07 = null;
            if (view instanceof TextureView) {
                ((TextureView) view).setSurfaceTextureListener(null);
            } else if (view instanceof SurfaceView) {
                ((SurfaceView) view).getHolder().removeCallback(c51771P2c.A02);
            }
            C53777Qau c53777Qau = c51771P2c.A08;
            c51771P2c.A08 = null;
            if (c53777Qau != null) {
                A01(c51771P2c, c53777Qau);
                c53777Qau.A01();
            }
        }
    }

    public static void A01(C51771P2c c51771P2c, C53777Qau c53777Qau) {
        List list = c51771P2c.A04.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC55933Rsk) list.get(i)).CMC(c53777Qau);
        }
    }

    public static void A02(C51771P2c c51771P2c, C53777Qau c53777Qau, int i, int i2) {
        List list = c51771P2c.A04.A00;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((InterfaceC55933Rsk) list.get(i3)).CMD(c53777Qau, i, i2);
        }
    }

    @Override // p000X.InterfaceC56151Rwq
    public void A7M(InterfaceC55933Rsk interfaceC55933Rsk) {
        if (this.A04.A01(interfaceC55933Rsk)) {
            if (this.A07 != null) {
                interfaceC55933Rsk.CMH(this.A07);
            }
            C53777Qau c53777Qau = this.A08;
            if (c53777Qau != null) {
                interfaceC55933Rsk.CMB(c53777Qau);
                int i = this.A06;
                int i2 = this.A05;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                interfaceC55933Rsk.CMD(c53777Qau, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC56151Rwq
    public View AgC() {
        return B7A();
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56151Rwq.A00;
    }

    @Override // p000X.InterfaceC56151Rwq
    public void B6w(R2P r2p) {
        IllegalStateException illegalStateExceptionA0P;
        Surface surfaceA00;
        View view = this.A07;
        if (view instanceof TextureView) {
            try {
                R2P.A00((TextureView) view, r2p, view.getWidth(), view.getHeight());
                return;
            } catch (Throwable th) {
                illegalStateExceptionA0P = AbstractC50863Ofy.A0h("Failed to acquire bitmap", th);
            }
        } else {
            C53777Qau c53777Qau = this.A08;
            if (c53777Qau == null || (surfaceA00 = c53777Qau.A00()) == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Preview view or surface is null");
            } else {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.A06, this.A05, Bitmap.Config.ARGB_8888);
                    PixelCopy.request(surfaceA00, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC54149QxB(bitmapCreateBitmap, r2p, 1), ((P35) ((InterfaceC56157Rww) ((P38) this).A00.AfK(InterfaceC56157Rww.A00))).A00);
                    return;
                } catch (Throwable th2) {
                    illegalStateExceptionA0P = AbstractC50863Ofy.A0h("Failed to acquire bitmap", th2);
                }
            }
        }
        r2p.BtV(illegalStateExceptionA0P);
    }

    @Override // p000X.InterfaceC56151Rwq
    public synchronized View B7A() {
        if (this.A07 == null) {
            throw AnonymousClass001.A0P("Preview view is null when invoking getPreviewView()");
        }
        return this.A07;
    }

    @Override // p000X.InterfaceC56151Rwq
    public boolean BRk() {
        return this.A07 != null;
    }

    @Override // p000X.InterfaceC56151Rwq
    public void CpQ(InterfaceC55933Rsk interfaceC55933Rsk) {
        this.A04.A02(interfaceC55933Rsk);
    }

    @Override // p000X.InterfaceC56151Rwq
    public synchronized void D3T(View view) {
        if (this.A07 != view) {
            A00(this);
            this.A07 = view;
            Iterator it = this.A04.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55933Rsk) it.next()).CMH(this.A07);
            }
            if (view instanceof SurfaceView) {
                SurfaceView surfaceView = (SurfaceView) view;
                SurfaceHolder holder = surfaceView.getHolder();
                SurfaceHolder.Callback callback = this.A02;
                holder.addCallback(callback);
                SurfaceHolder holder2 = surfaceView.getHolder();
                if (holder2.getSurface() != null && holder2.getSurface().isValid()) {
                    callback.surfaceCreated(holder2);
                    Rect surfaceFrame = holder2.getSurfaceFrame();
                    AnonymousClass066.A00(surfaceFrame);
                    int i = surfaceFrame.right - surfaceFrame.left;
                    int i2 = surfaceFrame.bottom - surfaceFrame.top;
                    if (i > 0 && i2 > 0) {
                        callback.surfaceChanged(holder2, -1, i, i2);
                    }
                }
            } else if (view instanceof TextureView) {
                TextureView textureView = (TextureView) view;
                TextureView.SurfaceTextureListener surfaceTextureListener = this.A03;
                textureView.setSurfaceTextureListener(surfaceTextureListener);
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                if (surfaceTexture != null && width > 0 && height > 0) {
                    surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, width, height);
                }
            }
        }
    }
}
