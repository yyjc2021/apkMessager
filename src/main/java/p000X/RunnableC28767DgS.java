package p000X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.DgS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28767DgS implements Runnable {
    public static final String __redex_internal_original_name = "MusicNotesSnippetEditorComponent$render$2$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C25224Bsb A01;

    public RunnableC28767DgS(C25224Bsb c25224Bsb, long j) {
        this.A01 = c25224Bsb;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strValueOf = String.valueOf(this.A01.A06.A01);
        int i = (int) this.A00;
        PlayerOrigin playerOrigin = PlayerOrigin.A0m;
        NotesMusicGrootComponent$Companion.A04(playerOrigin, strValueOf, i);
        NotesMusicGrootComponent$Companion.A03(playerOrigin, strValueOf);
    }
}
