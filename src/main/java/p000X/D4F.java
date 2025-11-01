package p000X;

import android.media.MediaPlayer;
import java.io.IOException;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D4F {
    public MediaPlayer A00;

    public static final void A00(D4F d4f) {
        MediaPlayer mediaPlayer = d4f.A00;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = d4f.A00;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        d4f.A00 = null;
    }

    public final void A01(String str, Function0 function0) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        A00(this);
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.A00 = mediaPlayer;
        mediaPlayer.setOnPreparedListener(new C42115Jvi(mediaPlayer, this, 0));
        mediaPlayer.setOnCompletionListener(new DDN(this, function0));
        mediaPlayer.setOnErrorListener(new DDP(this, 1));
        try {
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
