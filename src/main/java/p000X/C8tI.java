package p000X;

import android.content.res.Resources;
import java.text.NumberFormat;

/* renamed from: X.8tI */
/* loaded from: classes5.dex */
public abstract class C8tI {
    public static final Integer A00(float f) {
        for (Integer num : C0RG.A00(3)) {
            if (Float.compare(C8tH.A00(num), f) == 0) {
                return num;
            }
        }
        return C0RG.A00;
    }

    public static final String A01(Resources resources, Integer num) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        C24750yX.A0C(numberInstance);
        float fA00 = C8tH.A00(num);
        numberInstance.setMinimumFractionDigits(!AnonymousClass001.A1O(((fA00 % 1.0f) > 0.0f ? 1 : ((fA00 % 1.0f) == 0.0f ? 0 : -1))) ? 1 : 0);
        String strA0l = AbstractC93744aC.A0l(resources, numberInstance.format(Float.valueOf(fA00)), 2132033361);
        C24750yX.A0C(strA0l);
        return strA0l;
    }
}
