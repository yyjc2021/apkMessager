package p000X;

import android.graphics.Rect;

/* renamed from: X.1qQ */
/* loaded from: classes2.dex */
public final class C40811qQ {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C40811qQ(Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
        if (i > i3) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i, i3, "Left must be less than or equal to right, left: ", ", right: "));
        }
        if (i2 > i4) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: "));
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
                C40811qQ c40811qQ = (C40811qQ) obj;
                if (this.A01 != c40811qQ.A01 || this.A03 != c40811qQ.A03 || this.A02 != c40811qQ.A02 || this.A00 != c40811qQ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A01 * 31) + this.A03) * 31) + this.A02) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Bounds");
        sbA0k.append(" { [");
        sbA0k.append(this.A01);
        sbA0k.append(',');
        sbA0k.append(this.A03);
        sbA0k.append(',');
        sbA0k.append(this.A02);
        sbA0k.append(',');
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("] }", sbA0k);
    }
}
