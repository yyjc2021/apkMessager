package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;

/* renamed from: X.1r6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41171r6 {
    public final C0X0 A00;

    public C41171r6(C0X0 c0x0) {
        this.A00 = c0x0;
    }

    public void A00(int i, boolean z) {
        C0X0 c0x0 = this.A00;
        Fragment fragmentA0a = c0x0.A0a(((C0A7) c0x0.A0d(i)).A0A);
        if (fragmentA0a != null) {
            if (fragmentA0a.mUserVisibleHint != z) {
                fragmentA0a.setUserVisibleHint(z);
            }
            View view = fragmentA0a.mView;
            if (view != null) {
                int importantForAccessibility = view.getImportantForAccessibility();
                int i2 = z ? 1 : 4;
                if (importantForAccessibility != i2) {
                    view.setImportantForAccessibility(i2);
                }
            }
        }
    }
}
