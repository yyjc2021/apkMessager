package p000X;

import android.app.Dialog;
import android.content.DialogInterface;
import com.facebook.litho.LithoView;

/* renamed from: X.JvT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42100JvT implements DialogInterface.OnDismissListener {
    public Dialog A00;
    public LithoView A01;
    public C40826JUd A02;
    public J63 A03;

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Dialog dialog = this.A00;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.A00 = null;
        }
        this.A01 = null;
        C40826JUd c40826JUd = this.A02;
        C40826JUd.A00(c40826JUd, C0RG.A0C);
        c40826JUd.A09 = null;
    }
}
