package p000X;

/* loaded from: classes11.dex */
public final class U5D extends AbstractC59772TxO {
    public Object A00;

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        super.A00--;
        return this.A00;
    }
}
