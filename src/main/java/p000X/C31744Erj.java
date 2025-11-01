package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Erj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31744Erj extends C0JW {
    public static final C31744Erj A01;
    public List A00;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        C31744Erj c31744Erj = new C31744Erj();
        c31744Erj.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c31744Erj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31744Erj) && C24750yX.areEqual(this.A00, ((C31744Erj) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
