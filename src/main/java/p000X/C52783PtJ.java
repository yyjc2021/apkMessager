package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* renamed from: X.PtJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52783PtJ {
    public BroadcastReceiver A00;
    public Context A01;
    public AudioManager A02;
    public Handler A03;
    public QEA A04;
    public volatile boolean A05;

    public synchronized void A00() {
        if (this.A05) {
            try {
                this.A01.unregisterReceiver(this.A00);
            } catch (Exception e) {
                if (!e.getMessage().contains("DeadSystemException")) {
                    throw e;
                }
            }
            this.A05 = false;
        }
    }
}
