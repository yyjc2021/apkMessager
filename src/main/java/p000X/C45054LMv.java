package p000X;

/* renamed from: X.LMv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45054LMv extends MMO {
    public final int A00;

    public C45054LMv(int i) {
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C45054LMv) && this.A00 == ((C45054LMv) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("ConstraintsNotMet(reason=", ')', this.A00);
    }
}
