package p000X;

import java.util.List;

/* renamed from: X.BVl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23972BVl extends C0JW implements InterfaceC30045E6i {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23972BVl) {
                C23972BVl c23972BVl = (C23972BVl) obj;
                if (!C24750yX.areEqual(this.A01, c23972BVl.A01) || !C24750yX.areEqual(this.A00, c23972BVl.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + C18P.A05(this.A00);
    }
}
