package p000X;

import android.app.Dialog;

/* renamed from: X.M8c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46488M8c extends C3CR {
    public final /* synthetic */ Dialog A00;
    public final /* synthetic */ OCZ A01;

    public C46488M8c(Dialog dialog, OCZ ocz) {
        this.A01 = ocz;
        this.A00 = dialog;
    }

    @Override // p000X.C3CR
    public final void A00() {
        M8U m8u = this.A01.A01;
        m8u.A01.set(null);
        m8u.A07();
        Dialog dialog = this.A00;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
