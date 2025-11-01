package p000X;

import android.net.wifi.ScanResult;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.42D, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42D {
    public final InterfaceC17960lN A00;
    public final C0Js A01;
    public final long A02;

    public C42D(InterfaceC17960lN interfaceC17960lN, C0Js c0Js, long j) {
        this.A00 = interfaceC17960lN;
        this.A01 = c0Js;
        this.A02 = j;
    }

    public void A00(List list) {
        long j = this.A02;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ScanResult scanResult = (ScanResult) it.next();
                if (scanResult != null && j > 0) {
                    long jNow = this.A00.now() - scanResult.timestamp;
                    if (Math.abs(jNow) <= j) {
                        scanResult.timestamp = (this.A01.now() - jNow) * 1000;
                    }
                }
            }
        }
    }
}
