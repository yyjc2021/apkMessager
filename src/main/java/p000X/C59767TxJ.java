package p000X;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* renamed from: X.TxJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59767TxJ implements List<AbstractC58722TbZ>, C0SI {
    public int A00;
    public C56374S3t A01;
    public C56376S3v A02 = new C56376S3v(16);

    public C59767TxJ() {
        C56374S3t c56374S3t = new C56374S3t();
        c56374S3t.A01 = new long[16];
        this.A01 = c56374S3t;
        this.A00 = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        p000X.THX.A01("Index must be between 0 and size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(C59767TxJ c59767TxJ) {
        long jA0H = AbstractC56224RyX.A0H(Float.POSITIVE_INFINITY) << 32;
        int i = c59767TxJ.A00 + 1;
        int size = c59767TxJ.size() - 1;
        if (i <= size) {
            while (true) {
                C56374S3t c56374S3t = c59767TxJ.A01;
                if (i >= 0 && i < c56374S3t.A00) {
                    long j = c56374S3t.A01[i];
                    if (AbstractC57406Smk.A00(j, jA0H) < 0) {
                        jA0H = j;
                    }
                    if ((AbstractC36439HSu.A01(jA0H) < 0.0f && (jA0H & 1) != 0) || i == size) {
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        return jA0H;
    }

    public static final void A01(C59767TxJ c59767TxJ, int i, int i2) {
        int i3;
        if (i < i2) {
            c59767TxJ.A02.A05(i, i2);
            C56374S3t c56374S3t = c59767TxJ.A01;
            if (i < 0 || i > (i3 = c56374S3t.A00) || i2 < 0 || i2 > i3) {
                THX.A01("Index must be between 0 and size");
            } else {
                if (i2 >= i) {
                    if (i2 != i) {
                        if (i2 < i3) {
                            long[] jArr = c56374S3t.A01;
                            C24750yX.A0G(jArr, 0);
                            System.arraycopy(jArr, i2, jArr, i, i3 - i2);
                        }
                        c56374S3t.A00 -= i2 - i;
                        return;
                    }
                    return;
                }
                THX.A00("The end index must be < start index");
            }
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.A00 = -1;
        this.A02.A04();
        this.A01.A00 = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        return (obj instanceof AbstractC58722TbZ) && indexOf(obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.TbZ, java.lang.Object] */
    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC58722TbZ get(int i) {
        ?? A01 = this.A02.A01(i);
        C24750yX.A0K(A01, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return A01;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof AbstractC58722TbZ) {
            int size = size() - 1;
            int i = 0;
            if (size >= 0) {
                while (!C24750yX.areEqual(this.A02.A01(i), obj)) {
                    int i2 = i;
                    i++;
                    if (i2 == size) {
                    }
                }
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.A02.A00 == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new C59775TxS(this, 0, 0, size());
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof AbstractC58722TbZ) {
            for (int size = size() - 1; -1 < size; size--) {
                if (C24750yX.areEqual(this.A02.A01(size), obj)) {
                    return size;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<AbstractC58722TbZ> listIterator(int i) {
        return new C59775TxS(this, i, 0, size());
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC58722TbZ remove(int i) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<AbstractC58722TbZ> unaryOperator) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC58722TbZ set(int i, AbstractC58722TbZ abstractC58722TbZ) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.A02.A00;
    }

    @Override // java.util.List
    public void sort(Comparator<? super AbstractC58722TbZ> comparator) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public List<AbstractC58722TbZ> subList(int i, int i2) {
        return new C59766TxI(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, AbstractC58722TbZ abstractC58722TbZ) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends AbstractC58722TbZ> collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public ListIterator<AbstractC58722TbZ> listIterator() {
        return new C59775TxS(this, 0, 0, size());
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
