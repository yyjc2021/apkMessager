package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RXF implements Iterator {
    public Map.Entry A00;
    public final /* synthetic */ C51897PMe A01;
    public final /* synthetic */ Iterator A02;

    public RXF(C51897PMe c51897PMe, Iterator it) {
        this.A01 = c51897PMe;
        this.A02 = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A02.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entryA13 = AnonymousClass001.A13(this.A02);
        this.A00 = entryA13;
        return entryA13.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.A00;
        if (!AnonymousClass001.A1S(entry)) {
            throw AnonymousClass001.A0P("no calls to next() since the last call to remove()");
        }
        Collection collection = (Collection) entry.getValue();
        this.A02.remove();
        this.A01.A01.A00 -= collection.size();
        collection.clear();
        this.A00 = null;
    }
}
