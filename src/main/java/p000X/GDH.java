package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GDH {
    public final List A00 = AnonymousClass001.A0t();

    public final H65 A00() {
        List list = this.A00;
        H65 h65 = new H65();
        h65.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return h65;
    }

    public final void A01(HOV hov) {
        List list = this.A00;
        H64 h64 = new H64();
        h64.A00 = hov;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(h64);
    }

    public final void A02(HOV hov) {
        this.A00.add(hov);
    }
}
