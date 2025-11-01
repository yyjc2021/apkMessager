package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.HashBiMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RXL implements Iterator {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final /* synthetic */ AbstractC55231Rcx A04;

    public RXL(final AbstractC55231Rcx this$0) {
        this.A04 = this$0;
        HashBiMap hashBiMap = this$0.A00;
        this.A01 = hashBiMap.A00;
        this.A02 = -1;
        this.A00 = hashBiMap.A01;
        this.A03 = hashBiMap.A02;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.A04.A00.A01 == this.A00) {
            return this.A01 != -2 && this.A03 > 0;
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    public Object next() {
        Object c51920PNb;
        Object[] objArr;
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        AbstractC55231Rcx abstractC55231Rcx = this.A04;
        int i = this.A01;
        if (abstractC55231Rcx instanceof POA) {
            objArr = ((POA) abstractC55231Rcx).A00.A0C;
        } else {
            if (!(abstractC55231Rcx instanceof PO9)) {
                if (abstractC55231Rcx instanceof PO7) {
                    HashBiMap hashBiMap = abstractC55231Rcx.A00;
                    C51919PNa c51919PNa = new C51919PNa();
                    c51919PNa.A01 = hashBiMap;
                    c51919PNa.A02 = hashBiMap.A0C[i];
                    c51919PNa.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51920PNb = c51919PNa;
                } else {
                    c51920PNb = new C51920PNb(((PO8) abstractC55231Rcx).A00, i);
                }
                this.A02 = i;
                this.A01 = abstractC55231Rcx.A00.A09[i];
                this.A03--;
                return c51920PNb;
            }
            objArr = ((PO9) abstractC55231Rcx).A00.A0B;
        }
        c51920PNb = objArr[i];
        this.A02 = i;
        this.A01 = abstractC55231Rcx.A00.A09[i];
        this.A03--;
        return c51920PNb;
    }

    @Override // java.util.Iterator
    public void remove() {
        HashBiMap hashBiMap = this.A04.A00;
        if (hashBiMap.A01 != this.A00) {
            throw new ConcurrentModificationException();
        }
        Preconditions.checkState(AbstractC93754aD.A1U(this.A02, -1), "no calls to next() since the last call to remove()");
        int i = this.A02;
        HashBiMap.A09(hashBiMap, i, C1AH.A02(hashBiMap.A0B[i]), C1AH.A02(hashBiMap.A0C[i]));
        if (this.A01 == hashBiMap.A02) {
            this.A01 = this.A02;
        }
        this.A02 = -1;
        this.A00 = hashBiMap.A01;
    }
}
