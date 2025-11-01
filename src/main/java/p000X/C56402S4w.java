package p000X;

/* renamed from: X.S4w */
/* loaded from: classes11.dex */
public final class C56402S4w extends AbstractC59771TxN {
    public C56403S4x A00;
    public Object[] A01;

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        int i = super.A00;
        C56403S4x c56403S4x = this.A00;
        int i2 = ((AbstractC59771TxN) c56403S4x).A01;
        if (i <= i2) {
            super.A00 = i - 1;
            return c56403S4x.previous();
        }
        Object[] objArr = this.A01;
        int i3 = i - 1;
        super.A00 = i3;
        return objArr[i3 - i2];
    }
}
