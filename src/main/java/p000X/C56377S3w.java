package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.S3w, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56377S3w<E> extends C81863qz<E> implements Set<E>, C0SM {
    public C2JQ A00;

    @Override // p000X.C81863qz, java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.A00.A0C(obj);
    }

    @Override // p000X.C81863qz, java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return this.A00.A0B(collection);
    }

    @Override // p000X.C81863qz, java.util.Set, java.util.Collection
    public void clear() {
        this.A00.A06();
    }

    @Override // p000X.C81863qz, java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new RXW(this);
    }

    @Override // p000X.C81863qz, java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.A00.A0D(obj);
    }

    @Override // p000X.C81863qz, java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        C2JQ c2jq = this.A00;
        int i = c2jq.A01;
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            c2jq.A09(it.next());
        }
        return i != c2jq.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    @Override // p000X.C81863qz, java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        C2JQ c2jq = this.A00;
        Object[] objArr = c2jq.A03;
        int i = c2jq.A01;
        long[] jArr = c2jq.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                    for (int i3 = 0; i3 < iA06; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i2 << 3) + i3;
                            if (!AbstractC12100Xa.A15(collection, objArr[i4])) {
                                c2jq.A07(i4);
                            }
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != c2jq.A01;
    }
}
