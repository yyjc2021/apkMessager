package p000X;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* renamed from: X.0Vf */
/* loaded from: classes.dex */
public final class C11670Vf {
    public final AbstractC11620Va A00;

    @Deprecated
    public static C11670Vf A00(WindowInsetsController windowInsetsController) {
        return new C11670Vf(windowInsetsController);
    }

    public void A01(boolean z) {
        this.A00.A03(z);
    }

    public void A02(boolean z) {
        this.A00.A04(z);
    }

    public C11670Vf(View view, Window window) {
        C11490Un c11490Un = new C11490Un(view);
        this.A00 = Build.VERSION.SDK_INT >= 30 ? new C11650Vd(window, c11490Un, this) : new C11640Vc(window, c11490Un);
    }

    @Deprecated
    public C11670Vf(WindowInsetsController windowInsetsController) {
        this.A00 = new C11650Vd(windowInsetsController, new C11490Un(windowInsetsController), this);
    }
}
