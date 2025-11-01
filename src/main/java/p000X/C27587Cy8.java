package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;

/* renamed from: X.Cy8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27587Cy8 {
    public final /* synthetic */ BSc A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public C27587Cy8(BSc bSc, NotesCreationFragment notesCreationFragment) {
        this.A01 = notesCreationFragment;
        this.A00 = bSc;
    }

    public void A00() {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
        if (notesMentionsController == null) {
            C24750yX.A0O("mentionsController");
            throw C0RU.createAndThrow();
        }
        notesMentionsController.A04 = null;
        InterfaceC880948m interfaceC880948m = ((C32723Fa8) C273418w.A0D(notesMentionsController.A01)).A03;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        NotesCreationFragment.A06(BSc.A00(null, this.A00, null, 2015, false, false, false, false), notesCreationFragment);
    }

    public void A01(int i, String str) {
        C24750yX.A0G(str, 1);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
        if (notesMentionsController == null) {
            C24750yX.A0O("mentionsController");
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = notesCreationFragment.requireContext();
        LifecycleCoroutineScope lifecycleCoroutineScopeA0E = AbstractC22355AkG.A0E(notesCreationFragment);
        C29978E3t c29978E3tA00 = C29978E3t.A00(this.A00, notesCreationFragment, 40);
        C03R c03r = notesMentionsController.A04;
        if (c03r != null && AbstractC22357AkI.A04(c03r) == i) {
            C03R c03r2 = notesMentionsController.A04;
            if (C24750yX.areEqual(c03r2 != null ? c03r2.second : null, str)) {
                return;
            }
        }
        notesMentionsController.A04 = C18N.A17(Integer.valueOf(i), str);
        C32723Fa8 c32723Fa8 = (C32723Fa8) C273418w.A0D(notesMentionsController.A01);
        String strA0D = AbstractC18130li.A0D("@", str);
        AbstractC22357AkI.A1V(c32723Fa8.A03);
        c32723Fa8.A03 = AbstractC22353AkE.A16(AbstractC22353AkE.A14(), new C36187HIj(c32723Fa8, contextRequireContext, c29978E3tA00, strA0D, null, 3), lifecycleCoroutineScopeA0E);
    }
}
