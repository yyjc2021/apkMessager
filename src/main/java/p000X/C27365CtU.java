package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;

/* renamed from: X.CtU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27365CtU {
    public Context A00;
    public C0X0 A01;
    public LifecycleCoroutineScope A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C273418w A05;
    public NotePrompt A06;
    public NoteViewerDataModel A07;
    public EB2 A08;
    public boolean A09;

    public static final void A00(C27365CtU c27365CtU, User user) {
        InterfaceC875145m interfaceC875145m = c27365CtU.A04;
        if (interfaceC875145m.Baj()) {
            interfaceC875145m.Coh("PromptConsumptionFragment");
        }
        ((C34156G9t) AbstractC272018e.A05(99174)).A00(c27365CtU.A00, c27365CtU.A03, user, C23346B4r.__redex_internal_original_name);
    }
}
