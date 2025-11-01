package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXV implements Iterator, C0SI {
    public int A00 = -1;
    public boolean A01;
    public final /* synthetic */ C52824Pu3 A02;

    public RXV(C52824Pu3 c52824Pu3) {
        this.A02 = c52824Pu3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 + 1 < this.A02.A01.A00();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        this.A01 = true;
        C0AF c0af = this.A02.A01;
        int i = this.A00 + 1;
        this.A00 = i;
        return c0af.A05(i);
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.A01) {
            throw AnonymousClass001.A0P("You must call next() before you can remove an element");
        }
        C0AF c0af = this.A02.A01;
        ((AbstractC53780Qb1) c0af.A05(this.A00)).A00 = null;
        int i = this.A00;
        Object[] objArr = c0af.A03;
        Object obj = objArr[i];
        Object obj2 = AbstractC07690Bw.A00;
        if (obj != obj2) {
            objArr[i] = obj2;
            c0af.A01 = true;
        }
        this.A00 = i - 1;
        this.A01 = false;
    }
}
