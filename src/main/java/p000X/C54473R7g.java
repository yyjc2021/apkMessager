package p000X;

import android.hardware.camera2.CaptureRequest;

/* renamed from: X.R7g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54473R7g implements InterfaceC55695Rmw {
    public final /* synthetic */ CaptureRequest.Builder A00;
    public final /* synthetic */ C52888PvA A01;
    public final /* synthetic */ C54482R7p A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ float[] A04;

    public C54473R7g(CaptureRequest.Builder builder, C52888PvA c52888PvA, C54482R7p c54482R7p, float[] fArr, boolean z) {
        this.A01 = c52888PvA;
        this.A02 = c54482R7p;
        this.A04 = fArr;
        this.A00 = builder;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC55695Rmw
    public void C6V(boolean z) {
        C52888PvA c52888PvA = this.A01;
        boolean z2 = c52888PvA.A0B;
        C54482R7p c54482R7p = this.A02;
        if (z2) {
            c52888PvA.A03(c54482R7p);
        } else {
            c54482R7p.A08 = null;
        }
        c52888PvA.A04(z ? C0RG.A0N : C0RG.A0Y, this.A04);
        if (c52888PvA.A0E) {
            return;
        }
        CaptureRequest.Builder builder = this.A00;
        Number number = (Number) builder.get(CaptureRequest.CONTROL_AE_MODE);
        if (number == null || number.intValue() != 1) {
            c52888PvA.A02(builder, c54482R7p, this.A03 ? 4000L : 2000L);
            return;
        }
        long j = this.A03 ? 4000L : 2000L;
        synchronized (c52888PvA) {
            CallableC55032RXu callableC55032RXu = new CallableC55032RXu(5, builder, c52888PvA, c54482R7p);
            c52888PvA.A00();
            c52888PvA.A0A = c52888PvA.A09.A02("monitor_auto_exposure", callableC55032RXu, j);
        }
    }
}
