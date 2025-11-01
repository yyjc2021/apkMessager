package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lpv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46090Lpv extends C0JW {
    public C44961LEk A00;

    @NeverInline
    public C46090Lpv(C44961LEk c44961LEk) {
        this.A00 = c44961LEk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C46090Lpv) && C24750yX.areEqual(this.A00, ((C46090Lpv) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
