package p000X;

import android.media.MediaPlayer;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* renamed from: X.KTu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42994KTu implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveVideoPlayerView$timeDetector$1";
    public final /* synthetic */ ImmersiveVideoPlayerView A00;

    public RunnableC42994KTu(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        this.A00 = immersiveVideoPlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        if (immersiveVideoPlayerView.getRootView() != null) {
            try {
                if (immersiveVideoPlayerView.A09 == C0RG.A0C) {
                    immersiveVideoPlayerView.getHandler().postDelayed(immersiveVideoPlayerView.A0G, 50L);
                    C0K4 c0k4 = immersiveVideoPlayerView.A0H;
                    int currentPosition = ((MediaPlayer) c0k4.getValue()).getCurrentPosition();
                    long j = immersiveVideoPlayerView.A05;
                    if (j >= 0) {
                        long j2 = immersiveVideoPlayerView.A04;
                        if (j2 < 0 || currentPosition < j2) {
                            return;
                        }
                        ((MediaPlayer) c0k4.getValue()).seekTo(j, immersiveVideoPlayerView.A03);
                    }
                }
            } catch (Exception e) {
                C18960nH.A0H("ImmersiveVideoPlayerView", "Time detector error. Did you forget to call AlphaMovieView's onPause in the containing fragment/activity?", e);
            }
        }
    }
}
