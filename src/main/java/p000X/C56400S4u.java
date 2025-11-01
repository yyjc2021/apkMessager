package p000X;

/* renamed from: X.S4u */
/* loaded from: classes11.dex */
public final class C56400S4u extends AbstractC59771TxN {
    public Object[] A00;

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        Object[] objArr = this.A00;
        int i = super.A00 - 1;
        super.A00 = i;
        return objArr[i];
    }
}
