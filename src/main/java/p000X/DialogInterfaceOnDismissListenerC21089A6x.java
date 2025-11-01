package p000X;

import android.content.DialogInterface;

/* renamed from: X.A6x, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnDismissListenerC21089A6x implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f716$t;
    public final Object A00;

    public DialogInterfaceOnDismissListenerC21089A6x(C8GS c8gs, int i) {
        this.f716$t = i;
        this.A00 = c8gs;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f716$t;
        C8GS c8gs = (C8GS) this.A00;
        if (i != 0) {
            c8gs.A00 = null;
        } else {
            C21064A0u.A00(c8gs.A01, (C21064A0u) C273418w.A0D(c8gs.A04), "avatar_upgrade_upsell_dismissed", "");
        }
    }
}
