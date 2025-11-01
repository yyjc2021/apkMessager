package p000X;

import android.content.Context;

/* renamed from: X.OkU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51124OkU implements Runnable {
    public static final String __redex_internal_original_name = "PlaybackControllerImpl$unregisterHeadsetPlugReceiverAsync$1";
    public final /* synthetic */ C51056OjJ A00;

    public RunnableC51124OkU(C51056OjJ c51056OjJ) {
        this.A00 = c51056OjJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51056OjJ c51056OjJ = this.A00;
        Context context = c51056OjJ.A03;
        C08100Dq c08100Dq = c51056OjJ.A05;
        if (c08100Dq != null) {
            try {
                context.unregisterReceiver(c08100Dq);
            } catch (IllegalArgumentException | RuntimeException unused) {
            }
        }
    }
}
