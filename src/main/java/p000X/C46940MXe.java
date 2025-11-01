package p000X;

import android.content.BroadcastReceiver;
import android.content.Intent;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.MXe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46940MXe {
    public BroadcastReceiver.PendingResult A00;
    public Intent A01;
    public ScheduledFuture A02;
    public boolean A03;

    public final synchronized void A00() {
        if (!this.A03) {
            BroadcastReceiver.PendingResult pendingResult = this.A00;
            pendingResult.finish();
            AsyncBroadcastReceiverObserver.finish(pendingResult);
            this.A02.cancel(false);
            this.A03 = true;
        }
    }
}
