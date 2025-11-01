package p000X;

import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.2gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56812gb {
    public final List A00;
    public final List A01;

    public C56812gb(List list, List list2) {
        this.A00 = list;
        this.A01 = list2;
        boolean z = (list2 != null) ^ (list != null);
        if (z) {
            return;
        }
        Preconditions.checkArgument(z);
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56812gb) {
                C56812gb c56812gb = (C56812gb) obj;
                if (!C24750yX.areEqual(this.A00, c56812gb.A00) || !C24750yX.areEqual(this.A01, c56812gb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
