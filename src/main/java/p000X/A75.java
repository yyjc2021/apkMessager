package p000X;

import android.media.MediaPlayer;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class A75 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ Function0 A00;

    public A75(Function0 function0) {
        this.A00 = function0;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.A00.invoke();
    }
}
