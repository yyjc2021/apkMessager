package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C3I extends C3O implements E7Y {
    public long A00;

    public C3I(long j) {
        super("FlowSuccess");
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.E7Y
    public long B8I() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3I) && this.A00 == ((C3I) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }
}
