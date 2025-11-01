package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.TFg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58434TFg {
    public final int A00;
    public final ImmutableList A01;

    public C58434TFg(TEn tEn) {
        ImmutableList immutableList = tEn.A01;
        C2N6.A07(immutableList, "pageViewItems");
        this.A01 = immutableList;
        this.A00 = tEn.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58434TFg) {
                C58434TFg c58434TFg = (C58434TFg) obj;
                if (!C24750yX.areEqual(this.A01, c58434TFg.A01) || this.A00 != c58434TFg.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A03(this.A01) * 31) + this.A00;
    }
}
