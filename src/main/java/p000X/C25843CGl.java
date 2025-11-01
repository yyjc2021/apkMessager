package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.CGl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25843CGl extends AbstractC22426AlQ {
    public boolean A00;

    public C25843CGl(C25838CGg c25838CGg) {
        super(c25838CGg);
        this.A00 = c25838CGg.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC22426AlQ
    public boolean equals(Object obj) {
        return (obj instanceof C25843CGl) && super.equals(obj) && this.A00 == ((C25843CGl) obj).A00;
    }

    @Override // p000X.AbstractC22426AlQ
    public int hashCode() {
        return AbstractC93734aB.A00(super.hashCode() * 31, this.A00);
    }
}
