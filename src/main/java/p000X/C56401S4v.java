package p000X;

/* renamed from: X.S4v */
/* loaded from: classes11.dex */
public final class C56401S4v extends AbstractC59771TxN {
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
