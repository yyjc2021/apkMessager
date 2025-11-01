package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Eri, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31743Eri extends C0JW {
    public static final C31743Eri A01;
    public List A00;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        C31743Eri c31743Eri = new C31743Eri();
        c31743Eri.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c31743Eri;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31743Eri) && C24750yX.areEqual(this.A00, ((C31743Eri) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
