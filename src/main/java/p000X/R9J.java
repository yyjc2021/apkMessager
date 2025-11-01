package p000X;

import android.view.Surface;
import android.view.SurfaceControl;

/* loaded from: classes10.dex */
public final class R9J implements InterfaceC55543RkC {
    public Surface A00;
    public SurfaceControl A01;

    public R9J(Surface surface, SurfaceControl surfaceControl) {
        this.A01 = surfaceControl;
        this.A00 = surface;
    }

    public final Surface A00() {
        return this.A00;
    }

    public final SurfaceControl A01() {
        return this.A01;
    }

    public void A02() {
        Surface surface = this.A00;
        if (surface != null) {
            surface.release();
        }
        SurfaceControl surfaceControl = this.A01;
        if (surfaceControl != null) {
            surfaceControl.release();
        }
    }

    public R9J() {
        this(null, null);
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName(AbstractC165617oR.A0v(this)).setBufferSize(0, 0).build();
        C24750yX.A0C(surfaceControlBuild);
        this.A01 = surfaceControlBuild;
        this.A00 = new Surface(surfaceControlBuild);
    }
}
