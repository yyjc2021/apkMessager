package p000X;

import android.media.MediaPlayer;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public final class A76 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ Function2 A00;

    public A76(Function2 function2) {
        this.A00 = function2;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return AnonymousClass001.A1U(this.A00.invoke(Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
