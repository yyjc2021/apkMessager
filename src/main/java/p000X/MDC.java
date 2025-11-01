package p000X;

/* loaded from: classes9.dex */
public final class MDC extends MD9 {
    public final transient int A00;
    public final transient int A01;
    public final /* synthetic */ MD9 zzc;

    public MDC(MD9 md9, int i, int i2) {
        this.zzc = md9;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.AbstractC50298OKt
    public final int A04() {
        return this.zzc.A05() + this.A00 + this.A01;
    }

    @Override // p000X.AbstractC50298OKt
    public final int A05() {
        return this.zzc.A05() + this.A00;
    }

    @Override // p000X.AbstractC50298OKt
    public final Object[] A06() {
        return this.zzc.A06();
    }

    @Override // p000X.AbstractC50298OKt
    public final boolean A07() {
        return true;
    }

    @Override // p000X.MD9
    /* renamed from: A0A */
    public final MD9 subList(int i, int i2) {
        AbstractC48727NNs.A03(i, i2, this.A01);
        int i3 = this.A00;
        return this.zzc.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC48727NNs.A01(i, this.A01);
        return this.zzc.get(i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
