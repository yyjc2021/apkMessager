package p000X;

import java.util.AbstractMap;

/* loaded from: classes9.dex */
public final class MCg extends AbstractC46513MCj {
    public final /* synthetic */ MCl zza;

    public MCg(MCl mCl) {
        this.zza = mCl;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        NMk.A01(i, this.zza.A00);
        MCl mCl = this.zza;
        int i2 = i + i;
        return new AbstractMap.SimpleImmutableEntry(AbstractC44810L6p.A0f(mCl.A02, i2), AbstractC44810L6p.A0f(mCl.A02, i2 + 1));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.A00;
    }
}
