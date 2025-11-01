package p000X;

import android.view.WindowManager;

/* renamed from: X.Hzf */
/* loaded from: classes8.dex */
public final class DialogC37889Hzf extends DialogC39082Ift {
    public C0NH A00;
    public L0J A01;

    @Override // p000X.DialogC39082Ift, p000X.AbstractDialogC37018HhD, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        L0J l0j = this.A01;
        if (l0j != null) {
            l0j.Bt5();
        }
        super.dismiss();
    }

    @Override // p000X.DialogC39082Ift, p000X.AbstractDialogC37018HhD, android.app.Dialog
    public void show() {
        try {
            A0F(false, false);
        } catch (WindowManager.BadTokenException e) {
            L0J l0j = this.A01;
            if (l0j != null) {
                l0j.BxF(null);
            }
            this.A00.DBH(AbstractC36439HSu.A0J("ZeroNativeTemplateBottomsheetDialog", "ZeroNativeTemplateBottomsheetDialog throw BadTokenException", e));
        }
    }
}
