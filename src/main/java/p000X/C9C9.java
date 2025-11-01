package p000X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* renamed from: X.9C9, reason: invalid class name */
/* loaded from: classes5.dex */
public class C9C9 extends AbstractC190668yN implements SurfaceHolder.Callback {
    public SurfaceView A00;
    public C8DT A01;
    public InterfaceC22088AfV A02;
    public volatile Surface A03;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean ADS(long j, long j2) {
        boolean z;
        if (!super.ADS(j, j2) || this.A03 == null) {
            z = false;
        } else {
            z = true;
            if (!this.A03.isValid()) {
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return null;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return this instanceof C9C8 ? "OrientationLockedSurfaceOutput" : "SurfaceViewOutput";
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return this instanceof C9C8 ? C8DT.A06 : this.A01;
    }

    @Override // p000X.InterfaceC22252AiY
    public synchronized void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        this.A02 = interfaceC22088AfV;
        SurfaceView surfaceView = this.A00;
        surfaceView.getHolder().addCallback(this);
        this.A03 = surfaceView.getHolder().getSurface();
        if (this.A03 != null && this.A03.isValid()) {
            this.A02.DEL(this.A03, this);
        }
    }

    @Override // p000X.InterfaceC22252AiY
    public synchronized void destroy() {
        release();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized int getHeight() {
        int height;
        height = super.getHeight();
        if (height <= 0) {
            height = this.A00.getHeight();
        }
        return height;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized int getWidth() {
        int width;
        width = super.getWidth();
        if (width <= 0) {
            width = this.A00.getWidth();
        }
        return width;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public synchronized void release() {
        super.release();
        this.A02 = null;
        this.A03 = null;
        this.A00.getHolder().removeCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public synchronized void surfaceCreated(SurfaceHolder surfaceHolder) {
        InterfaceC22088AfV interfaceC22088AfV;
        if (this.A03 != null && (interfaceC22088AfV = this.A02) != null) {
            interfaceC22088AfV.DEM(this);
        }
        this.A03 = surfaceHolder.getSurface();
        InterfaceC22088AfV interfaceC22088AfV2 = this.A02;
        if (interfaceC22088AfV2 != null) {
            interfaceC22088AfV2.DEL(this.A03, this);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public synchronized void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        InterfaceC22088AfV interfaceC22088AfV = this.A02;
        if (interfaceC22088AfV != null) {
            interfaceC22088AfV.DEM(this);
        }
        AbstractC51048OjA abstractC51048OjA = super.A01;
        if (abstractC51048OjA != null) {
            abstractC51048OjA.A02();
            super.A01 = null;
        }
        this.A03 = null;
    }
}
