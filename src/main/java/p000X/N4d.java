package p000X;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class N4d {
    public static final void A00(C48213Mw2 c48213Mw2, BTS bts) {
        C24750yX.A0G(c48213Mw2, 0);
        BTQ btq = c48213Mw2.A0H;
        btq.A02 = AbstractC12100Xa.A0f(bts, (Collection) btq.A02);
        String str = c48213Mw2.A0O.A01;
        if (str != null) {
            ((List) AbstractC165637oT.A0u(str, (Map) btq.A01)).add(bts);
            String strA03 = NQ1.A03(str);
            if (strA03 != null) {
                ((List) AbstractC165637oT.A0u(strA03, (Map) btq.A00)).add(bts);
            }
        }
    }

    public static void A01(C48213Mw2 c48213Mw2, BTK btk, Integer num) {
        A00(c48213Mw2, new BTS(btk, num));
    }
}
