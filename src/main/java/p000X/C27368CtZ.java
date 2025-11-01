package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;

/* renamed from: X.CtZ */
/* loaded from: classes6.dex */
public final class C27368CtZ {
    public Context A00;
    public InputMethodManager A01;
    public Fragment A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C273418w A05;
    public MigColorScheme A06;
    public NotePrompt A07;
    public DUN A08;
    public String A09;
    public C0K4 A0A;

    public static final void A00(Bundle bundle, C27368CtZ c27368CtZ) {
        IBinder windowToken;
        Fragment fragment = c27368CtZ.A02;
        View view = fragment.mView;
        if (view == null || (windowToken = view.getWindowToken()) == null) {
            return;
        }
        c27368CtZ.A01.hideSoftInputFromWindow(windowToken, 0);
        InterfaceC875145m interfaceC875145m = c27368CtZ.A04;
        if (interfaceC875145m.Baj()) {
            C0X0 parentFragmentManager = fragment.getParentFragmentManager();
            if (bundle == null) {
                bundle = C18N.A0G();
            }
            parentFragmentManager.A1P("PromptResponseCreationFragment", bundle);
            interfaceC875145m.Coh("PromptResponseCreationFragment");
        }
    }
}
