package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MD1 extends MCu {
    public transient int A00;
    public transient C50205OGn A01;
    public transient Object[] A02;

    @Override // p000X.AbstractC50296OKr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.A01.get(key));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        AbstractC46518MCz c46515MCw = super.A00;
        if (c46515MCw == null) {
            c46515MCw = new C46515MCw(this);
            super.A00 = c46515MCw;
        }
        return c46515MCw.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00;
    }
}
