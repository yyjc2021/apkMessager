package p000X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: X.03p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C059303p {
    public boolean A00;
    public boolean A01;
    public final BroadcastReceiver A02;
    public final IntentFilter A03;

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        sbA0l.append("Receiver{");
        sbA0l.append(this.A02);
        sbA0l.append(" filter=");
        sbA0l.append(this.A03);
        if (this.A01) {
            sbA0l.append(" DEAD");
        }
        return AnonymousClass001.A0e("}", sbA0l);
    }

    public C059303p(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.A03 = intentFilter;
        this.A02 = broadcastReceiver;
    }
}
