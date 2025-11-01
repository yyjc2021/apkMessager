package p000X;

import android.graphics.Point;

/* loaded from: classes10.dex */
public final class RTZ implements Runnable {
    public static final String __redex_internal_original_name = "FocusController$5";
    public final /* synthetic */ C52888PvA A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ float[] A02;

    public RTZ(C52888PvA c52888PvA, Integer num, float[] fArr) {
        this.A00 = c52888PvA;
        this.A02 = fArr;
        this.A01 = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC22015AeD interfaceC22015AeD = this.A00.A02;
        if (interfaceC22015AeD != null) {
            float[] fArr = this.A02;
            interfaceC22015AeD.C6Q(fArr != null ? new Point((int) fArr[0], (int) fArr[1]) : null, this.A01);
        }
    }
}
