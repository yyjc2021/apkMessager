package p000X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public final class PaK extends PaN {
    public static final Set A03;
    public float A00;
    public float A01;
    public float A02;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A03 = hashSetA0x;
        AnonymousClass001.A1J(hashSetA0x, 14);
    }

    @Override // p000X.PaO, p000X.QQ6
    public boolean A04(int i) {
        return Math.abs(this.A00) >= this.A02 && super.A04(i);
    }

    @Override // p000X.PaO
    public boolean A07() {
        if (super.A07()) {
            return true;
        }
        HashMap map = ((PaO) this).A03;
        List list = ((PaO) this).A04;
        return AbstractC50863Ofy.A00(QQ6.A03(C18N.A0p(list), map, list), 90.0d) > ((double) this.A01);
    }

    @Override // p000X.PaN
    public void A09() {
        super.A09();
        throw AnonymousClass001.A0R("onSidewaysShoveEnd");
    }
}
