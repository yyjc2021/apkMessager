package p000X;

import java.util.Set;

/* renamed from: X.24p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C469324p extends CPT {
    public Set A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C469324p) {
                C469324p c469324p = (C469324p) obj;
                if (!C24750yX.areEqual(this.A00, c469324p.A00) || this.A01 != c469324p.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AbstractC56782gY.A02(this.A01);
    }
}
