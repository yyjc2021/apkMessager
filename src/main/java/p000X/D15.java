package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D15 {
    public static final void A00(Fragment fragment, EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, EnumC81683qh enumC81683qh, Note note, Function0 function0, Function0 function02, boolean z) {
        fragment.getParentFragmentManager().A1M(new DG6(function0, 20), fragment, "creation_result_key");
        fragment.getParentFragmentManager().A1M(new DG6(function02, 21), fragment, "cancel_result_key");
        NotesCreationFragment.A0f.A00(enumC81693qi, enumC131656Hr, enumC81683qh, AbstractC22356AkH.A0J(fragment), note, z);
    }
}
