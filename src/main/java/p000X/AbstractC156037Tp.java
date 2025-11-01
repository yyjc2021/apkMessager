package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;

/* renamed from: X.7Tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156037Tp {
    public static final void A00(Dialog dialog) {
        Window window;
        C24750yX.A0G(dialog, 0);
        Context context = dialog.getContext();
        C24750yX.A0C(context);
        while ((context instanceof ContextWrapper) && !(context instanceof InterfaceC161387h2)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!(context instanceof InterfaceC161387h2) || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setType(2038);
    }
}
