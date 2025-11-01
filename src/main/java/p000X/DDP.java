package p000X;

import android.media.MediaPlayer;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DDP implements MediaPlayer.OnErrorListener {

    /* renamed from: $t */
    public final int f1166$t;
    public final Object A00;

    @NeverInline
    public DDP(Object obj, int i) {
        this.f1166$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.f1166$t) {
            case 0:
                C7JF c7jf = (C7JF) this.A00;
                MediaPlayer mediaPlayer2 = c7jf.A00;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                    c7jf.A00 = null;
                    break;
                }
                break;
            case 1:
                D4F.A00((D4F) this.A00);
                break;
            case 2:
                ((QP2) this.A00).A01();
                break;
            case 3:
                C27258CrW c27258CrW = (C27258CrW) this.A00;
                c27258CrW.A02.A00();
                c27258CrW.A01.reset();
                break;
            default:
                C41897JrI.A01((C41897JrI) this.A00);
                break;
        }
        return true;
    }
}
