package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Coj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27092Coj {
    public String A00;
    public Map A01;

    public static final CTA A00(C27092Coj c27092Coj, int i) {
        Map map = c27092Coj.A01;
        Integer numValueOf = Integer.valueOf(i);
        Object obj = map.get(numValueOf);
        Object obj2 = obj;
        if (obj == null) {
            String strA0P = AbstractC10760Rg.A0P(c27092Coj.A00, ':', i);
            C24750yX.A0G(strA0P, 1);
            CTA cta = new CTA();
            cta.A02 = strA0P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            CTA ctaA00 = i > 0 ? A00(c27092Coj, i - 1) : (CTA) AbstractC93744aC.A0h(c27092Coj.A01, 0);
            cta.A01 = ctaA00;
            if (ctaA00 != null) {
                ctaA00.A00 = cta;
            }
            map.put(numValueOf, cta);
            obj2 = cta;
        }
        return (CTA) obj2;
    }
}
