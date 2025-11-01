package p000X;

import android.view.Window;

/* renamed from: X.LDv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44950LDv extends AbstractC49957O5u {
    @Override // p000X.LED
    public void DFI(Window window, Boolean bool, Integer num, Integer num2, boolean z, boolean z2) {
        C0Kh.A00(window, !z);
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        if (num2 != null) {
            window.setNavigationBarColor(num2.intValue());
        }
        C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
        boolean z3 = !z2;
        c11670Vf.A02(z3);
        c11670Vf.A01(z3);
    }
}
