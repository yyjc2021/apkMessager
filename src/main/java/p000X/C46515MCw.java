package p000X;

import java.util.AbstractMap;

/* renamed from: X.MCw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46515MCw extends AbstractC46518MCz {
    public final /* synthetic */ MD1 zza;

    public C46515MCw(MD1 md1) {
        this.zza = md1;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        NHZ.A01(i, this.zza.A00);
        MD1 md1 = this.zza;
        int i2 = i + i;
        return new AbstractMap.SimpleImmutableEntry(AbstractC44810L6p.A0f(md1.A02, i2), AbstractC44810L6p.A0f(md1.A02, i2 + 1));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.A00;
    }
}
