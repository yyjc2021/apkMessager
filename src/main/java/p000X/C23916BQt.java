package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BQt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23916BQt extends C0JW {
    public static final C23916BQt A01;
    public List A00;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        C23916BQt c23916BQt = new C23916BQt();
        c23916BQt.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c23916BQt;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23916BQt) && C24750yX.areEqual(this.A00, ((C23916BQt) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
