package p000X;

import java.util.Arrays;

/* renamed from: X.6OA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OA {
    public final float A00;
    public final long A01;
    public final long A02;

    public C6OA(float f, long j, long j2) {
        this.A02 = j2;
        this.A00 = f;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6OA) {
                C6OA c6oa = (C6OA) obj;
                if (this.A02 != c6oa.A02 || this.A00 != c6oa.A00 || this.A01 != c6oa.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A02), Float.valueOf(this.A00), Long.valueOf(this.A01)});
    }
}
