package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.LzI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46390LzI extends AbstractC46712MMs {
    public Exception A00;

    @NeverInline
    public C46390LzI(Exception exc) {
        this.A00 = exc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C46390LzI) && C24750yX.areEqual(this.A00, ((C46390LzI) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
