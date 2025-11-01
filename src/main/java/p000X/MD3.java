package p000X;

import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MD3 extends AbstractC51900PMh {
    public final /* synthetic */ C50300OKv A00;

    public MD3(C50300OKv c50300OKv, ListIterator listIterator) {
        this.A00 = c50300OKv;
        if (listIterator == null) {
            throw null;
        }
        super.A00 = listIterator;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
