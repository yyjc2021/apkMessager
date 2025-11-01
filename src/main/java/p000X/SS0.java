package p000X;

/* loaded from: classes11.dex */
public final class SS0 extends SS4 {
    public transient int A00;
    public transient int A01;
    public transient Object[] A02;

    @Override // java.util.List
    public final Object get(int i) {
        NHY.A01(i, this.A01);
        Object obj = this.A02[i + i + this.A00];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
