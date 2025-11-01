package p000X;

import java.util.Arrays;

/* renamed from: X.J9f, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40310J9f {
    public int A00;
    public int A01;
    public int A02;

    public boolean equals(Object obj) {
        C40310J9f c40310J9f;
        return obj != null && (obj instanceof C40310J9f) && (c40310J9f = (C40310J9f) obj) != null && this.A02 == c40310J9f.A02 && this.A00 == c40310J9f.A00 && this.A01 == c40310J9f.A01;
    }

    public int hashCode() {
        return Arrays.hashCode(C18O.A1a(Integer.valueOf(this.A02), Integer.valueOf(this.A00), this.A01));
    }

    public String toString() {
        int i = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append("x");
        sbA0k.append(i2);
        sbA0k.append(", ");
        return AbstractC93734aB.A1A(sbA0k, i3);
    }
}
