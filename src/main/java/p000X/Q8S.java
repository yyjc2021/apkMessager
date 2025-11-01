package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class Q8S {
    public static void A00(PfR pfR, C53763Qaa c53763Qaa, C54044Qmv c54044Qmv, AbstractC52839PuI abstractC52839PuI) throws C52286Pjt {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E != null) {
            int size = mapA0E.size();
            for (int i = 0; i < size; i++) {
                C53778Qax c53778Qax = (C53778Qax) AbstractC50863Ofy.A0o(mapA0E, i);
                if (c53778Qax != null) {
                    C53936QjG c53936QjGA01 = c53778Qax.A01();
                    c53936QjGA01.A04.clear();
                    Iterator itA00 = C53778Qax.A00(c53778Qax);
                    while (itA00.hasNext()) {
                        C52891PvD c52891PvDA0W = AbstractC50863Ofy.A0W(itA00);
                        try {
                            C53897QiD c53897QiDA00 = c52891PvDA0W.A00();
                            abstractC52839PuI.A02(c53897QiDA00);
                            c53936QjGA01.A03(c53897QiDA00.A00());
                        } catch (IllegalArgumentException e) {
                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("error mutating media segment: %s", c52891PvDA0W);
                            C24750yX.A0C(strLocaleSafe);
                            throw new C52286Pjt(strLocaleSafe, e);
                        }
                    }
                    abstractC52839PuI.A01(c53936QjGA01);
                    c53763Qaa.A04(new C53778Qax(c53936QjGA01));
                }
            }
            List<C53906QiN> listA14 = AbstractC50863Ofy.A14(pfR, c54044Qmv.A00);
            if (listA14 != null) {
                for (C53906QiN c53906QiN : listA14) {
                    c53763Qaa.A01(c53906QiN.A00, pfR, c53906QiN.A01);
                }
            }
        }
    }
}
