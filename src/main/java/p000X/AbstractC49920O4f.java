package p000X;

import android.app.Dialog;

/* renamed from: X.O4f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49920O4f implements C4LW {
    public boolean A00 = false;
    public DialogInterfaceOnDismissListenerC42105JvY A01;
    public NG4 A02;

    public AbstractC49920O4f(DialogInterfaceOnDismissListenerC42105JvY dialogInterfaceOnDismissListenerC42105JvY, NG4 ng4) {
        this.A02 = ng4;
        this.A01 = dialogInterfaceOnDismissListenerC42105JvY;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-866951695);
        if (!this.A00) {
            this.A00 = true;
            this.A02.A01(EnumC46650MKc.FETCHING_CANCELLED);
        }
        C0DX.A09(-676971551, iA03);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        DialogInterfaceOnDismissListenerC42105JvY dialogInterfaceOnDismissListenerC42105JvY = this.A01;
        Dialog dialog = dialogInterfaceOnDismissListenerC42105JvY.A00;
        if (dialog != null) {
            try {
                dialog.dismiss();
                dialogInterfaceOnDismissListenerC42105JvY.A00 = null;
            } catch (Exception unused) {
            }
        }
        NG4 ng4 = this.A02;
        ng4.A01(EnumC46650MKc.FETCHING_FAILED);
        ng4.A02(th);
        AbstractC165607oQ.A1D(((NCG) ng4.A05.get()).A00, 2132029133, 0);
        this.A00 = true;
    }
}
