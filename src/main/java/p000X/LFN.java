package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class LFN {
    public static int A00(HTZ htz) {
        int i;
        if (AnonymousClass001.A1P(htz.A05, 13647)) {
            i = 44;
        } else {
            if (!A07(htz)) {
                throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
            }
            i = 49;
        }
        return htz.getInt(i, 0);
    }

    public static HTZ A01(List list, int i) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HTZ htz = (HTZ) it.next();
            if (htz.A05 == i) {
                return htz;
            }
        }
        return null;
    }

    @NeverInline
    public static String A02(HTZ htz) {
        if (A07(htz)) {
            return htz.getString(55);
        }
        return null;
    }

    public static String A03(HTZ htz) {
        if (htz.A05 != 13647) {
            if (A07(htz)) {
                return htz.getString(43);
            }
            throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
        }
        String strA0E = htz.A0E();
        strA0E.getClass();
        String string = htz.getString(50);
        return string != null ? string : strA0E;
    }

    public static String A04(HTZ htz) {
        String strA0F;
        if (htz.A05 == 13647) {
            strA0F = htz.A0E();
        } else {
            if (!A07(htz)) {
                throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
            }
            Object objA01 = HTZ.A01(htz, 42);
            HTZ htzA01 = A01(objA01 instanceof List ? (List) objA01 : Collections.emptyList(), 15855);
            strA0F = htzA01 != null ? htzA01.A0F() : htz.A0E();
        }
        strA0F.getClass();
        return strA0F;
    }

    public static String A05(HTZ htz) {
        int i;
        if (AnonymousClass001.A1P(htz.A05, 13647)) {
            i = 40;
        } else {
            if (!A07(htz)) {
                throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
            }
            i = 45;
        }
        String string = htz.getString(i);
        return string != null ? string : ConstantsKt.CAMERA_ID_FRONT;
    }

    public static Map A06(C36624HaZ c36624HaZ, HTZ htz) {
        if (htz == null || !A07(htz) || htz.AnO(56) == null) {
            return AnonymousClass001.A0w();
        }
        return (Map) AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, htz.AnO(56));
    }

    @NeverInline
    public static boolean A07(HTZ htz) {
        return htz.A05 == 13784;
    }
}
