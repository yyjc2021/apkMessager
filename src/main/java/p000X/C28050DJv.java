package p000X;

import android.os.Bundle;

/* renamed from: X.DJv */
/* loaded from: classes6.dex */
public final class C28050DJv implements E9H {
    public final /* synthetic */ C08 A00;

    public C28050DJv(C08 c08) {
        this.A00 = c08;
    }

    @Override // p000X.E9H
    public void CeI() {
        C08 c08 = this.A00;
        Bundle bundle = c08.mArguments;
        if (bundle == null || !bundle.getBoolean("arg_should_redirect_to_creation") || c08.A02) {
            return;
        }
        c08.A02 = true;
        C07 c07 = ((B5K) c08).A02;
        if (c07 != null) {
            c07.A01(C2ON.A0A);
        }
    }

    @Override // p000X.E9H
    public void onBackPressed() {
        C08 c08 = this.A00;
        if (c08.A1X() != C2ON.A0d) {
            c08.A01.invoke();
            return;
        }
        C4CP c4cp = c08.A00;
        if (c4cp != null) {
            c4cp.AGS(EnumC680738j.MENU_TAB);
        }
    }
}
