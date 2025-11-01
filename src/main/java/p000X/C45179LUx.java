package p000X;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;

/* renamed from: X.LUx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45179LUx extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz {
    public ResultReceiver A00;
    public C48335MzV A01;

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onActivityCreated(Bundle bundle) {
        this.A01.A01 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("OPEN_IAB_DWELL_TIME", this.A01.A00());
        this.A00.send(0, bundleA0G);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onPause(boolean z) {
        this.A01.A02 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onResume() {
        C48335MzV c48335MzV = this.A01;
        long j = c48335MzV.A02;
        if (j != -1) {
            c48335MzV.A00 += SystemClock.elapsedRealtime() - j;
            c48335MzV.A02 = -1L;
        }
    }
}
