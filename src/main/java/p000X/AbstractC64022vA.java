package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.CompactHashMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: X.2vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64022vA implements Iterator {
    public int A00;
    public int A01;
    public int A02 = -1;
    public final /* synthetic */ CompactHashMap A03;

    public AbstractC64022vA(final CompactHashMap this$0) {
        this.A03 = this$0;
        this.A01 = this$0.A00;
        this.A00 = this$0.A05();
    }

    public Object A00(int entry) {
        Object[] objArr = ((C37Y) this).A00.A04;
        objArr.getClass();
        return objArr[entry];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 >= 0;
    }

    @Override // java.util.Iterator
    public Object next() {
        CompactHashMap compactHashMap = this.A03;
        if (compactHashMap.A00 != this.A01) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        int i = this.A00;
        this.A02 = i;
        Object objA00 = A00(i);
        this.A00 = compactHashMap.A06(this.A00);
        return objA00;
    }

    @Override // java.util.Iterator
    public void remove() {
        CompactHashMap compactHashMap = this.A03;
        if (compactHashMap.A00 != this.A01) {
            throw new ConcurrentModificationException();
        }
        Preconditions.checkState(C18O.A1S(this.A02), AbstractC50862Ofx.A00(0));
        this.A01 += 32;
        int i = this.A02;
        Object[] objArr = compactHashMap.A04;
        objArr.getClass();
        compactHashMap.remove(objArr[i]);
        this.A00 = compactHashMap.A07(this.A00, this.A02);
        this.A02 = -1;
    }
}
