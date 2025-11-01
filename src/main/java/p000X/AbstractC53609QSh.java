package p000X;

import android.graphics.Rect;
import redex.C$StoreFenceHelper;

/* renamed from: X.QSh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53609QSh {
    public static final C52437PnJ A00(C53732QZv c53732QZv) {
        Object objA00 = c53732QZv.A00(C53732QZv.A0O);
        C24750yX.A0C(objA00);
        Rect rect = (Rect) objA00;
        Object objA002 = c53732QZv.A00(C53732QZv.A0P);
        C24750yX.A0C(objA002);
        Rect rect2 = (Rect) objA002;
        Object objA003 = c53732QZv.A00(C53732QZv.A0N);
        C24750yX.A0C(objA003);
        ((Number) objA003).intValue();
        Object objA004 = c53732QZv.A00(C53732QZv.A0M);
        C24750yX.A0C(objA004);
        int iA01 = AnonymousClass001.A01(objA004);
        if (iA01 != 0 && 1 != iA01) {
            throw AbstractC50864Ofz.A11("Could not convert camera facing from optic: ", iA01);
        }
        c53732QZv.A01(C53732QZv.A0V);
        c53732QZv.A01(C53732QZv.A0d);
        c53732QZv.A01(C53732QZv.A0Q);
        c53732QZv.A01(C53732QZv.A0X);
        c53732QZv.A01(C53732QZv.A0R);
        C18P.A1I(rect, rect2);
        C52437PnJ c52437PnJ = new C52437PnJ();
        c52437PnJ.A00 = rect;
        c52437PnJ.A01 = rect2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c53732QZv.A01(C53732QZv.A0T);
        return c52437PnJ;
    }

    public static final C52828Pu7 A01(C53759QaS c53759QaS) {
        int i;
        if (c53759QaS == null) {
            return null;
        }
        int iIntValue = c53759QaS.A00(C53759QaS.A0L).intValue();
        int iIntValue2 = c53759QaS.A00(C53759QaS.A0K).intValue();
        String str = (String) c53759QaS.A01(C53759QaS.A0S);
        int iIntValue3 = c53759QaS.A00(C53759QaS.A0M).intValue();
        int iIntValue4 = c53759QaS.A00(C53759QaS.A0J).intValue();
        if (iIntValue4 == 0) {
            i = 0;
        } else {
            i = 1;
            if (1 != iIntValue4) {
                throw AbstractC50864Ofz.A11("Could not convert camera facing from optic: ", iIntValue4);
            }
        }
        Object objA01 = c53759QaS.A01(C53759QaS.A0T);
        if (objA01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (AnonymousClass001.A1U(objA01)) {
            Object objA012 = c53759QaS.A01(C53759QaS.A0N);
            if (objA012 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ((Number) objA012).intValue();
        }
        Object objA013 = c53759QaS.A01(C53759QaS.A0a);
        if (objA013 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((Number) objA013).intValue();
        C52828Pu7 c52828Pu7 = new C52828Pu7();
        c52828Pu7.A02 = iIntValue;
        c52828Pu7.A01 = iIntValue2;
        c52828Pu7.A04 = str;
        c52828Pu7.A03 = iIntValue3;
        c52828Pu7.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52828Pu7;
    }
}
