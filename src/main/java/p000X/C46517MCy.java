package p000X;

/* renamed from: X.MCy */
/* loaded from: classes9.dex */
public final class C46517MCy extends AbstractC46518MCz {
    public final transient int A00;
    public final transient int A01;
    public final /* synthetic */ AbstractC46518MCz zzc;

    public C46517MCy(AbstractC46518MCz abstractC46518MCz, int i, int i2) {
        this.zzc = abstractC46518MCz;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHZ.A01(i, this.A01);
        return this.zzc.get(i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
