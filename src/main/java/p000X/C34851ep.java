package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.1ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34851ep {
    public final List A00;
    public final List A01;

    public C34851ep(List list, List list2) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
        this.A01 = list2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C34851ep c34851ep = (C34851ep) obj;
                if (!C24750yX.areEqual(this.A00, c34851ep.A00) || !C24750yX.areEqual(this.A01, c34851ep.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01});
    }
}
