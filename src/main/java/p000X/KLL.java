package p000X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* loaded from: classes8.dex */
public final class KLL implements InterfaceC44390Kvt {
    public final /* synthetic */ C37307Hn3 A00;

    public KLL(C37307Hn3 c37307Hn3) {
        this.A00 = c37307Hn3;
    }

    @Override // p000X.InterfaceC44390Kvt
    public void BqM(boolean z) {
        C37307Hn3 c37307Hn3 = this.A00;
        ImmersiveVideoPlayerView immersiveVideoPlayerView = c37307Hn3.A05;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A08(z);
        }
        C41897JrI c41897JrI = c37307Hn3.A04;
        if (c41897JrI != null) {
            c41897JrI.A04(z);
        }
    }
}
