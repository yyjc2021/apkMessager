package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;

/* loaded from: classes10.dex */
public final class R6Y implements InterfaceC55975Rtb {
    public InterfaceC56056Rv4 A00;
    public int A01;
    public volatile SurfaceTexture A03;
    public volatile InterfaceC55685Rmm A05;
    public volatile Boolean A07 = null;
    public volatile Pair A04 = null;
    public volatile EnumC52162Pdq A06 = null;
    public final SurfaceTexture.OnFrameAvailableListener A02 = new C51049OjB(this, 2);

    public void A00() {
        if (this.A03 == null) {
            AnonymousClass066.A04(this.A01 != 0);
            C18960nH.A0E("ar-session", "regular surface used");
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.A01);
            surfaceTexture.setOnFrameAvailableListener(this.A02);
            this.A03 = surfaceTexture;
        }
    }

    public void A01() {
        SurfaceTexture surfaceTexture = this.A03;
        this.A03 = null;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.A07 = null;
        this.A04 = null;
        this.A06 = null;
    }

    public void A02(Handler handler) {
        AnonymousClass066.A04(AnonymousClass001.A1N(this.A01));
        C18960nH.A0E("ar-session", "regular surface used - attach");
        SurfaceTexture surfaceTexture = this.A03;
        if (surfaceTexture != null) {
            surfaceTexture.detachFromGLContext();
            surfaceTexture.attachToGLContext(this.A01);
            surfaceTexture.setOnFrameAvailableListener(this.A02, handler);
            surfaceTexture.updateTexImage();
        }
    }

    @Override // p000X.InterfaceC55975Rtb
    public EnumC52162Pdq AtL() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void BKs(float[] fArr) {
        SurfaceTexture surfaceTexture = this.A03;
        AnonymousClass066.A00(surfaceTexture);
        surfaceTexture.getTransformMatrix(fArr);
    }

    @Override // p000X.InterfaceC55975Rtb
    public Boolean BaT() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void CZS(int i) {
        this.A01 = i;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void CZT() {
        this.A01 = 0;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        this.A05 = interfaceC55685Rmm;
    }

    @Override // p000X.InterfaceC55975Rtb
    public void DJR() {
        SurfaceTexture surfaceTexture = this.A03;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
            if (this.A04 == null) {
                long timestamp = getTimestamp();
                this.A04 = AbstractC50864Ofz.A0W(Long.valueOf(SystemClock.elapsedRealtimeNanos() - timestamp), AbstractC50863Ofy.A0J(timestamp));
            }
            if (this.A06 == null) {
                this.A06 = C53909QiR.A01(getTimestamp(), this.A07 == Boolean.TRUE);
            }
        }
    }

    @Override // p000X.InterfaceC55975Rtb
    public long getTimestamp() {
        SurfaceTexture surfaceTexture = this.A03;
        AnonymousClass066.A00(surfaceTexture);
        return surfaceTexture.getTimestamp();
    }
}
