package p000X;

import java.util.Iterator;

/* renamed from: X.16I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16I extends AbstractC266015v implements Iterator, C0SI {
    @Override // java.util.Iterator
    public Object next() {
        A00();
        int i = this.A01;
        C0GK c0gk = this.A03;
        C0GK c0gk2 = C0GK.A00;
        if (i >= c0gk.length) {
            throw AnonymousClass001.A14();
        }
        this.A01 = i + 1;
        this.A02 = i;
        Object[] objArr = c0gk.valuesArray;
        C24750yX.A0F(objArr);
        Object obj = objArr[this.A02];
        A01();
        return obj;
    }
}
