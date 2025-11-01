package p000X;

import android.os.Bundle;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;

/* renamed from: X.Cuq */
/* loaded from: classes6.dex */
public final class C27423Cuq {
    public final void A00(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, EnumC81683qh enumC81683qh, InterfaceC875145m interfaceC875145m, Note note, boolean z) {
        C24750yX.A0G(interfaceC875145m, 0);
        NotesCreationFragment notesCreationFragment = new NotesCreationFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("entrypoint_key", enumC81683qh);
        bundleA0G.putSerializable("original_entrypoint_key", enumC131656Hr);
        bundleA0G.putSerializable("action_context_entrypoint_key", enumC81693qi);
        bundleA0G.putParcelable("copied_note_key", AbstractC08260Ek.A00(note));
        bundleA0G.putBoolean("is_moods_note_entrypoint_key", z);
        notesCreationFragment.setArguments(bundleA0G);
        AbstractC22352AkD.A19(notesCreationFragment, interfaceC875145m, "NotesCreationFragment");
    }
}
