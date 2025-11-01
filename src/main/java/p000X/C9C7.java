package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* renamed from: X.9C7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9C7 extends AbstractC190668yN {
    public SurfaceTexture A02;
    public Surface A03;
    public QPw A04;
    public int A01 = 1;
    public int A00 = 1;

    public Surface A00() {
        release();
        QPw qPw = new QPw(new C53901QiH());
        this.A04 = qPw;
        int i = this.A01;
        int i2 = this.A00;
        qPw.A00(i, i2);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.A04.A00);
        this.A02 = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(i, i2);
        Surface surface = new Surface(this.A02);
        this.A03 = surface;
        return surface;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public boolean ADS(long j, long j2) {
        return false;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return null;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return "OffscreenOutput";
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return C8DT.A06;
    }

    @Override // p000X.InterfaceC22252AiY
    public void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        interfaceC22088AfV.DEL(A00(), this);
    }

    @Override // p000X.InterfaceC22252AiY
    public void destroy() {
        release();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getWidth() {
        return this.A01;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void release() {
        Surface surface = this.A03;
        if (surface != null) {
            surface.release();
            this.A03 = null;
        }
        SurfaceTexture surfaceTexture = this.A02;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.A02 = null;
        }
        QPw qPw = this.A04;
        if (qPw != null) {
            qPw.A01();
            this.A04 = null;
        }
        super.release();
    }
}
