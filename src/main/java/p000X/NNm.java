package p000X;

import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NNm {
    public static final EnumC99524kr A00(C48213Mw2 c48213Mw2, Integer num) {
        Object objPrevious;
        BTK btk;
        C24750yX.A0I(c48213Mw2, num);
        ListIterator listIteratorA0z = AbstractC93744aC.A0z((List) c48213Mw2.A0H.A02);
        while (true) {
            if (!listIteratorA0z.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIteratorA0z.previous();
            BTS bts = (BTS) objPrevious;
            if (((BTK) bts.A01).A00 == num && bts.A00 == C0RG.A0C) {
                break;
            }
        }
        BTS bts2 = (BTS) objPrevious;
        if (bts2 == null || (btk = (BTK) bts2.A01) == null) {
            return null;
        }
        return (EnumC99524kr) btk.A01;
    }

    public static final EnumC99524kr A01(C48213Mw2 c48213Mw2, Integer num) {
        Object objPrevious;
        BTK btk;
        C24750yX.A0G(num, 1);
        ListIterator listIteratorA0z = AbstractC93744aC.A0z((List) c48213Mw2.A0H.A02);
        while (true) {
            if (!listIteratorA0z.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIteratorA0z.previous();
            BTS bts = (BTS) objPrevious;
            if (((BTK) bts.A01).A00 == num && bts.A00 == C0RG.A01) {
                break;
            }
        }
        BTS bts2 = (BTS) objPrevious;
        if (bts2 == null || (btk = (BTK) bts2.A01) == null) {
            return null;
        }
        return (EnumC99524kr) btk.A01;
    }

    public static final boolean A02(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        Integer num = C0RG.A00;
        return A04(c48213Mw2, new BTK(EnumC99524kr.A03, num, num)) || A04(c48213Mw2, new BTK(EnumC99524kr.A04, num, num));
    }

    public static final boolean A03(C48213Mw2 c48213Mw2, BTK btk) {
        List listA0y;
        C24750yX.A0G(c48213Mw2, 0);
        String str = c48213Mw2.A0O.A01;
        if (str == null || (listA0y = AbstractC44810L6p.A0y(str, (Map) c48213Mw2.A0H.A01)) == null) {
            return false;
        }
        return listA0y.contains(new BTS(btk, C0RG.A01));
    }

    public static final boolean A04(C48213Mw2 c48213Mw2, BTK btk) {
        String strA03;
        List listA0y;
        String str = c48213Mw2.A0O.A01;
        if (str == null || (strA03 = NQ1.A03(str)) == null || (listA0y = AbstractC44810L6p.A0y(strA03, (Map) c48213Mw2.A0H.A00)) == null) {
            return false;
        }
        return listA0y.contains(new BTS(btk, C0RG.A0N));
    }
}
