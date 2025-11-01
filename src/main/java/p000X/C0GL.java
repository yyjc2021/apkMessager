package p000X;

import java.util.Iterator;

/* renamed from: X.0GL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GL extends AbstractC266015v implements Iterator, C0SI {
    @Override // java.util.Iterator
    public Object next() {
        C0GK c0gk = this.A03;
        C0GK c0gk2 = C0GK.A00;
        if (c0gk.modCount != this.A00) {
            A00();
        }
        int i = this.A01;
        if (i >= c0gk.length) {
            throw AnonymousClass001.A14();
        }
        this.A01 = i + 1;
        this.A02 = i;
        Object obj = c0gk.keysArray[i];
        A01();
        return obj;
    }
}
