package p000X;

import android.media.MediaPlayer;
import android.widget.VideoView;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* renamed from: X.Jvh */
/* loaded from: classes8.dex */
public final class C42114Jvh implements MediaPlayer.OnPreparedListener {

    /* renamed from: $t */
    public final int f2297$t;
    public final Object A00;

    public C42114Jvh(Object obj, int i) {
        this.f2297$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        switch (this.f2297$t) {
            case 0:
                C24750yX.A0G(mediaPlayer, 0);
                C32380FDq c32380FDq = (C32380FDq) this.A00;
                VideoView videoView = c32380FDq.A06;
                C24750yX.A0F(videoView);
                float fA04 = AbstractC36435HSq.A04(videoView);
                VideoView videoView2 = c32380FDq.A06;
                C24750yX.A0F(videoView2);
                float videoWidth = (mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight()) / AbstractC36436HSr.A04(videoView2, fA04);
                if (videoWidth < 1.0f) {
                    VideoView videoView3 = c32380FDq.A06;
                    C24750yX.A0F(videoView3);
                    videoView3.setScaleY(1.0f / videoWidth);
                    break;
                } else {
                    VideoView videoView4 = c32380FDq.A06;
                    C24750yX.A0F(videoView4);
                    videoView4.setScaleX(videoWidth);
                    break;
                }
            case 1:
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A00;
                if (immersiveVideoPlayerView.A0A) {
                    immersiveVideoPlayerView.getHandler().postDelayed(immersiveVideoPlayerView.A0F, 0L);
                    break;
                }
                break;
            default:
                ImmersiveVideoPlayerView immersiveVideoPlayerView2 = (ImmersiveVideoPlayerView) this.A00;
                AbstractC36441HSw.A0i(immersiveVideoPlayerView2);
                InterfaceC44564Kyk interfaceC44564Kyk = immersiveVideoPlayerView2.A07;
                if (interfaceC44564Kyk != null) {
                    interfaceC44564Kyk.Cdv();
                    break;
                }
                break;
        }
    }
}
