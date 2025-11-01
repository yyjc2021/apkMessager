package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22210sx extends AbstractC22460tO implements InterfaceC09590Lo {
    public C22210sx(char c, char c2) {
        this.A00 = c;
        this.A01 = (char) AbstractC066407c.A00(c, c2, 1);
        this.A02 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable AmC() {
        return Character.valueOf(this.A01);
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable BF9() {
        return Character.valueOf(this.A00);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C22210sx)) {
            return false;
        }
        if (isEmpty() && ((C22210sx) obj).isEmpty()) {
            return true;
        }
        AbstractC22460tO abstractC22460tO = (AbstractC22460tO) obj;
        return this.A00 == abstractC22460tO.A00 && this.A01 == abstractC22460tO.A01;
    }

    @Override // p000X.InterfaceC09590Lo
    public boolean isEmpty() {
        return C24750yX.A00(this.A00, this.A01) > 0;
    }

    public String toString() {
        return AbstractC10760Rg.A0O("..", this.A00, this.A01);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.A00 * 31) + this.A01;
    }
}
