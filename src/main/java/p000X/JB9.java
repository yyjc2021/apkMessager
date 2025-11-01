package p000X;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* loaded from: classes8.dex */
public final class JB9 {
    public Context A00;
    public DialogC39082Ift A01;
    public C40244J6h A02;

    public final DialogC39082Ift A00() {
        Window window;
        Context context = this.A00;
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context, 0);
        AbstractC41811Jo4.A02(context, dialogC39082Ift, this.A02);
        if (this.A02.A0O && (window = dialogC39082Ift.getWindow()) != null) {
            window.setFlags(1024, 1024);
        }
        return dialogC39082Ift;
    }

    public final void A01() {
        DialogC39082Ift dialogC39082Ift = this.A01;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.dismiss();
        }
    }

    public final void A02() {
        DialogC39082Ift dialogC39082Ift = this.A01;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            DialogC39082Ift dialogC39082IftA00 = A00();
            dialogC39082IftA00.A0F(false, false);
            this.A01 = dialogC39082IftA00;
        }
    }

    public final void A03(JB9 jb9, boolean z) {
        C24750yX.A0G(jb9, 0);
        DialogC39082Ift dialogC39082Ift = this.A01;
        if (dialogC39082Ift == null) {
            throw AnonymousClass001.A0P("update can only be applied to a dialog which has previously called FDSBottomSheet#show()");
        }
        this.A02 = jb9.A02;
        dialogC39082Ift.A0D(z);
        AbstractC41811Jo4.A02(this.A00, dialogC39082Ift, this.A02);
    }

    public final void A04(String str) {
        Window window;
        DialogC39082Ift dialogC39082Ift = this.A01;
        if (dialogC39082Ift == null || (window = dialogC39082Ift.getWindow()) == null || str == null || str.length() == 0) {
            return;
        }
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        View viewA00 = JD8.A00(decorView, str);
        if (viewA00 != null) {
            AbstractC49542Gf.A03(viewA00);
        }
    }

    public final boolean A05() {
        DialogC39082Ift dialogC39082Ift = this.A01;
        return dialogC39082Ift != null && dialogC39082Ift.isShowing();
    }
}
