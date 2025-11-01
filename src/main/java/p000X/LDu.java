package p000X;

import android.os.Build;
import android.view.Window;

/* loaded from: classes9.dex */
public final class LDu {
    public static final /* synthetic */ LDu A00 = new LDu();

    public static final C44952LDx A00() {
        int i = Build.VERSION.SDK_INT;
        return i >= 30 ? new LE2() : i >= 29 ? new C44954LDz() : new C44952LDx();
    }

    public final void A01(Window window, Boolean bool, Boolean bool2, Integer num, Integer num2, boolean z) {
        boolean zBooleanValue = bool != null ? bool.booleanValue() : AnonymousClass001.A1P(window.getDecorView().getResources().getConfiguration().uiMode & 48, 32);
        C44952LDx c44952LDxA00 = A00();
        c44952LDxA00.DFI(window, bool2, num, num2, z, zBooleanValue);
        c44952LDxA00.A00(window, z);
    }
}
