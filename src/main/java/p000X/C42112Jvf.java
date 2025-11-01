package p000X;

import android.media.MediaPlayer;
import android.widget.ImageButton;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* renamed from: X.Jvf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42112Jvf implements MediaPlayer.OnCompletionListener {

    /* renamed from: $t */
    public final int f2296$t;
    public final Object A00;

    public C42112Jvf(Object obj, int i) {
        this.f2296$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
        switch (this.f2296$t) {
            case 0:
                ((QP2) this.A00).A00();
                break;
            case 1:
                C32380FDq c32380FDq = (C32380FDq) this.A00;
                ImageButton imageButton = c32380FDq.A02;
                C24750yX.A0F(imageButton);
                imageButton.setAlpha(0.0f);
                ImageButton imageButton2 = c32380FDq.A02;
                C24750yX.A0F(imageButton2);
                imageButton2.setVisibility(0);
                ImageButton imageButton3 = c32380FDq.A02;
                C24750yX.A0F(imageButton3);
                AbstractC36438HSt.A0W(imageButton3).start();
                break;
            case 2:
                ((C41897JrI) this.A00).A03.invoke();
                break;
            default:
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A00;
                InterfaceC44564Kyk interfaceC44564Kyk = immersiveVideoPlayerView.A07;
                if (interfaceC44564Kyk != null) {
                    interfaceC44564Kyk.CdZ();
                }
                long j = immersiveVideoPlayerView.A05;
                if (j >= 0 && immersiveVideoPlayerView.A04 == -1) {
                    C0K4 c0k4 = immersiveVideoPlayerView.A0H;
                    ((MediaPlayer) c0k4.getValue()).seekTo(j, immersiveVideoPlayerView.A03);
                    ((MediaPlayer) c0k4.getValue()).start();
                    break;
                } else {
                    ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, C0RG.A0N);
                    break;
                }
                break;
        }
    }
}
