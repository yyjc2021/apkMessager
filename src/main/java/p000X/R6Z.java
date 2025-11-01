package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.os.SystemClock;
import android.util.Pair;

/* loaded from: classes10.dex */
public final class R6Z implements InterfaceC55975Rtb {
    public volatile SurfaceTexture A04;
    public volatile InterfaceC55685Rmm A06;
    public volatile Boolean A08;
    public volatile int A09;
    public volatile Pair A05 = null;
    public volatile EnumC52162Pdq A07 = null;
    public final Object A02 = AnonymousClass001.A0S();
    public int A00 = 0;
    public final SurfaceTexture.OnFrameAvailableListener A01 = new C51049OjB(this, 1);
    public final boolean A03 = true;

    public static SurfaceTexture A00(R6Z r6z) {
        SurfaceTexture surfaceTexture;
        SurfaceTexture surfaceTexture2 = r6z.A04;
        if (surfaceTexture2 != null) {
            return surfaceTexture2;
        }
        synchronized (r6z.A02) {
            surfaceTexture = r6z.A04;
            int i = r6z.A09;
            if (surfaceTexture == null) {
                surfaceTexture = new SurfaceTexture(i);
                r6z.A04 = surfaceTexture;
            }
            if (i != 0 && r6z.A03) {
                surfaceTexture.setOnFrameAvailableListener(r6z.A01);
            }
        }
        return surfaceTexture;
    }

    @Override // p000X.InterfaceC55975Rtb
    public EnumC52162Pdq AtL() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void BKs(float[] fArr) {
        SurfaceTexture surfaceTexture = this.A04;
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(fArr);
            if (this.A00 != 0) {
                Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
                Matrix.rotateM(fArr, 0, this.A00, 0.0f, 0.0f, 1.0f);
                Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
            }
        }
    }

    @Override // p000X.InterfaceC55975Rtb
    public Boolean BaT() {
        return this.A08;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void CZS(int i) {
        this.A09 = i;
        if (i != 0) {
            SurfaceTexture surfaceTexture = this.A04;
            if (surfaceTexture == null) {
                A00(this);
                return;
            }
            surfaceTexture.detachFromGLContext();
            surfaceTexture.attachToGLContext(i);
            if (this.A03) {
                surfaceTexture.setOnFrameAvailableListener(this.A01);
            }
            surfaceTexture.updateTexImage();
        }
    }

    @Override // p000X.InterfaceC55975Rtb
    public void CZT() {
        if (this.A04 != null) {
            synchronized (this.A02) {
                SurfaceTexture surfaceTexture = this.A04;
                this.A04 = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
        }
        this.A08 = null;
        this.A05 = null;
        this.A07 = null;
        this.A09 = 0;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        this.A06 = interfaceC55685Rmm;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void DJR() {
        SurfaceTexture surfaceTexture = this.A04;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
            if (this.A05 == null) {
                long timestamp = getTimestamp();
                this.A05 = AbstractC50864Ofz.A0W(Long.valueOf(SystemClock.elapsedRealtimeNanos() - timestamp), AbstractC50863Ofy.A0J(timestamp));
            }
            if (this.A07 == null) {
                this.A07 = C53909QiR.A01(getTimestamp(), C18O.A1W(this.A08, Boolean.TRUE));
            }
        }
    }

    @Override // p000X.InterfaceC55975Rtb
    public long getTimestamp() {
        SurfaceTexture surfaceTexture = this.A04;
        if (surfaceTexture != null) {
            return surfaceTexture.getTimestamp();
        }
        return 0L;
    }
}
