package p000X;

import android.view.Surface;

/* loaded from: classes10.dex */
public final class R3C implements InterfaceC22088AfV {
    public final /* synthetic */ R6G A00;

    public R3C(R6G r6g) {
        this.A00 = r6g;
    }

    @Override // p000X.InterfaceC22088AfV
    public void DEL(Surface surface, InterfaceC22252AiY interfaceC22252AiY) {
        C24750yX.A0G(surface, 1);
        R6G r6g = this.A00;
        InterfaceC22252AiY interfaceC22252AiY2 = r6g.A05;
        synchronized (interfaceC22252AiY2) {
            InterfaceC55992Rtt interfaceC55992Rtt = r6g.A0F;
            if (interfaceC55992Rtt != null) {
                interfaceC22252AiY2.BTf(surface, interfaceC55992Rtt.Akx());
                r6g.A0G = true;
            }
        }
    }

    @Override // p000X.InterfaceC22088AfV
    public void DEM(InterfaceC22252AiY interfaceC22252AiY) {
        R6G r6g = this.A00;
        synchronized (r6g.A05) {
            r6g.A0G = false;
        }
    }
}
