package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes10.dex */
public final class QPb {
    public Surface A00;
    public SurfaceTexture A01;
    public QPw A02;

    public final void A00() {
        Surface surface = this.A00;
        if (surface != null) {
            surface.release();
            this.A00 = null;
        }
        SurfaceTexture surfaceTexture = this.A01;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.A01 = null;
        }
        QPw qPw = this.A02;
        if (qPw != null) {
            qPw.A01();
            this.A02 = null;
        }
    }

    public final void A01(int i, int i2) {
        QPw qPw = new QPw(new C53901QiH());
        this.A02 = qPw;
        qPw.A00(i, i2);
        QPw qPw2 = this.A02;
        if (qPw2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(qPw2.A00);
        this.A01 = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(i, i2);
        this.A00 = new Surface(this.A01);
    }
}
