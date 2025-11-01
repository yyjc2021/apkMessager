package p000X;

import com.facebook.presence.note.gif.drawer.NotesGIFSearchFragment;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;

/* renamed from: X.Def, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28656Def implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$openGIFSheet$1";
    public final /* synthetic */ NotesCreationFragment A00;

    public RunnableC28656Def(NotesCreationFragment notesCreationFragment) {
        this.A00 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotesGIFSearchFragment notesGIFSearchFragment = new NotesGIFSearchFragment();
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(this.A00);
        if (c0x0A0C.A0a("NotesGIFSearchFragment") == null && C0A8.A01(c0x0A0C)) {
            notesGIFSearchFragment.A0x(c0x0A0C, "NotesGIFSearchFragment");
        }
    }
}
