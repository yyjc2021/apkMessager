package p000X;

import android.os.Build;
import android.view.DisplayCutout;

/* renamed from: X.0UL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UL {
    public final DisplayCutout A00;

    public C0PO A00() {
        return Build.VERSION.SDK_INT >= 30 ? C0PO.A01(C0UK.A00(this.A00)) : C0PO.A04;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C0FU.A00(this.A00, ((C0UL) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C0UL(DisplayCutout displayCutout) {
        this.A00 = displayCutout;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DisplayCutoutCompat{");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
