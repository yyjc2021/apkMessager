package p000X;

import android.media.MediaPlayer;

/* loaded from: classes6.dex */
public final class DDQ implements MediaPlayer.OnPreparedListener {

    /* renamed from: $t */
    public final int f1167$t;
    public final Object A00;

    public DDQ(Object obj, int i) {
        this.f1167$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        if (this.f1167$t != 0) {
            ((C23146Axx) this.A00).A01.start();
            return;
        }
        C74 c74 = (C74) this.A00;
        MediaPlayer mediaPlayer2 = c74.A00;
        if (mediaPlayer2 == null) {
            C24750yX.A0O("audioPlayer");
            throw C0RU.createAndThrow();
        }
        mediaPlayer2.start();
        C26198CYe c26198CYe = (C26198CYe) C273418w.A0D(c74.A07);
        C25869CHp c25869CHp = C25869CHp.A00;
        C24750yX.A0G(c25869CHp, 0);
        AbstractC22356AkH.A1U(c26198CYe.A03, c25869CHp);
    }
}
