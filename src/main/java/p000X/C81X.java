package p000X;

/* renamed from: X.81X, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C81X extends AbstractC187088rA {
    public final InterfaceC21902AcM A00;

    public C81X(C81W c81w) {
        super(c81w);
        this.A00 = C5W3.A0M;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C81X;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A00;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C81X) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return super.hashCode() * 17;
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0a("[SparseMailboxMessage super=", super.toString(), ']');
    }
}
