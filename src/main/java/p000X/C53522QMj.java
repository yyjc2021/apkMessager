package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QMj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53522QMj {
    public List A00 = AnonymousClass001.A0t();

    public C53522QMj() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C39121mv c39121mv, Object obj) throws Exception {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) list.get(i);
            C105484xK c105484xKA1L = c39121mv.A1L(abstractC78133k5.A1A());
            c105484xKA1L.A22();
            anonymousClass581.A0O(obj, c105484xKA1L, c4mv);
        }
    }
}
