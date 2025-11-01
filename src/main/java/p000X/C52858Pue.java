package p000X;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Pue, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52858Pue {
    public C51764P1g A00;
    public String A01;
    public boolean A02;

    public final long A00() {
        long jA01 = this.A00.A01(TimeUnit.MICROSECONDS);
        if (jA01 < 0) {
            return Long.MAX_VALUE;
        }
        return jA01;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A01, ((C52858Pue) obj).A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01});
    }
}
