package p000X;

import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.User;

/* renamed from: X.D3s, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27778D3s {
    public static final User A00(C23783BLo c23783BLo) {
        C1CP c1cpA0Z = AbstractC22364AkP.A0Z(c23783BLo, AbstractC22361AkM.A0p(c23783BLo, C23782BLn.class, -1848667369), ((C56662gH) C272118f.A01(16824)).A01());
        c1cpA0Z.A1f = AbstractC22362AkN.A1a(c23783BLo);
        return new User(c1cpA0Z);
    }

    public final NotePromptResponse A01(NotePrompt notePrompt, BLY bly) {
        String strA0m;
        String strA0k;
        HT4 ht4A0J;
        C23783BLo c23783BLo;
        C24750yX.A0G(notePrompt, 1);
        if (bly == null || (strA0m = bly.A0m()) == null || (strA0k = bly.A0k()) == null || (ht4A0J = C18N.A0J(bly, BLX.class, 106164915, 1242331372)) == null || (c23783BLo = (C23783BLo) ht4A0J.A0W(C23783BLo.class, 795697904, 2645995, 931936464)) == null) {
            return null;
        }
        return new NotePromptResponse(notePrompt, A00(c23783BLo), strA0k, Long.parseLong(strA0m), bly.getTimeValue(1932333101));
    }
}
