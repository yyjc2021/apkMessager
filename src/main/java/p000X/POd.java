package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* loaded from: classes10.dex */
public final class POd<E> extends C27D<E> implements SortedSet<E> {
    @Override // java.util.SortedSet
    public Comparator comparator() {
        return ((SortedSet) this.A01).comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        Iterator<E> it = this.A01.iterator();
        Predicate predicate = this.A00;
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            E next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        throw AnonymousClass001.A14();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object toElement) {
        return new POd(this.A00, ((SortedSet) this.A01).headSet(toElement));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.SortedSet
    public Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.A01;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.A00.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object fromElement, Object toElement) {
        return new POd(this.A00, ((SortedSet) this.A01).subSet(fromElement, toElement));
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object fromElement) {
        return new POd(this.A00, ((SortedSet) this.A01).tailSet(fromElement));
    }
}
