package p000X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* renamed from: X.KTs */
/* loaded from: classes8.dex */
public final class RunnableC42992KTs implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveVideoPlayerView$addOnVideoRendererListener$1$onFirstFrameAvailable$1";
    public final /* synthetic */ ImmersiveVideoPlayerView A00;

    public RunnableC42992KTs(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        this.A00 = immersiveVideoPlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        InterfaceC44564Kyk interfaceC44564Kyk = immersiveVideoPlayerView.A07;
        if (interfaceC44564Kyk != null) {
            interfaceC44564Kyk.C6E(immersiveVideoPlayerView.A06);
        }
    }
}
