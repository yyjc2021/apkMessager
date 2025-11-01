package p000X;

import java.util.Arrays;

/* renamed from: X.3kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78303kQ {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;

    public C78303kQ(int i, int i2, float f, float f2) {
        this.A03 = i;
        this.A02 = i2;
        this.A00 = f;
        this.A01 = f2;
        if (i <= 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (i2 <= 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C78303kQ)) {
                return false;
            }
            C78303kQ c78303kQ = (C78303kQ) obj;
            if (this.A03 != c78303kQ.A03 || this.A02 != c78303kQ.A02) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return ((this.A03 + 31) * 31) + this.A02;
    }

    public String toString() {
        String str = String.format(null, "%dx%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(this.A03), this.A02), 2));
        C24750yX.A0C(str);
        return str;
    }

    public C78303kQ(int i, int i2) {
        this(i, i2, 2048.0f, 0.6666667f);
    }
}
