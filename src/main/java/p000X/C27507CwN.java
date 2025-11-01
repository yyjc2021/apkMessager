package p000X;

import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.CwN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27507CwN {
    public boolean A00;
    public boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27507CwN(Note note) {
        boolean z;
        if (!AbstractC56632gB.A00(note.A0C) || note.A0H.length() <= 0) {
            z = false;
        } else {
            z = true;
            if (!note.A0O) {
            }
        }
        this.A01 = z;
        this.A00 = z;
    }

    public final void A00(String str) {
        if (this.A01) {
            NotesMusicGrootComponent$Companion.A00(PlayerOrigin.A0Q, str);
            this.A00 = false;
        }
    }
}
