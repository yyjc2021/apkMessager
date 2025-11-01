package p000X;

import java.util.AbstractMap;

/* loaded from: classes9.dex */
public final class MD6 extends MD9 {
    public final /* synthetic */ MDA zza;

    public MD6(MDA mda) {
        this.zza = mda;
    }

    @Override // p000X.AbstractC50298OKt
    public final boolean A07() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        AbstractC48727NNs.A01(i, this.zza.A00);
        int i2 = i + i;
        return new AbstractMap.SimpleImmutableEntry(AbstractC44810L6p.A0f(this.zza.A02, i2), AbstractC44810L6p.A0f(this.zza.A02, i2 + 1));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.A00;
    }
}
