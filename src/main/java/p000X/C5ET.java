package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;

/* renamed from: X.5ET, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5ET {
    public static final void A00(Dialog dialog) {
        Window window;
        C24750yX.A0G(dialog, 0);
        Context context = dialog.getContext();
        while ((context instanceof ContextWrapper) && !(context instanceof InterfaceC161387h2)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!(context instanceof InterfaceC161387h2) || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setType(2038);
    }
}
