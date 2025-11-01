package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* loaded from: classes10.dex */
public abstract class QRt {
    public InterfaceC56029Rua A00;
    public QSX A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;
    public final boolean A05;
    public volatile boolean A06;

    public QRt(boolean z, boolean z2) {
        this.A05 = z;
        this.A04 = z2;
        this.A03 = z ? AnonymousClass001.A0S() : null;
        this.A02 = AnonymousClass001.A0S();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Surface A00(QSX qsx) {
        C51849P6g c51849P6g = (C51849P6g) this;
        ((QRt) c51849P6g).A01 = qsx;
        boolean z = c51849P6g.A05;
        if (z && c51849P6g.A00 == null) {
            c51849P6g.A01.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC54161QxQ(c51849P6g, 6));
        }
        TextureView textureView = c51849P6g.A01;
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (z) {
            if (surfaceTexture == null) {
                c51849P6g.A03();
                surfaceTexture = textureView.getSurfaceTexture();
                if (surfaceTexture == null) {
                }
            }
        } else if (surfaceTexture == null) {
            throw AnonymousClass001.A0P("TextureView's SurfaceTexture is null. The TextureView either hasn't been attached to a window yet or it hasn't been initialized.");
        }
        return new Surface(surfaceTexture);
    }

    public final void A01() {
        if (this.A05) {
            synchronized (this.A02) {
                InterfaceC56029Rua interfaceC56029Rua = this.A00;
                if (interfaceC56029Rua != null) {
                    interfaceC56029Rua.CIw();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02() {
        Object obj = this.A03;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        if (this.A05) {
            synchronized (this.A02) {
                InterfaceC56029Rua interfaceC56029Rua = this.A00;
                if (interfaceC56029Rua != null) {
                    interfaceC56029Rua.CIv();
                }
            }
            synchronized (obj) {
                this.A06 = true;
                obj.notifyAll();
            }
            return;
        }
        synchronized (obj) {
        }
    }

    public final void A03() {
        Object obj = this.A03;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        synchronized (obj) {
            while (!this.A06) {
                try {
                    obj.wait(2000L);
                } catch (InterruptedException e) {
                    QSX qsx = this.A01;
                    if (qsx != null && qsx.A0a()) {
                        AnonymousClass001.A16();
                    }
                    throw AnonymousClass001.A0U(e);
                }
            }
        }
    }

    public boolean A04() {
        return AnonymousClass001.A1S(((C51849P6g) this).A01.getSurfaceTexture());
    }
}
