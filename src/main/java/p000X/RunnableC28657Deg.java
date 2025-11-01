package p000X;

import com.facebook.litho.LithoView;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;

/* renamed from: X.Deg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28657Deg implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$setInitialNoteText$1";
    public final /* synthetic */ NotesCreationFragment A00;

    public RunnableC28657Deg(NotesCreationFragment notesCreationFragment) {
        this.A00 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotesCreationFragment notesCreationFragment = this.A00;
        notesCreationFragment.A0O = true;
        LithoView lithoView = notesCreationFragment.A07;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C169037vG.A0D(lithoView.A0A, notesCreationFragment.A0T, notesCreationFragment.A0L);
    }
}
