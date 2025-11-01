package p000X;

import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D2Q {
    public static final AtomicReference A00 = new AtomicReference(null);

    public static final CZI A00(BQM bqm) {
        Integer num;
        if (bqm == null) {
            return null;
        }
        CMH cmh = bqm.A00;
        if (cmh == null) {
            num = null;
        } else {
            String string = cmh.toString();
            if (string != null) {
                Integer[] numArrA00 = C0RG.A00(4);
                int length = numArrA00.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    num = numArrA00[i];
                    if (!AbstractC26620Cgk.A00(num).equalsIgnoreCase(string)) {
                        i++;
                    } else if (num == null) {
                        break;
                    }
                }
                num = C0RG.A00;
            } else {
                num = C0RG.A00;
            }
        }
        String str = bqm.A02;
        String str2 = bqm.A03;
        String str3 = bqm.A05;
        String str4 = bqm.A06;
        String str5 = bqm.A07;
        String str6 = bqm.A01;
        String str7 = bqm.A04;
        CZI czi = new CZI();
        czi.A00 = num;
        czi.A02 = str;
        czi.A03 = str2;
        czi.A05 = str3;
        czi.A06 = str4;
        czi.A07 = str5;
        czi.A01 = str6;
        czi.A04 = str7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return czi;
    }
}
