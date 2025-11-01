package p000X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: X.1TC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1TC {
    public boolean A00;
    public final long A01;
    public final BroadcastReceiver A02;
    public final IntentFilter A03;
    public final C1TB A04;

    public C1TC(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, C1TB c1tb, long j) {
        this.A03 = intentFilter;
        this.A02 = broadcastReceiver;
        this.A01 = j;
        this.A04 = c1tb;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        sbA0l.append("Receiver{");
        sbA0l.append(this.A02);
        sbA0l.append(" filter=");
        sbA0l.append(this.A03);
        sbA0l.append(" looperId=");
        sbA0l.append(this.A01);
        return C18O.A0n(sbA0l);
    }
}
