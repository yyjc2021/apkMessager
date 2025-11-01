package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public abstract class CDA extends CHM {
    public static final String __redex_internal_original_name = "M4aBaseInstallLayout";
    public final C0K4 A05 = AnonymousClass016.A01(C29681Dwa.A01(this, 4));
    public final C0K4 A06 = C29681Dwa.A00(C0RG.A0C, this, 5);
    public final C273418w A01 = C273318u.A00(66216);
    public final InterfaceC30053E6q A03 = new C28302DTw();
    public final EAN A04 = new DU0(this, 2);
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final Function1 A08 = new C29977E3s(this, 9);
    public final C0K4 A07 = AnonymousClass016.A01(C29681Dwa.A01(this, 6));
    public final InterfaceC30052E6p A02 = new C28300DTu(this, 3);

    @Override // p000X.CHM, p000X.AbstractC37359Hoh, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        dialogA0y.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(dialogA0y, 5));
        return dialogA0y;
    }
}
