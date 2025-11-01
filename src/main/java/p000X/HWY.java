package p000X;

import com.facebook.video.player.RichVideoPlayer;

/* loaded from: classes8.dex */
public final class HWY implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayer$internalMountOrLoad$setStreamVolume$1";
    public final /* synthetic */ RichVideoPlayer A00;

    public HWY(RichVideoPlayer richVideoPlayer) {
        this.A00 = richVideoPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            RichVideoPlayer richVideoPlayer = this.A00;
            richVideoPlayer.A0m = Boolean.valueOf(AnonymousClass001.A1O(richVideoPlayer.A0E()));
        } catch (NullPointerException unused) {
            C09D c09d = new C09D(C09D.A01("RichVideoPlayer", "Failed to set mIsMinStreamVolume onLoad. Using default."));
            C6G0 c6g0A00 = C6G1.A00();
            RichVideoPlayer richVideoPlayer2 = this.A00;
            c6g0A00.A02(c09d, richVideoPlayer2.BNI());
            richVideoPlayer2.A0m = true;
        }
    }
}
