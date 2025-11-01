package p000X;

/* renamed from: X.6ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147676ud extends AbstractC22426AlQ {
    public final boolean A00;

    public C147676ud(C147636uZ c147636uZ) {
        super(c147636uZ);
        this.A00 = c147636uZ.A00;
    }

    @Override // p000X.AbstractC22426AlQ
    public boolean equals(Object obj) {
        return (obj instanceof C147676ud) && super.equals(obj) && this.A00 == ((C147676ud) obj).A00;
    }

    @Override // p000X.AbstractC22426AlQ
    public int hashCode() {
        return AbstractC93734aB.A00(super.hashCode() * 31, this.A00);
    }
}
