package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Collection;
import java.util.Set;

/* renamed from: X.56L */
/* loaded from: classes4.dex */
public final class C56L<V> extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements Set<V> {
    public final /* synthetic */ AbstractMapBasedMultimap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C56L(final AbstractMapBasedMultimap this$0, Object key, Set delegate) {
        super(null, this$0, key, delegate);
        this.A00 = this$0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection c) {
        if (c.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zA09 = C27C.A09(c, (Set) this.A00);
        if (!zA09) {
            return zA09;
        }
        int size2 = this.A00.size();
        this.A00.A00 += size2 - size;
        A02();
        return zA09;
    }
}
