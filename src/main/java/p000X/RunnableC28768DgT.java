package p000X;

import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;

/* renamed from: X.DgT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28768DgT implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$openMusicEditor$1";
    public final /* synthetic */ MusicNotesSnippetEditorFragment A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public RunnableC28768DgT(MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment, NotesCreationFragment notesCreationFragment) {
        this.A00 = musicNotesSnippetEditorFragment;
        this.A01 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment = this.A00;
        C0X0 childFragmentManager = this.A01.getChildFragmentManager();
        if (childFragmentManager == null || childFragmentManager.A0a("MusicNotesSnippetEditorComponent") != null) {
            return;
        }
        musicNotesSnippetEditorFragment.A0x(childFragmentManager, "MusicNotesSnippetEditorComponent");
    }
}
