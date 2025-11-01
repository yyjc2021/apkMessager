package p000X;

import android.media.MediaPlayer;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DDN implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ D4F A00;
    public final /* synthetic */ Function0 A01;

    public DDN(D4F d4f, Function0 function0) {
        this.A01 = function0;
        this.A00 = d4f;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.A01.invoke();
        D4F.A00(this.A00);
    }
}
