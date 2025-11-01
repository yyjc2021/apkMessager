package p000X;

/* loaded from: classes9.dex */
public final class MBo extends MBq {
    public final transient int A00;
    public final transient int A01;
    public final /* synthetic */ MBq zzc;

    public MBo(MBq mBq, int i, int i2) {
        this.zzc = mBq;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHW.A01(i, this.A01);
        return this.zzc.get(i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
