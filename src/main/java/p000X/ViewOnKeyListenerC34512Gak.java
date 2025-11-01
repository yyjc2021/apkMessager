package p000X;

import android.view.KeyEvent;
import android.view.View;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.messaging.users.displayname.EditDisplayNameEditText;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Gak */
/* loaded from: classes7.dex */
public final class ViewOnKeyListenerC34512Gak implements View.OnKeyListener {

    /* renamed from: $t */
    public final int f1797$t;
    public final Object A00;

    public ViewOnKeyListenerC34512Gak(Object obj, int i) {
        this.f1797$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        switch (this.f1797$t) {
            case 0:
                if (i == 66 && keyEvent.getAction() == 1) {
                    Function0 function0 = ((LJ1) this.A00).A05;
                    if (function0 == null) {
                        return true;
                    }
                    function0.invoke();
                    return true;
                }
                return false;
            case 1:
                if (i == 4 && keyEvent != null && (keyEvent.getAction() == 1 || keyEvent.getAction() == 0)) {
                    C30229EEa c30229EEa = (C30229EEa) this.A00;
                    C64492w3 c64492w3 = c30229EEa.A0L;
                    if (c64492w3 != null && C18N.A1X(C1CO.A08(), 36323887042024253L)) {
                        C64492w3.A06(c64492w3, true);
                    }
                    C30229EEa.A0P(c30229EEa, c30229EEa.A0f, false);
                    return true;
                }
                return false;
            case 2:
                if (i == 4 && keyEvent != null && (keyEvent.getAction() == 1 || keyEvent.getAction() == 0)) {
                    EVm eVm = (EVm) this.A00;
                    EL0 el0 = EVm.A0J;
                    C3JA c3ja = eVm.A00;
                    if (c3ja == null) {
                        return true;
                    }
                    c3ja.A00();
                    return true;
                }
                return false;
            default:
                if (keyEvent.getAction() == 0 && (i == 160 || i == 66 || i == 23)) {
                    EditDisplayNameEditText editDisplayNameEditText = (EditDisplayNameEditText) this.A00;
                    C33954Fyn c33954Fyn = editDisplayNameEditText.A02;
                    if (c33954Fyn != null) {
                        ChangeDisplayNameSettingsFragment.A01(c33954Fyn.A00);
                    }
                    C33954Fyn c33954Fyn2 = editDisplayNameEditText.A02;
                    if (c33954Fyn2 != null) {
                        ChangeDisplayNameSettingsFragment.A01(c33954Fyn2.A00);
                    }
                }
                return false;
        }
    }
}
