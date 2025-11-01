package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.1pE */
/* loaded from: classes2.dex */
public final class C40211pE<E> extends AbstractQueue<E> {
    public int A00;
    public int A01;
    public Object[] A02;
    public final C40231pH A03;
    public final C40231pH A04;

    public C40211pE(int i, Comparator comparator) {
        AbstractC40221pF abstractC40221pFA00 = AbstractC40221pF.A00(comparator);
        C40231pH c40231pH = new C40231pH(this, abstractC40221pFA00);
        this.A04 = c40231pH;
        C40231pH c40231pH2 = new C40231pH(this, abstractC40221pFA00.A03());
        this.A03 = c40231pH2;
        c40231pH.A00 = c40231pH2;
        c40231pH2.A00 = c40231pH;
        this.A02 = new Object[i];
    }

    private C40231pH A00(int i) {
        int i2 = ((i + 1) ^ (-1)) ^ (-1);
        boolean z = i2 > 0;
        if (z) {
            return (1431655765 & i2) > (i2 & (-1431655766)) ? this.A04 : this.A03;
        }
        Preconditions.checkState(z, "negative index");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static Object A01(C40211pE c40211pE, int i) {
        Object obj = c40211pE.A02[i];
        obj.getClass();
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3BE A02(int index) {
        int i;
        int iA00;
        Object[] objArr;
        Preconditions.checkPositionIndex(index, this.A01);
        this.A00++;
        int i2 = this.A01 - 1;
        this.A01 = i2;
        C3BE c3be = null;
        if (i2 != index) {
            Object objA01 = A01(this, i2);
            C40231pH c40231pHA00 = A00(this.A01);
            C40211pE c40211pE = c40231pHA00.A02;
            int i3 = c40211pE.A01;
            int i4 = (i3 - 1) / 2;
            if (i4 == 0 || (i = (((i4 - 1) / 2) * 2) + 2) == i4 || (i * 2) + 1 < i3) {
                i = c40211pE.A01;
                if (i != index) {
                    objArr = this.A02;
                    i2 = this.A01;
                } else {
                    Object objA012 = A01(this, this.A01);
                    this.A02[this.A01] = null;
                    C40231pH c40231pHA002 = A00(index);
                    int i5 = index;
                    while (true) {
                        int i6 = (i5 * 2) + 1;
                        if (i6 < 0 || (iA00 = C40231pH.A00(c40231pHA002, (i6 * 2) + 1, 4)) <= 0) {
                            break;
                        }
                        Object[] objArr2 = c40231pHA002.A02.A02;
                        Object obj = objArr2[iA00];
                        obj.getClass();
                        objArr2[i5] = obj;
                        i5 = iA00;
                    }
                    int iA02 = c40231pHA002.A02(objA012, i5);
                    if (iA02 == i5) {
                        int iA002 = C40231pH.A00(c40231pHA002, (i5 * 2) + 1, 2);
                        if (iA002 > 0) {
                            AbstractC40221pF abstractC40221pF = c40231pHA002.A01;
                            C40211pE c40211pE2 = c40231pHA002.A02;
                            if (abstractC40221pF.compare(A01(c40211pE2, iA002), objA012) < 0) {
                                Object[] objArr3 = c40211pE2.A02;
                                Object obj2 = objArr3[iA002];
                                obj2.getClass();
                                objArr3[i5] = obj2;
                                c40211pE2.A02[iA002] = objA012;
                            } else {
                                iA002 = C40231pH.A01(c40231pHA002, objA012, i5);
                            }
                            if (iA002 != i5) {
                                C40211pE c40211pE3 = c40231pHA002.A02;
                                Object objA013 = iA002 < index ? A01(c40211pE3, index) : A01(c40211pE3, (index - 1) / 2);
                                if (c40231pHA002.A00.A02(objA012, iA002) < index) {
                                    c3be = new C3BE();
                                    c3be.A01 = objA012;
                                    c3be.A00 = objA013;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                            }
                            if (i < index) {
                                if (c3be != null) {
                                    objA012 = c3be.A00;
                                }
                                C3BE c3be2 = new C3BE();
                                c3be2.A01 = objA01;
                                c3be2.A00 = objA012;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c3be2;
                            }
                        }
                    } else {
                        if (iA02 < index) {
                            Object objA014 = A01(this, index);
                            c3be = new C3BE();
                            c3be.A01 = objA012;
                            c3be.A00 = objA014;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        if (i < index) {
                        }
                    }
                }
            } else {
                Object objA015 = A01(c40211pE, i);
                if (c40231pHA00.A01.compare(objA015, objA01) < 0) {
                    Object[] objArr4 = c40211pE.A02;
                    objArr4[i] = objA01;
                    objArr4[c40211pE.A01] = objA015;
                }
                if (i != index) {
                }
            }
            return c3be;
        }
        objArr = this.A02;
        objArr[i2] = null;
        return c3be;
    }

    public Object A03() {
        if (isEmpty()) {
            return null;
        }
        int i = this.A01;
        char c = 1;
        if (i == 1) {
            c = 0;
        } else if (i != 2) {
            C40231pH c40231pH = this.A03;
            AbstractC40221pF abstractC40221pF = c40231pH.A01;
            C40211pE c40211pE = c40231pH.A02;
            if (abstractC40221pF.compare(A01(c40211pE, 1), A01(c40211pE, 2)) > 0) {
                c = 2;
            }
        }
        Object obj = this.A02[c];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(Object element) {
        offer(element);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection newElements) {
        Iterator<E> it = newElements.iterator();
        boolean z = false;
        while (it.hasNext()) {
            offer(it.next());
            z = true;
        }
        return z;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i = 0; i < this.A01; i++) {
            this.A02[i] = null;
        }
        this.A01 = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Iterator() { // from class: X.25m
            public int A00;
            public int A01 = -1;
            public int A02 = -1;
            public Object A03;
            public List A04;
            public Queue A05;
            public boolean A06;

            public C471525m() {
                this.A00 = this.A07.A00;
            }

            private void A00(int c) {
                Iterator it;
                if (this.A02 < c) {
                    if (this.A04 != null) {
                        loop0: while (true) {
                            C40211pE c40211pE = this.A07;
                            if (c >= c40211pE.size()) {
                                break;
                            }
                            List list = this.A04;
                            Object objA01 = C40211pE.A01(c40211pE, c);
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (it.next() == objA01) {
                                    break;
                                }
                            }
                            break loop0;
                            it.remove();
                            c++;
                        }
                    }
                    this.A02 = c;
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                Queue queue;
                C40211pE c40211pE = this.A07;
                if (c40211pE.A00 != this.A00) {
                    throw new ConcurrentModificationException();
                }
                A00(this.A01 + 1);
                return this.A02 < c40211pE.size() || !((queue = this.A05) == null || queue.isEmpty());
            }

            @Override // java.util.Iterator
            public Object next() {
                C40211pE c40211pE = this.A07;
                if (c40211pE.A00 != this.A00) {
                    throw new ConcurrentModificationException();
                }
                A00(this.A01 + 1);
                int i = this.A02;
                int size = c40211pE.size();
                if (i < size) {
                    this.A01 = i;
                    this.A06 = true;
                    Object obj = c40211pE.A02[i];
                    obj.getClass();
                    return obj;
                }
                Queue queue = this.A05;
                if (queue != null) {
                    this.A01 = size;
                    Object objPoll = queue.poll();
                    this.A03 = objPoll;
                    if (objPoll != null) {
                        this.A06 = true;
                        return objPoll;
                    }
                }
                throw new NoSuchElementException("iterator moved past last element in queue.");
            }

            @Override // java.util.Iterator
            public void remove() {
                boolean z;
                List listA0u;
                Preconditions.checkState(this.A06, AbstractC50862Ofx.A00(0));
                C40211pE c40211pE = this.A07;
                int i = c40211pE.A00;
                int i2 = this.A00;
                if (i != i2) {
                    throw new ConcurrentModificationException();
                }
                this.A06 = false;
                this.A00 = i2 + 1;
                int i3 = this.A01;
                if (i3 >= c40211pE.size()) {
                    Object obj = this.A03;
                    obj.getClass();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= c40211pE.A01) {
                            z = false;
                            break;
                        } else {
                            if (c40211pE.A02[i4] == obj) {
                                c40211pE.A02(i4);
                                z = true;
                                break;
                            }
                            i4++;
                        }
                    }
                    Preconditions.checkState(z);
                    this.A03 = null;
                    return;
                }
                C3BE c3beA02 = c40211pE.A02(i3);
                if (c3beA02 != null) {
                    if (this.A05 == null || (listA0u = this.A04) == null) {
                        this.A05 = new ArrayDeque();
                        listA0u = AnonymousClass001.A0u(3);
                        this.A04 = listA0u;
                    }
                    Object obj2 = c3beA02.A01;
                    Iterator it = listA0u.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            this.A05.add(obj2);
                            break;
                        } else if (it.next() == obj2) {
                            it.remove();
                            break;
                        }
                    }
                    Queue queue = this.A05;
                    Object obj3 = c3beA02.A00;
                    Iterator it2 = queue.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            this.A04.add(obj3);
                            break;
                        } else if (it2.next() == obj3) {
                            it2.remove();
                            break;
                        }
                    }
                }
                this.A01--;
                this.A02--;
            }
        };
    }

    @Override // java.util.Queue
    public boolean offer(Object element) {
        int i;
        if (element != null) {
            this.A00++;
            int i2 = this.A01;
            int i3 = i2 + 1;
            this.A01 = i3;
            Object[] objArr = this.A02;
            int length = objArr.length;
            if (i3 > length) {
                if (length < 64) {
                    i = (length + 1) * 2;
                } else {
                    int i4 = length / 2;
                    long j = i4 * 3;
                    i = (int) j;
                    boolean zA1O = AnonymousClass001.A1O((j > i ? 1 : (j == i ? 0 : -1)));
                    if (!zA1O) {
                        AbstractC69143En.A00(zA1O, "checkedMultiply", i4, 3);
                    }
                }
                Object[] objArr2 = new Object[Math.min(i - 1, Integer.MAX_VALUE) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, length);
                this.A02 = objArr2;
            }
            C40231pH c40231pHA00 = A00(i2);
            int iA01 = C40231pH.A01(c40231pHA00, element, i2);
            if (iA01 == i2) {
                iA01 = i2;
            } else {
                c40231pHA00 = c40231pHA00.A00;
            }
            c40231pHA00.A02(element, iA01);
            return true;
        }
        Preconditions.checkNotNull(element);
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Queue
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return A01(this, 0);
    }

    @Override // java.util.Queue
    public Object poll() {
        if (isEmpty()) {
            return null;
        }
        Object objA01 = A01(this, 0);
        A02(0);
        return objA01;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.A01;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        int i = this.A01;
        Object[] objArr = new Object[i];
        System.arraycopy(this.A02, 0, objArr, 0, i);
        return objArr;
    }
}
