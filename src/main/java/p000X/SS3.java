package p000X;

/* loaded from: classes11.dex */
public final class SS3 extends SS4 {
    public final transient int A00;
    public final transient int A01;
    public final /* synthetic */ SS4 zzc;

    public SS3(SS4 ss4, int i, int i2) {
        this.zzc = ss4;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHY.A01(i, this.A01);
        return this.zzc.get(i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
