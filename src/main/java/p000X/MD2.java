package p000X;

import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MD2 extends AbstractC51900PMh {
    public final /* synthetic */ C50299OKu A00;

    public MD2(C50299OKu c50299OKu, ListIterator listIterator) {
        this.A00 = c50299OKu;
        if (listIterator == null) {
            throw null;
        }
        super.A00 = listIterator;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
