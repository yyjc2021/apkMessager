package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.plugins.thread.threadsubtitledata.NotesThreadSubtitleData;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DUJ implements HOJ {

    /* renamed from: $t */
    public final int f1361$t;
    public final Object A00;

    public DUJ(Object obj, int i) {
        this.f1361$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HOJ
    public final void CHq(List list) {
        Object next;
        if (this.f1361$t == 0) {
            B4K b4k = (B4K) this.A00;
            FbUserSession fbUserSession = b4k.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            B4K.A01(fbUserSession, b4k);
            return;
        }
        NotesThreadSubtitleData notesThreadSubtitleData = (NotesThreadSubtitleData) this.A00;
        if (list == null) {
            if (notesThreadSubtitleData.A05.get()) {
                NotesThreadSubtitleData.A00(notesThreadSubtitleData);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (C24750yX.areEqual(((NoteWithUserInfo) next).A01.A17, AbstractC93734aB.A15(notesThreadSubtitleData.A02))) {
                    break;
                }
            }
        }
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) next;
        Note note = noteWithUserInfo != null ? noteWithUserInfo.A00 : null;
        if (notesThreadSubtitleData.A05.get()) {
            notesThreadSubtitleData.A03.A03(note, "note");
        }
    }
}
