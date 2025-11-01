package p000X;

import android.view.WindowInsetsAnimation;
import redex.C$StoreFenceHelper;

/* renamed from: X.0VM */
/* loaded from: classes.dex */
public final class C0VM {
    public C0PO A00;
    public C0PO A01;

    public static C0VM A00(WindowInsetsAnimation.Bounds bounds) {
        C0VM c0vm = new C0VM();
        c0vm.A00 = C0VU.A02(bounds);
        c0vm.A01 = C0VU.A01(bounds);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0vm;
    }

    public WindowInsetsAnimation.Bounds A01() {
        return C0VU.A00(this);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Bounds{lower=");
        sbA0k.append(this.A00);
        sbA0k.append(" upper=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
