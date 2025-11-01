package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.p096ui.nux.controller.NotesNuxController;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPU extends AbstractC878046y {
    public static final NotesNuxController A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        NotesNuxController notesNuxController = new NotesNuxController();
        notesNuxController.A00 = fbUserSessionA0A;
        notesNuxController.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 148199);
        notesNuxController.A02 = AbstractC29061Hl.A02(fbUserSessionA0A, 148200);
        notesNuxController.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 99695);
        notesNuxController.A03 = AbstractC22354AkF.A0P();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return notesNuxController;
    }
}
