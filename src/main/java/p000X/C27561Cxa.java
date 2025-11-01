package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cxa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27561Cxa {
    public Context A00;
    public Fragment A01;
    public LifecycleCoroutineScope A02;
    public FbUserSession A03;
    public C34631eO A04;
    public InterfaceC875145m A05;
    public C273418w A06;
    public C30296EHb A07;
    public MigColorScheme A08;
    public NotePromptResponse A09;
    public NoteViewerDataModel A0A;
    public EB5 A0B;
    public C22617Aoc A0C;
    public List A0D;
    public C0K4 A0E;
    public C0K4 A0F;
    public Function0 A0G;
    public boolean A0H;
    public boolean A0I;

    public static final void A00(C27561Cxa c27561Cxa, User user) {
        c27561Cxa.A01(null);
        ((C34156G9t) AbstractC272018e.A05(99174)).A00(c27561Cxa.A00, c27561Cxa.A03, user, "PromptResponseSelfConsumptionFragment");
    }

    public final void A01(Bundle bundle) {
        InterfaceC875145m interfaceC875145m = this.A05;
        if (interfaceC875145m.Baj()) {
            C0X0 parentFragmentManager = this.A01.getParentFragmentManager();
            if (bundle == null) {
                bundle = C18N.A0G();
            }
            parentFragmentManager.A1P("PromptResponseSelfConsumptionFragment", bundle);
            interfaceC875145m.Coh("PromptResponseSelfConsumptionFragment");
        }
    }
}
