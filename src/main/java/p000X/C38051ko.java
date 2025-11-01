package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import p000X.C47N;

/* renamed from: X.1ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38051ko<E extends C47N<E>> extends AbstractCollection<E> implements Deque<E> {
    public C47N A00;
    public C47N A01;

    @NeverInline
    public static C47N A00(C38051ko c38051ko) {
        C47N c47n = c38051ko.A00;
        C39241nA c39241nA = (C39241nA) c47n;
        C39241nA c39241nA2 = c39241nA.next;
        c39241nA.next = null;
        c38051ko.A00 = c39241nA2;
        if (c39241nA2 == null) {
            c38051ko.A01 = null;
            return c47n;
        }
        c39241nA2.prev = null;
        return c47n;
    }

    private void A01() {
        if (isEmpty()) {
            throw AnonymousClass001.A14();
        }
    }

    private void A02(C47N c47n) {
        C47N c47n2 = this.A00;
        this.A00 = c47n;
        if (c47n2 == null) {
            this.A01 = c47n;
            return;
        }
        C39241nA c39241nA = (C39241nA) c47n2;
        C39241nA c39241nA2 = (C39241nA) c47n;
        c39241nA.prev = c39241nA2;
        c39241nA2.next = c39241nA;
    }

    public static void A03(C47N c47n, C38051ko c38051ko) {
        C47N c47n2 = c38051ko.A01;
        c38051ko.A01 = c47n;
        if (c47n2 == null) {
            c38051ko.A00 = c47n;
            return;
        }
        C39241nA c39241nA = (C39241nA) c47n2;
        C39241nA c39241nA2 = (C39241nA) c47n;
        c39241nA.next = c39241nA2;
        c39241nA2.prev = c39241nA;
    }

    public static void A04(C47N c47n, C38051ko c38051ko) {
        C39241nA c39241nA = (C39241nA) c47n;
        C39241nA c39241nA2 = c39241nA.prev;
        C39241nA c39241nA3 = c39241nA.next;
        if (c39241nA2 == null) {
            c38051ko.A00 = c39241nA3;
        } else {
            c39241nA2.next = c39241nA3;
            c39241nA.prev = null;
        }
        if (c39241nA3 == null) {
            c38051ko.A01 = c39241nA2;
        } else {
            c39241nA3.prev = c39241nA2;
            c39241nA.next = null;
        }
    }

    public boolean A05(C47N c47n) {
        C39241nA c39241nA = (C39241nA) c47n;
        return (c39241nA.prev == null && c39241nA.next == null && c47n != this.A00) ? false : true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            return false;
        }
        A03(c47n, this);
        return true;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            throw new IllegalArgumentException();
        }
        A02(c47n);
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            throw new IllegalArgumentException();
        }
        A03(c47n, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        C47N c47n = this.A00;
        while (c47n != null) {
            C39241nA c39241nA = (C39241nA) c47n;
            C39241nA c39241nA2 = c39241nA.next;
            c39241nA.prev = null;
            c39241nA.next = null;
            c47n = c39241nA2;
        }
        this.A01 = null;
        this.A00 = null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean contains(Object obj) {
        return (obj instanceof C47N) && A05((C47N) obj);
    }

    @Override // java.util.Deque
    public Iterator descendingIterator() {
        final C47N c47n = this.A01;
        return new AbstractC74083aX(c47n, this) { // from class: X.378
            public final /* synthetic */ C38051ko A00;

            {
                this.A00 = this;
            }
        };
    }

    @Override // java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ Object element() {
        A01();
        return this.A00;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object getFirst() {
        A01();
        return this.A00;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object getLast() {
        A01();
        return this.A01;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @NeverInline
    public boolean isEmpty() {
        return this.A00 == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Deque
    public Iterator iterator() {
        final C47N c47n = this.A00;
        return new AbstractC74083aX(c47n, this) { // from class: X.377
            public final /* synthetic */ C38051ko A00;

            {
                this.A00 = this;
            }
        };
    }

    @Override // java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ boolean offer(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            return false;
        }
        A03(c47n, this);
        return true;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ boolean offerFirst(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            return false;
        }
        A02(c47n);
        return true;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ boolean offerLast(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            return false;
        }
        A03(c47n, this);
        return true;
    }

    @Override // java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ Object peek() {
        return this.A00;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object peekFirst() {
        return this.A00;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object peekLast() {
        return this.A01;
    }

    @Override // java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ Object poll() {
        if (isEmpty()) {
            return null;
        }
        return A00(this);
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object pollFirst() {
        if (isEmpty()) {
            return null;
        }
        return A00(this);
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object pollLast() {
        if (isEmpty()) {
            return null;
        }
        C47N c47n = this.A01;
        C39241nA c39241nA = (C39241nA) c47n;
        C39241nA c39241nA2 = c39241nA.prev;
        c39241nA.prev = null;
        this.A01 = c39241nA2;
        if (c39241nA2 == null) {
            this.A00 = null;
            return c47n;
        }
        c39241nA2.next = null;
        return c47n;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object pop() {
        A01();
        if (isEmpty()) {
            return null;
        }
        return A00(this);
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ void push(Object obj) {
        C47N c47n = (C47N) obj;
        if (A05(c47n)) {
            throw new IllegalArgumentException();
        }
        A02(c47n);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean remove(Object obj) {
        if (!(obj instanceof C47N)) {
            return false;
        }
        C47N c47n = (C47N) obj;
        if (!A05(c47n)) {
            return false;
        }
        A04(c47n, this);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object removeFirst() {
        A01();
        if (isEmpty()) {
            return null;
        }
        return A00(this);
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.Deque
    public /* bridge */ /* synthetic */ Object removeLast() {
        A01();
        if (isEmpty()) {
            return null;
        }
        C47N c47n = this.A01;
        C39241nA c39241nA = (C39241nA) c47n;
        C39241nA c39241nA2 = c39241nA.prev;
        c39241nA.prev = null;
        this.A01 = c39241nA2;
        if (c39241nA2 == null) {
            this.A00 = null;
            return c47n;
        }
        c39241nA2.next = null;
        return c47n;
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public int size() {
        int i = 0;
        for (Object obj = this.A00; obj != null; obj = ((C39241nA) obj).next) {
            i++;
        }
        return i;
    }

    @Override // java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ Object remove() {
        A01();
        if (isEmpty()) {
            return null;
        }
        return A00(this);
    }
}
