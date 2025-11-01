package p000X;

import java.util.AbstractMap;

/* loaded from: classes11.dex */
public final class SS1 extends SS4 {
    public final /* synthetic */ SS6 zza;

    public SS1(SS6 ss6) {
        this.zza = ss6;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        NHY.A01(i, this.zza.A00);
        SS6 ss6 = this.zza;
        int i2 = i + i;
        Object obj = ss6.A02[i2];
        obj.getClass();
        Object obj2 = ss6.A02[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.A00;
    }
}
