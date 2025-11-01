package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MBu extends AbstractC46505MBw {
    public final /* synthetic */ MBr zza;

    public MBu(MBr mBr) {
        this.zza = mBr;
    }

    @Override // p000X.AbstractC50297OKs, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.zza.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // p000X.AbstractC46505MBw, java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = this.zza.entrySet().iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A09().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    public MBu() {
    }
}
