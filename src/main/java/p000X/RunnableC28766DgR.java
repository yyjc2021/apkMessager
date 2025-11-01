package p000X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Timer;

/* renamed from: X.DgR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28766DgR implements Runnable {
    public static final String __redex_internal_original_name = "NotesSnippetPlayer$render$1$1";
    public final /* synthetic */ C1075453g A00;
    public final /* synthetic */ C24742Bkh A01;

    public RunnableC28766DgR(C1075453g c1075453g, C24742Bkh c24742Bkh) {
        this.A01 = c24742Bkh;
        this.A00 = c1075453g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24742Bkh c24742Bkh = this.A01;
        String str = c24742Bkh.A06;
        int i = (int) c24742Bkh.A01;
        PlayerOrigin playerOrigin = c24742Bkh.A03;
        NotesMusicGrootComponent$Companion.A04(playerOrigin, str, i);
        NotesMusicGrootComponent$Companion.A03(playerOrigin, str);
        Timer timer = (Timer) AbstractC22352AkD.A0m(this.A00);
        if (timer != null) {
            timer.schedule(new C28976Dju(c24742Bkh), c24742Bkh.A00);
        }
    }
}
