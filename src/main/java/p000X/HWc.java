package p000X;

import com.facebook.video.player.RichVideoPlayer;

/* loaded from: classes8.dex */
public final class HWc implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayer$onLayout$1";
    public final /* synthetic */ RichVideoPlayer A00;

    public HWc(RichVideoPlayer richVideoPlayer) {
        this.A00 = richVideoPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6IC c6ic = this.A00.A0B;
        if (c6ic != null) {
            c6ic.A0A(new C131926Iv());
        }
    }
}
