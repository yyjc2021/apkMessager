package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BQy */
/* loaded from: classes6.dex */
public final class C23921BQy extends C0JW {
    public static final C23921BQy A02;
    public int A00;
    public List A01;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C23921BQy c23921BQy = new C23921BQy();
        c23921BQy.A01 = c17700kr;
        c23921BQy.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c23921BQy;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23921BQy) {
                C23921BQy c23921BQy = (C23921BQy) obj;
                if (!C24750yX.areEqual(this.A01, c23921BQy.A01) || this.A00 != c23921BQy.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }
}
