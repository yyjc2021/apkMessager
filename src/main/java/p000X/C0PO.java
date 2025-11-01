package p000X;

import android.graphics.Insets;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0PO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0PO {
    public static final C0PO A04 = new C0PO(0, 0, 0, 0);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0PO c0po = (C0PO) obj;
                if (this.A00 != c0po.A00 || this.A01 != c0po.A01 || this.A02 != c0po.A02 || this.A03 != c0po.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public static C0PO A00(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? A04 : new C0PO(i, i2, i3, i4);
    }

    public static C0PO A01(Insets insets) {
        return A00(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NeverInline
    public static C0PO A02(C0PO c0po, C0PO c0po2) {
        return A00(Math.max(c0po.A01, c0po2.A01), Math.max(c0po.A03, c0po2.A03), Math.max(c0po.A02, c0po2.A02), Math.max(c0po.A00, c0po2.A00));
    }

    public Insets A03() {
        return C0TR.A00(this.A01, this.A03, this.A02, this.A00);
    }

    public int hashCode() {
        return (((((this.A01 * 31) + this.A03) * 31) + this.A02) * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0z("Insets{left=", ", top=", ", right=", ", bottom=", '}', this.A01, this.A03, this.A02, this.A00);
    }

    public C0PO(int i, int i2, int i3, int i4) {
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }
}
