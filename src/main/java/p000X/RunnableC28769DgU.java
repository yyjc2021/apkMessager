package p000X;

import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;

/* renamed from: X.DgU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28769DgU implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$openMusicPicker$1";
    public final /* synthetic */ MusicPickerBottomSheetFragment A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public RunnableC28769DgU(MusicPickerBottomSheetFragment musicPickerBottomSheetFragment, NotesCreationFragment notesCreationFragment) {
        this.A00 = musicPickerBottomSheetFragment;
        this.A01 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A1c(AbstractC22355AkG.A0C(this.A01));
    }
}
