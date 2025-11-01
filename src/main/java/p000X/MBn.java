package p000X;

import java.util.AbstractMap;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class MBn extends MBq {
    public final /* synthetic */ MBu zza;

    public MBn(MBu mBu) {
        this.zza = mBu;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        MBr mBr = this.zza.zza;
        Comparator comparator = MBr.A03;
        return new AbstractMap.SimpleImmutableEntry(mBr.A01.A01.get(i), this.zza.zza.A00.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zza.size();
    }
}
