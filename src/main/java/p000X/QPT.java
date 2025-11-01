package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QPT {
    public Map A02 = C18N.A10();
    public Map A01 = C18N.A10();
    public List A00 = AnonymousClass001.A0t();

    public QPT() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final List A00(String str) {
        C24750yX.A0G(str, 0);
        List listA0y = AbstractC44810L6p.A0y(str, this.A01);
        return listA0y == null ? C17700kr.A00 : listA0y;
    }

    public final boolean A01(String str) {
        C24750yX.A0G(str, 0);
        return AbstractC22359AkK.A1Y(this.A02.get(str));
    }
}
