package p000X;

/* loaded from: classes11.dex */
public final class S5D extends Tx9 {
    @Override // java.util.Iterator
    public Object next() {
        int i = this.A01 + 2;
        this.A01 = i;
        return this.A02[i - 1];
    }
}
