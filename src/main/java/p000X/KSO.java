package p000X;

import android.media.MediaPlayer;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KSO implements Runnable {
    public static final String __redex_internal_original_name = "SongClipPlayer$periodicCallbackRunnable$1";
    public final /* synthetic */ C42113Jvg A00;

    public KSO(C42113Jvg c42113Jvg) {
        this.A00 = c42113Jvg;
    }

    @Override // java.lang.Runnable
    public void run() {
        C42113Jvg c42113Jvg = this.A00;
        MediaPlayer mediaPlayerA00 = C42113Jvg.A00(c42113Jvg);
        mediaPlayerA00.getDuration();
        mediaPlayerA00.getCurrentPosition();
        Iterator it = c42113Jvg.A09.iterator();
        while (it.hasNext()) {
            it.next();
        }
        C42113Jvg.A03(c42113Jvg, mediaPlayerA00.getDuration(), mediaPlayerA00.getCurrentPosition());
        c42113Jvg.A06.postDelayed(this, 200L);
    }
}
