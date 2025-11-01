package p000X;

/* renamed from: X.6Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131196Ff extends AbstractC187088rA {
    public final String A00;
    public final InterfaceC21902AcM A01;

    public C131196Ff(C131206Fh c131206Fh) {
        super(c131206Fh);
        this.A01 = C5W3.A0W;
        this.A00 = c131206Fh.A00;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C131206Fh c131206Fh = new C131206Fh(this);
        c131206Fh.A00 = "";
        c131206Fh.A00 = this.A00;
        return c131206Fh;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C131196Ff;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C131196Ff) && C24750yX.areEqual(this.A00, ((C131196Ff) obj).A00) && super.equals(obj));
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return (super.hashCode() * 31) + this.A00.hashCode();
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0y("[TombstoneMessage snippet=", this.A00, ", super=", super.toString(), ']');
    }
}
