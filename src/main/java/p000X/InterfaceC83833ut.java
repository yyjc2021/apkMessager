package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC83833ut<E> extends Collection<E> {
    int AIk(Object element);

    Set AQI();

    int Cnu(Object element, int occurrences);

    boolean Cxu(int i, Object obj);

    @Override // java.util.Collection
    boolean add(Object element);

    @Override // java.util.Collection
    boolean contains(Object element);

    @Override // java.util.Collection
    boolean containsAll(Collection elements);

    Set entrySet();

    @Override // java.util.Collection
    boolean equals(Object object);

    @Override // java.util.Collection
    int hashCode();

    @Override // java.util.Collection, java.lang.Iterable
    Iterator iterator();

    @Override // java.util.Collection
    boolean remove(Object element);

    @Override // java.util.Collection
    int size();
}
