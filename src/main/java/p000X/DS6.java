package p000X;

import android.view.View;
import com.facebook.presence.note.music.lyrics.LyricsEntry;

/* loaded from: classes6.dex */
public final class DS6 implements S2B {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C81443qI A01;
    public final /* synthetic */ LyricsEntry A02;
    public final /* synthetic */ C25224Bsb A03;

    public DS6(C81443qI c81443qI, LyricsEntry lyricsEntry, C25224Bsb c25224Bsb, long j) {
        this.A02 = lyricsEntry;
        this.A01 = c81443qI;
        this.A03 = c25224Bsb;
        this.A00 = j;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        LyricsEntry lyricsEntry = this.A02;
        if (lyricsEntry != null) {
            C81433qH.A05(C81443qI.A00(this.A01), 28);
        }
        C25224Bsb c25224Bsb = this.A03;
        c25224Bsb.A0E.invoke(c25224Bsb.A06, Long.valueOf(this.A00), lyricsEntry);
        c25224Bsb.A0B.invoke();
    }
}
