package p000X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* renamed from: X.KTr */
/* loaded from: classes8.dex */
public final class RunnableC42991KTr implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPreviewView$startVideoIntro$2";
    public final /* synthetic */ C37307Hn3 A00;

    public RunnableC42991KTr(C37307Hn3 c37307Hn3) {
        this.A00 = c37307Hn3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00.A05;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A07();
        }
    }
}
