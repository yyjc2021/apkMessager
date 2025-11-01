package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.Iterators$EmptyModifiableIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4NG, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4NG implements Iterator {
    public Object A00 = null;
    public Collection A01 = null;
    public Iterator A02 = Iterators$EmptyModifiableIterator.A01;
    public final Iterator A03;
    public final /* synthetic */ AbstractMapBasedMultimap A04;

    public C4NG(final AbstractMapBasedMultimap this$0) {
        this.A04 = this$0;
        this.A03 = this$0.A01.entrySet().iterator();
    }

    public Object A00(Object key, Object value) {
        return value;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A03.hasNext() || this.A02.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.A02.hasNext()) {
            Map.Entry entry = (Map.Entry) this.A03.next();
            this.A00 = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.A01 = collection;
            this.A02 = collection.iterator();
        }
        return A00(this.A00, this.A02.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        this.A02.remove();
        Collection collection = this.A01;
        collection.getClass();
        if (collection.isEmpty()) {
            this.A03.remove();
        }
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A04;
        abstractMapBasedMultimap.A00--;
    }
}
