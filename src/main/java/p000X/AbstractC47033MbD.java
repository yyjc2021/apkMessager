package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.LinkedHashMap;

/* renamed from: X.MbD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47033MbD {
    public static final void A00(EnumC99524kr enumC99524kr, NG9 ng9, Integer num, Integer num2, String str) {
        Integer num3 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num3, C0RG.A15, num3, C0RG.A0C);
        BTP btp = ng9.A07.A09.A01;
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47039MbJ.A00(c99544ktA00, new BTK(enumC99524kr, C0RG.A01, num3), false, null);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (str != null) {
            linkedHashMapA10.put(TraceFieldType.Error, str);
        }
        if (num != null) {
            linkedHashMapA10.put("fail_reason", AbstractC47044MbO.A00(num));
        }
        if (num2 != null) {
            linkedHashMapA10.put("fail_description", AbstractC47043MbN.A00(num2));
        }
        c99544ktA00.A02(linkedHashMapA10);
        NG9.A01(ng9, c99544ktA00);
    }
}
