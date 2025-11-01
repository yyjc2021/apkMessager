package p000X;

import android.graphics.Rect;

/* renamed from: X.2I0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2I0 {
    public boolean A00;
    public Rect A01;
    public final int A02;
    public final long A03;
    public final Rect A04;
    public final C2I0 A05;

    public C2I0(Rect rect, C2I0 c2i0, int i, long j, boolean z) {
        this.A03 = j;
        this.A02 = i;
        this.A04 = new Rect(rect);
        this.A05 = c2i0;
        this.A00 = z;
        if (c2i0 != null) {
            A01(this, c2i0);
        }
    }

    public static void A00(C2I0 c2i0) {
        if (c2i0.A01 == null) {
            c2i0.A01 = new Rect(c2i0.A04);
        }
    }

    public static void A01(C2I0 c2i0, C2I0 c2i02) {
        boolean z;
        if (c2i02 != null) {
            Rect rect = c2i0.A04;
            Rect rect2 = c2i02.A04;
            if (c2i0.A00) {
                c2i02.A00 = true;
                z = true;
            } else {
                z = false;
            }
            if (rect.top < rect2.top) {
                A00(c2i02);
                rect2.top = rect.top;
                z = true;
            }
            if (rect.bottom > rect2.bottom) {
                A00(c2i02);
                rect2.bottom = rect.bottom;
                z = true;
            }
            if (rect.left < rect2.left) {
                A00(c2i02);
                rect2.left = rect.left;
                z = true;
            }
            if (rect.right > rect2.right) {
                A00(c2i02);
                rect2.right = rect.right;
            } else if (!z) {
                return;
            }
            A01(c2i02, c2i02.A05);
        }
    }
}
