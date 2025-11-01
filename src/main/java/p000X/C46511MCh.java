package p000X;

/* renamed from: X.MCh */
/* loaded from: classes9.dex */
public final class C46511MCh extends AbstractC46513MCj {
    public final transient int A00;
    public final transient int A01;
    public final /* synthetic */ AbstractC46513MCj zzc;

    public C46511MCh(AbstractC46513MCj abstractC46513MCj, int i, int i2) {
        this.zzc = abstractC46513MCj;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NMk.A01(i, this.A01);
        return this.zzc.get(i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
