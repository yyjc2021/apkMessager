package p000X;

import android.hardware.Camera;

/* renamed from: X.Qki, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53992Qki {
    public final int A00;
    public final int A01;
    public final int A02;

    public C53992Qki(Camera.Size size) {
        this(size.width, size.height);
    }

    public static int A00(C53992Qki c53992Qki) {
        return c53992Qki.A02 * c53992Qki.A01;
    }

    public static void A01(C53992Qki c53992Qki, StringBuilder sb) {
        sb.append(c53992Qki.A02);
        sb.append('x');
        sb.append(c53992Qki.A01);
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C53992Qki) {
                    C53992Qki c53992Qki = (C53992Qki) obj;
                    if (this.A02 != c53992Qki.A02 || this.A01 != c53992Qki.A01) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.A01;
        int i2 = this.A02;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public String toString() {
        return AbstractC10760Rg.A0B(this.A02, this.A01, "x");
    }

    public C53992Qki(int i, int i2) {
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i * i2;
    }
}
