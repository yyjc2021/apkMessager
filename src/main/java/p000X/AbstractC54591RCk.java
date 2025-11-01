package p000X;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink;

/* renamed from: X.RCk */
/* loaded from: classes10.dex */
public abstract class AbstractC54591RCk implements IRawVideoSink {
    public volatile int A01;
    public final long A00 = System.nanoTime();
    public volatile QYg A02 = QYg.A04;

    public void A00(boolean z) {
        if (this instanceof C51860P6t) {
            ((C51860P6t) this).A03 = z;
            return;
        }
        C51861P6u c51861P6u = (C51861P6u) this;
        c51861P6u.A0B = z;
        if (z) {
            c51861P6u.A05.A04.A05(c51861P6u, true);
        }
    }
}
