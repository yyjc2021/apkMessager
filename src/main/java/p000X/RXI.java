package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class RXI implements Iterator {
    public int A00;
    public int A01;
    public int A02;
    public final /* synthetic */ C55226Rcr A03;

    public /* synthetic */ RXI(C55226Rcr c55226Rcr) {
        this.A03 = c55226Rcr;
        this.A00 = c55226Rcr.A00;
        this.A01 = c55226Rcr.isEmpty() ? -1 : 0;
        this.A02 = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A01 >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object next() {
        Object[] objArr;
        Object pmy;
        int i;
        C55226Rcr c55226Rcr = this.A03;
        if (c55226Rcr.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        int i2 = this.A01;
        this.A02 = i2;
        if (this instanceof C51896PMd) {
            objArr = ((C51896PMd) this).A00.A05;
        } else {
            if (this instanceof C51895PMc) {
                pmy = new PMY(((C51895PMc) this).A00, i2);
                i = this.A01 + 1;
                if (i >= c55226Rcr.A01) {
                    i = -1;
                }
                this.A01 = i;
                return pmy;
            }
            objArr = ((C51894PMb) this).A00.A04;
        }
        objArr.getClass();
        pmy = objArr[i2];
        i = this.A01 + 1;
        if (i >= c55226Rcr.A01) {
        }
        this.A01 = i;
        return pmy;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C55226Rcr c55226Rcr = this.A03;
        int i = c55226Rcr.A00;
        int i2 = this.A00;
        if (i != i2) {
            throw new ConcurrentModificationException();
        }
        int i3 = this.A02;
        if (!C18O.A1S(i3)) {
            throw AnonymousClass001.A0P("no calls to next() since the last call to remove()");
        }
        this.A00 = i2 + 32;
        Object[] objArr = c55226Rcr.A04;
        objArr.getClass();
        c55226Rcr.remove(objArr[i3]);
        this.A01--;
        this.A02 = -1;
    }
}
