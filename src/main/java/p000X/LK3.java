package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LK3 extends AbstractC57294Skh {

    /* renamed from: $t */
    public final int f2714$t;
    public final Object A00;

    public LK3(Object obj, int i) {
        this.f2714$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC57294Skh
    public void A01(int i, CharSequence charSequence) {
        Object next;
        C03R c03rA17;
        if (1 - this.f2714$t == 0) {
            C24750yX.A0G(charSequence, 1);
            Iterator itA12 = AnonymousClass001.A12(NDO.A03);
            while (true) {
                if (!itA12.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = itA12.next();
                    if (((Set) ((Map.Entry) next).getValue()).contains(Integer.valueOf(i))) {
                        break;
                    }
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry == null || (c03rA17 = (C03R) entry.getKey()) == null) {
                c03rA17 = C18N.A17("NotAllowedError", null);
            }
            NDO ndo = (NDO) this.A00;
            MMG mmg = new MMG((String) c03rA17.first, (String) c03rA17.second, false);
            C46531MEd c46531MEd = new C46531MEd();
            c46531MEd.A00 = mmg;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ndo.A02.DGA(c46531MEd);
        }
    }

    @Override // p000X.AbstractC57294Skh
    public void A02(C57118Sel c57118Sel) {
        if (1 - this.f2714$t == 0) {
            int i = c57118Sel.A00;
            Integer num = i != 1 ? i != 2 ? C0RG.A00 : C0RG.A01 : C0RG.A0C;
            NDO ndo = (NDO) this.A00;
            MGA mga = MGA.A04;
            C24750yX.A0G(num, 2);
            C46532MEe c46532MEe = new C46532MEe();
            c46532MEe.A00 = mga;
            c46532MEe.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ndo.A02.DGA(c46532MEe);
        }
    }
}
