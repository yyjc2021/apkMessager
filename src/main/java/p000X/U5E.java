package p000X;

/* loaded from: classes11.dex */
public final class U5E extends AbstractC59772TxO {
    public U5F A00;
    public Object[] A01;

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        int i = super.A00;
        U5F u5f = this.A00;
        int i2 = ((AbstractC59772TxO) u5f).A01;
        if (i <= i2) {
            super.A00 = i - 1;
            return u5f.previous();
        }
        Object[] objArr = this.A01;
        int i3 = i - 1;
        super.A00 = i3;
        return objArr[i3 - i2];
    }
}
