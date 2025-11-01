package p000X;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import redex.C$StoreFenceHelper;

/* renamed from: X.4fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96594fk extends AbstractList<Integer> implements RandomAccess, Serializable {
    public static final long serialVersionUID = 0;
    public int[] array;
    public int end;
    public int start;

    public C96594fk(int[] array) {
        int length = array.length;
        this.array = array;
        this.start = 0;
        this.end = length;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object target) {
        if (!(target instanceof Integer)) {
            return false;
        }
        int[] iArr = this.array;
        int iA01 = AnonymousClass001.A01(target);
        int i = this.start;
        int i2 = this.end;
        while (i < i2) {
            if (iArr[i] == iA01) {
                return i != -1;
            }
            i++;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object object) {
        if (object != this) {
            if (!(object instanceof C96594fk)) {
                return super.equals(object);
            }
            C96594fk c96594fk = (C96594fk) object;
            int size = size();
            if (c96594fk.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.array[this.start + i] != c96594fk.array[c96594fk.start + i]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int index) {
        Preconditions.checkElementIndex(index, size());
        return Integer.valueOf(this.array[this.start + index]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            i = (i * 31) + this.array[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object target) {
        if (!(target instanceof Integer)) {
            return -1;
        }
        int[] iArr = this.array;
        int iA01 = AnonymousClass001.A01(target);
        int i = this.start;
        int i2 = this.end;
        for (int i3 = i; i3 < i2; i3++) {
            if (iArr[i3] == iA01) {
                if (i3 >= 0) {
                    return i3 - i;
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object target) {
        if (!(target instanceof Integer)) {
            return -1;
        }
        int[] iArr = this.array;
        int iA01 = AnonymousClass001.A01(target);
        int i = this.start;
        int i2 = this.end;
        do {
            i2--;
            if (i2 < i) {
                return -1;
            }
        } while (iArr[i2] != iA01);
        if (i2 >= 0) {
            return i2 - i;
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int index, Object element) {
        Number number = (Number) element;
        Preconditions.checkElementIndex(index, size());
        int[] iArr = this.array;
        int i = this.start + index;
        int i2 = iArr[i];
        Preconditions.checkNotNull(number);
        iArr[i] = number.intValue();
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.spliterator(this.array, this.start, this.end, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int fromIndex, int toIndex) {
        Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
        if (fromIndex == toIndex) {
            return Collections.emptyList();
        }
        int[] iArr = this.array;
        int i = this.start;
        C96594fk c96594fk = new C96594fk();
        c96594fk.array = iArr;
        c96594fk.start = fromIndex + i;
        c96594fk.end = i + toIndex;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c96594fk;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(size() * 5);
        sbA0l.append('[');
        int[] iArr = this.array;
        int i = this.start;
        while (true) {
            sbA0l.append(iArr[i]);
            i++;
            if (i >= this.end) {
                return C18P.A0p(sbA0l);
            }
            AnonymousClass001.A1G(sbA0l);
        }
    }
}
