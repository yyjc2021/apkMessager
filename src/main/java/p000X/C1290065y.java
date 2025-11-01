package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.65y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1290065y {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C1290065y() {
        this.A02 = 0;
        this.A03 = 0;
        this.A00 = 0;
        this.A01 = 0;
    }

    @NeverInline
    public C1290065y(C1289965x c1289965x) {
        this.A02 = c1289965x.A02;
        this.A03 = c1289965x.A03;
        this.A00 = c1289965x.A00;
        this.A01 = c1289965x.A01;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1290065y)) {
            return false;
        }
        C1290065y c1290065y = (C1290065y) obj;
        return this.A02 == c1290065y.A02 && this.A03 == c1290065y.A03 && this.A00 == c1290065y.A00 && this.A01 == c1290065y.A01;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A00), Integer.valueOf(this.A01)});
    }
}
