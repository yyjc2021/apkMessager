package p000X;

import android.media.MediaPlayer;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* renamed from: X.Jvi */
/* loaded from: classes8.dex */
public final class C42115Jvi implements MediaPlayer.OnPreparedListener {

    /* renamed from: $t */
    public final int f2298$t;
    public final Object A00;
    public final Object A01;

    public C42115Jvi(Object obj, Object obj2, int i) {
        this.f2298$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        switch (this.f2298$t) {
            case 0:
                ((MediaPlayer) this.A00).start();
                break;
            case 1:
                C41897JrI c41897JrI = (C41897JrI) this.A01;
                c41897JrI.A09 = true;
                AbstractC22352AkD.A1R(this.A00);
                c41897JrI.A04.invoke();
                break;
            default:
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A01;
                ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, C0RG.A01);
                InterfaceC44564Kyk interfaceC44564Kyk = immersiveVideoPlayerView.A07;
                if (interfaceC44564Kyk != null) {
                    interfaceC44564Kyk.Cdj();
                }
                ((MediaPlayer.OnPreparedListener) this.A00).onPrepared(mediaPlayer);
                break;
        }
    }
}
