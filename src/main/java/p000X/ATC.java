package p000X;

import com.facebook.video.player.RichVideoPlayer;

/* loaded from: classes5.dex */
public final class ATC implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayer$reload$runnable$1";
    public final /* synthetic */ RichVideoPlayer A00;
    public final /* synthetic */ C6J9 A01;

    public ATC(RichVideoPlayer richVideoPlayer, C6J9 c6j9) {
        this.A00 = richVideoPlayer;
        this.A01 = c6j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0Q(this.A01);
    }
}
