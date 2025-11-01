package p000X;

import android.content.Context;
import java.util.List;

/* renamed from: X.GLp */
/* loaded from: classes7.dex */
public abstract class AbstractC34392GLp {
    public static final List A00(Context context) {
        C34421dv c34421dv = C34323GIe.A03;
        return AbstractC16250gj.A1H(new C34323GIe(C0RG.A00, C18N.A0t(context, 2132029166), false), new C34323GIe(C0RG.A01, C18N.A0t(context, 2132029167), false), new C34323GIe(C0RG.A0C, C18N.A0t(context, 2132029168), false));
    }

    public static final List A01(Context context) {
        C24750yX.A0G(context, 0);
        C34421dv c34421dv = C34323GIe.A03;
        C34323GIe c34323GIe = new C34323GIe(C0RG.A0N, C18N.A0t(context, 2132026069), false);
        C34323GIe c34323GIe2 = new C34323GIe(C0RG.A0j, C18N.A0t(context, 2132026067), false);
        C34323GIe c34323GIe3 = new C34323GIe(C0RG.A0Y, C18N.A0t(context, 2132026059), false);
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.add(c34323GIe);
        c09hA1O.add(c34323GIe2);
        if (!C34323GIe.A03.A01()) {
            c09hA1O.add(c34323GIe3);
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A02(Context context, int i) {
        C34323GIe[] c34323GIeArr;
        String strA0t;
        Integer num;
        List listA0e;
        C24750yX.A0G(context, 0);
        C34421dv c34421dvA0E = ECI.A0E();
        C34421dv c34421dv = C34323GIe.A03;
        List listA07 = C24750yX.A07(new C34323GIe(C0RG.A0N, C18N.A0t(context, 2132026069), false));
        if (i == 1) {
            c34323GIeArr = new C34323GIe[2];
            c34323GIeArr[0] = new C34323GIe(C0RG.A0u, C18N.A0t(context, 2132026064), false);
            strA0t = C18N.A0t(context, 2132026067);
            num = C0RG.A0j;
        } else {
            if (i != 2) {
                listA0e = C17700kr.A00;
                if (!c34421dvA0E.A01()) {
                    return listA0e;
                }
                return AbstractC12100Xa.A0f(new C34323GIe(C0RG.A0Y, C18N.A0t(context, 2132026059), false), listA0e);
            }
            c34323GIeArr = new C34323GIe[2];
            c34323GIeArr[0] = new C34323GIe(C0RG.A0j, C18N.A0t(context, 2132026067), false);
            strA0t = C18N.A0t(context, 2132026064);
            num = C0RG.A0u;
        }
        c34323GIeArr[1] = new C34323GIe(num, strA0t, false);
        listA0e = AbstractC12100Xa.A0e(AbstractC16250gj.A1H(c34323GIeArr), listA07);
        if (!c34421dvA0E.A01()) {
        }
    }
}
