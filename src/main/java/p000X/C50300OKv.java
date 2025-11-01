package p000X;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.OKv */
/* loaded from: classes9.dex */
public final class C50300OKv extends AbstractSequentialList implements Serializable {
    public final List zza;
    public final OVR zzb;

    public C50300OKv(OVR ovr, List list) {
        if (list == null) {
            throw null;
        }
        this.zza = list;
        this.zzb = ovr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new MD3(this, this.zza.listIterator(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
