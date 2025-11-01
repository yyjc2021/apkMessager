package p000X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KLO implements InterfaceC44564Kyk {
    public final /* synthetic */ C27629Cyv A00;
    public final /* synthetic */ C37301Hmq A01;

    public KLO(C27629Cyv c27629Cyv, C37301Hmq c37301Hmq) {
        this.A01 = c37301Hmq;
        this.A00 = c27629Cyv;
    }

    @Override // p000X.InterfaceC44564Kyk
    public void C6E(EnumC39810IvH enumC39810IvH) {
    }

    @Override // p000X.InterfaceC44564Kyk
    public void CdZ() {
    }

    @Override // p000X.InterfaceC44564Kyk
    public void Cdj() throws IllegalStateException {
        C37301Hmq c37301Hmq = this.A01;
        Function1 function1 = c37301Hmq.A02;
        if (function1 != null) {
            function1.invoke(this.A00);
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView = c37301Hmq.A00;
        if (immersiveVideoPlayerView != null) {
            AbstractC36437HSs.A0V(immersiveVideoPlayerView).seekTo(1);
            immersiveVideoPlayerView.A07();
        }
    }

    @Override // p000X.InterfaceC44564Kyk
    public void Cdv() {
    }
}
