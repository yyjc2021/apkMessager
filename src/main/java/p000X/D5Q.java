package p000X;

import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D5Q {
    public final C32799FcA A00;
    public final C0K4 A01 = AnonymousClass016.A01(new C22386Akm(this, 23));

    public D5Q(C32799FcA c32799FcA) {
        this.A00 = c32799FcA;
    }

    public static D5Q A00(C32799FcA c32799FcA, InterfaceC36322HNx interfaceC36322HNx, ImmutableList immutableList) {
        c32799FcA.A05 = immutableList;
        c32799FcA.A03 = interfaceC36322HNx;
        return new D5Q(c32799FcA);
    }

    @NeverInline
    public final void A01() {
        C0K4 c0k4 = this.A01;
        if (!((Fragment) c0k4.getValue()).isAdded() || ((Fragment) c0k4.getValue()).isStateSaved()) {
            return;
        }
        AbstractC22352AkD.A1Q(c0k4.getValue());
    }

    public final void A02() {
        Window window;
        Dialog dialog = ((C09Z) this.A01.getValue()).mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setFlags(1024, 1024);
    }

    public final void A03() {
        C0X0 c0x0 = this.A00.A01;
        if (c0x0.A1S()) {
            return;
        }
        ((C09Z) this.A01.getValue()).A0x(c0x0, "bottom_sheet_fragment_tag");
    }
}
