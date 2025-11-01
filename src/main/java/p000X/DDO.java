package p000X;

import android.media.MediaPlayer;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DDO implements MediaPlayer.OnCompletionListener {

    /* renamed from: $t */
    public final int f1165$t;
    public final Object A00;

    @NeverInline
    public DDO(Object obj, int i) {
        this.f1165$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.f1165$t) {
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
                C26198CYe c26198CYe = (C26198CYe) C273418w.A0D(((C74) this.A00).A07);
                C25867CHn c25867CHn = C25867CHn.A00;
                C24750yX.A0G(c25867CHn, 0);
                AbstractC22356AkH.A1U(c26198CYe.A03, c25867CHn);
                break;
            case 2:
                C27258CrW c27258CrW = (C27258CrW) this.A00;
                c27258CrW.A01.reset();
                D9q d9q = c27258CrW.A02.A00;
                D3W d3w = (D3W) d9q.A0C.getValue();
                d3w.A00 = 0;
                D3W.A00(d3w);
                C273418w.A0C(d9q.A03).markerPoint(544418043, d9q.A00, "confirmation_question_shown");
                break;
        }
    }
}
