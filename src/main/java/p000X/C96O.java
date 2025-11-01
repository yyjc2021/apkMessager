package p000X;

import java.util.Arrays;

/* renamed from: X.96O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C96O {
    public final C1290065y A00;
    public final boolean A01;
    public final boolean A02;

    public C96O(C1290065y c1290065y, boolean z, boolean z2) {
        this.A02 = z2;
        this.A01 = z;
        this.A00 = c1290065y;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C96O)) {
            return false;
        }
        C96O c96o = (C96O) obj;
        return this.A02 == c96o.A02 && this.A01 == c96o.A01 && C24750yX.areEqual(this.A00, c96o.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A02), Boolean.valueOf(this.A01), true, true, this.A00});
    }
}
