package p000X;

import android.app.Dialog;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5v6 */
/* loaded from: classes4.dex */
public final class C125325v6 {
    public Dialog A00;
    public final C273418w A01 = C273518x.A00(16424);

    public void A00() {
        Dialog dialog = this.A00;
        if (dialog != null && dialog.isShowing()) {
            try {
                Dialog dialog2 = this.A00;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
            } catch (IllegalArgumentException e) {
                C78343kV.A03.A02("RtcUnableToCallDialogHelperImpl", "Error dismissing dialog.", e, C18N.A1Z());
            }
        }
        this.A00 = null;
    }

    public void A01(Context context, String str, String str2, boolean z) {
        String strA0t = str2;
        String strA0t2 = str;
        if (str == null) {
            strA0t2 = C18N.A0t(context, 2132035510);
        }
        if (str2 == null) {
            strA0t = C18N.A0t(context, 2132035517);
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        ((C1CI) this.A01.A00.get()).A06(new LB5(context, C1BN.A06(interfaceC90234Iy), this, strA0t2, strA0t, z));
    }
}
