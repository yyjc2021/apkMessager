package p000X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import java.util.TimerTask;

/* renamed from: X.Dju, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28976Dju extends TimerTask {
    public static final String __redex_internal_original_name = "NotesSnippetPlayer$render$1$1$run$$inlined$schedule$1";
    public final /* synthetic */ C24742Bkh A00;

    public C28976Dju(C24742Bkh c24742Bkh) {
        this.A00 = c24742Bkh;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C24742Bkh c24742Bkh = this.A00;
        NotesMusicGrootComponent$Companion.A00(c24742Bkh.A03, c24742Bkh.A06);
    }
}
