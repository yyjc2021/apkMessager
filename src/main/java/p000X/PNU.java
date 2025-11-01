package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Comparator;
import java.util.SortedSet;

/* loaded from: classes10.dex */
public class PNU<V> extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements SortedSet<V> {
    public final /* synthetic */ AbstractMapBasedMultimap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNU(final AbstractC50872Og9 this$0, AbstractMapBasedMultimap key, Object delegate, SortedSet ancestor) {
        super(this$0, key, delegate, ancestor);
        this.A00 = key;
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return ((SortedSet) this.A00).comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        A01();
        return ((SortedSet) this.A00).first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        A01();
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        SortedSet sortedSetHeadSet = ((SortedSet) this.A00).headSet(toElement);
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNU(abstractC50872Og9, abstractMapBasedMultimap, obj, sortedSetHeadSet);
    }

    @Override // java.util.SortedSet
    public Object last() {
        A01();
        return ((SortedSet) this.A00).last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        A01();
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        SortedSet sortedSetSubSet = ((SortedSet) this.A00).subSet(fromElement, toElement);
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNU(abstractC50872Og9, abstractMapBasedMultimap, obj, sortedSetSubSet);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        A01();
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.A00;
        Object obj = this.A02;
        SortedSet sortedSetTailSet = ((SortedSet) this.A00).tailSet(fromElement);
        AbstractC50872Og9 abstractC50872Og9 = this.A01;
        if (abstractC50872Og9 == null) {
            abstractC50872Og9 = this;
        }
        return new PNU(abstractC50872Og9, abstractMapBasedMultimap, obj, sortedSetTailSet);
    }
}
