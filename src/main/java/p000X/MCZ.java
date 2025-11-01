package p000X;

/* loaded from: classes9.dex */
public final class MCZ extends AbstractC46508MCa {
    public final transient int A00;
    public final transient int A01;
    public final /* synthetic */ AbstractC46508MCa zzc;

    public MCZ(AbstractC46508MCa abstractC46508MCa, int i, int i2) {
        this.zzc = abstractC46508MCa;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHX.A01(i, this.A01);
        return this.zzc.get(i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
