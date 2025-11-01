package p000X;

import com.google.common.collect.Sets$UnmodifiableNavigableSet;
import java.util.Comparator;
import java.util.SortedSet;

/* loaded from: classes10.dex */
public abstract class PO6<E> extends C46Y<E> implements SortedSet<E> {
    @Override // java.util.SortedSet
    public Comparator comparator() {
        return ((Sets$UnmodifiableNavigableSet) this).unmodifiableDelegate.comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return ((Sets$UnmodifiableNavigableSet) this).unmodifiableDelegate.first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        return ((Sets$UnmodifiableNavigableSet) this).unmodifiableDelegate.headSet(toElement);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return ((Sets$UnmodifiableNavigableSet) this).unmodifiableDelegate.last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        return ((Sets$UnmodifiableNavigableSet) this).unmodifiableDelegate.subSet(fromElement, toElement);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        return ((Sets$UnmodifiableNavigableSet) this).unmodifiableDelegate.tailSet(fromElement);
    }
}
