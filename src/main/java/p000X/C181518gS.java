package p000X;

import com.google.common.base.Preconditions;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: X.8gS */
/* loaded from: classes5.dex */
public class C181518gS<T> extends AbstractList<T> {
    public final List A00;

    public C181518gS(List forwardList) {
        if (forwardList != null) {
            this.A00 = forwardList;
        } else {
            Preconditions.checkNotNull(forwardList);
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        List list = this.A00;
        int size = size();
        Preconditions.checkPositionIndex(index, size);
        list.add(size - index, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        List list = this.A00;
        int size = size();
        Preconditions.checkElementIndex(index, size);
        return list.get((size - 1) - index);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        int size = size();
        if (index < 0 || index > size) {
            Preconditions.checkPositionIndex(index, size);
        }
        return new ListIterator(this) { // from class: X.8gU
            public boolean A00;
            public final /* synthetic */ C181518gS A01;
            public final /* synthetic */ ListIterator A02;

            public C181538gU(C181518gS this, final ListIterator val$forwardIterator) {
                val$forwardIterator = val$forwardIterator;
                this.A01 = this;
            }

            @Override // java.util.ListIterator
            public void add(Object e) {
                ListIterator listIterator = val$forwardIterator;
                listIterator.add(e);
                listIterator.previous();
                this.A00 = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return val$forwardIterator.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return val$forwardIterator.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.A00 = true;
                return val$forwardIterator.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                C181518gS c181518gS = this.A01;
                int iNextIndex = val$forwardIterator.nextIndex();
                int size2 = c181518gS.size();
                if (iNextIndex < 0 || iNextIndex > size2) {
                    Preconditions.checkPositionIndex(iNextIndex, size2);
                }
                return size2 - iNextIndex;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.A00 = true;
                return val$forwardIterator.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                Preconditions.checkState(this.A00, AbstractC50862Ofx.A00(0));
                val$forwardIterator.remove();
                this.A00 = false;
            }

            @Override // java.util.ListIterator
            public void set(Object e) {
                Preconditions.checkState(this.A00);
                val$forwardIterator.set(e);
            }
        };
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int index) {
        List list = this.A00;
        int size = size();
        Preconditions.checkElementIndex(index, size);
        return list.remove((size - 1) - index);
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        subList(fromIndex, toIndex).clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        List list = this.A00;
        int size = size();
        Preconditions.checkElementIndex(index, size);
        return list.set((size - 1) - index, element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int fromIndex, int toIndex) {
        Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
        List list = this.A00;
        int size = size();
        Preconditions.checkPositionIndex(toIndex, size);
        int size2 = size();
        Preconditions.checkPositionIndex(fromIndex, size2);
        return AbstractC29301Ir.A05(list.subList(size - toIndex, size2 - fromIndex));
    }
}
