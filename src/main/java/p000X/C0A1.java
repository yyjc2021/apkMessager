package p000X;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0A1 */
/* loaded from: classes.dex */
public final class C0A1 {
    public static final C0A1 A01;
    public final C08290Eo A00;

    static {
        A01 = Build.VERSION.SDK_INT >= 30 ? C0A2.A00 : C08290Eo.A01;
    }

    public static C0PO A00(C0PO c0po, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, c0po.A01 - i);
        int iMax2 = Math.max(0, c0po.A03 - i2);
        int iMax3 = Math.max(0, c0po.A02 - i3);
        int iMax4 = Math.max(0, c0po.A00 - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? c0po : C0PO.A00(iMax, iMax2, iMax3, iMax4);
    }

    public static C0A1 A01(View view, WindowInsets windowInsets) {
        if (windowInsets == null) {
            C06D.A02(windowInsets);
            throw C0RU.createAndThrow();
        }
        C0A1 c0a1 = new C0A1(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            C0A1 c0a1A00 = AbstractC09630Lu.A00(view);
            C08290Eo c08290Eo = c0a1.A00;
            c08290Eo.A0G(c0a1A00);
            c08290Eo.A0F(view.getRootView());
        }
        return c0a1;
    }

    public WindowInsets A02() {
        C08290Eo c08290Eo = this.A00;
        if (c08290Eo instanceof C0NR) {
            return ((C0NR) c08290Eo).A04;
        }
        return null;
    }

    @NeverInline
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0A1) {
            return C0FU.A00(this.A00, ((C0A1) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        C08290Eo c08290Eo = this.A00;
        if (c08290Eo == null) {
            return 0;
        }
        return c08290Eo.hashCode();
    }

    public C0A1(WindowInsets windowInsets) {
        AbstractC09120Jb c09260Jr;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c09260Jr = new C0A2(this, windowInsets);
        } else if (i >= 29) {
            c09260Jr = new C08280En(this, windowInsets);
        } else {
            c09260Jr = new C09260Jr(this, windowInsets);
            c09260Jr.A00 = null;
        }
        this.A00 = c09260Jr;
    }

    public C0A1() {
        this.A00 = new C08290Eo(this);
    }
}
