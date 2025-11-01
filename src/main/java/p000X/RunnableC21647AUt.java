package p000X;

import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.AUt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21647AUt implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayer$internalMountOrLoad$delayedRunnable$1";
    public final /* synthetic */ RichVideoPlayer A00;
    public final /* synthetic */ C6J9 A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public RunnableC21647AUt(RichVideoPlayer richVideoPlayer, C6J9 c6j9, boolean z, boolean z2) {
        this.A00 = richVideoPlayer;
        this.A01 = c6j9;
        this.A03 = z;
        this.A02 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RichVideoPlayer richVideoPlayer = this.A00;
        C6J9 c6j9 = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        synchronized (richVideoPlayer) {
            RichVideoPlayer.A03(richVideoPlayer, c6j9, z, z2);
        }
    }
}
