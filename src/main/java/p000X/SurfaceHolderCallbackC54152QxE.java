package p000X;

import android.view.Surface;
import android.view.SurfaceHolder;

/* renamed from: X.QxE */
/* loaded from: classes10.dex */
public class SurfaceHolderCallbackC54152QxE implements SurfaceHolder.Callback {
    public Surface A00;
    public InterfaceC55869RrO A01;
    public C50968Oho A02;
    public InterfaceC55870RrP A03;

    public final void A03(Surface surface) {
        this.A00 = null;
        InterfaceC55870RrP interfaceC55870RrP = this.A03;
        if (interfaceC55870RrP != null) {
            interfaceC55870RrP.CYf(surface);
        }
        RunnableC54896RRv runnableC54896RRv = new RunnableC54896RRv(surface, this);
        C50968Oho c50968Oho = this.A02;
        if (!c50968Oho.A0e) {
            this.A01.Cn4(null);
            runnableC54896RRv.run();
            return;
        }
        boolean z = c50968Oho.A0A;
        InterfaceC55869RrO interfaceC55869RrO = this.A01;
        if (z) {
            interfaceC55869RrO.Cn4(new ROD(runnableC54896RRv));
        } else {
            interfaceC55869RrO.Cn4(runnableC54896RRv);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.A02.A0K) {
            this.A01.D6O(i2, i3);
        }
        InterfaceC55870RrP interfaceC55870RrP = this.A03;
        if (interfaceC55870RrP != null) {
            interfaceC55870RrP.CYZ(i, i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        C24750yX.A0G(surfaceHolder, 0);
        Surface surface = surfaceHolder.getSurface();
        C24750yX.A0C(surface);
        this.A00 = surface;
        this.A01.D56(surface);
        InterfaceC55870RrP interfaceC55870RrP = this.A03;
        if (interfaceC55870RrP != null) {
            interfaceC55870RrP.CYb(surface);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C24750yX.A0G(surfaceHolder, 0);
        Surface surface = surfaceHolder.getSurface();
        C24750yX.A0C(surface);
        A03(surface);
    }
}
