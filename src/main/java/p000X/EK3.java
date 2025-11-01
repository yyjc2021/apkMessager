package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EK3 {
    public static final String A00(C93814aK c93814aK) {
        if (c93814aK == null) {
            return "u";
        }
        int iA01 = c93814aK.A01();
        return iA01 != 0 ? iA01 != 1 ? iA01 != 8 ? iA01 == 9 ? "r_p" : "u" : "r_l" : MDo.__redex_internal_original_name : OG9.__redex_internal_original_name;
    }

    public static void A01(C93814aK c93814aK, Object obj, Map map, long j) {
        map.put("is_landscape_mode", A00(c93814aK));
        map.put("view_duration", String.valueOf(j));
        map.put("expose_duration", obj);
        map.put("is_mine", "false");
        map.put("montage_position", ConstantsKt.CAMERA_ID_FRONT);
        map.put("montage_size", ConstantsKt.CAMERA_ID_BACK);
        map.put("is_last_in_session", "true");
    }

    public final boolean A02(C30291EGv c30291EGv, String str, int i, int i2, int i3, int i4) {
        if (ECH.A1a(C0RG.A0u, str) || ECH.A1a(C0RG.A03, str)) {
            return true;
        }
        if (!ECH.A1a(C0RG.A00, str) && !ECH.A1a(C0RG.A01, str) && !ECH.A1a(C0RG.A0Y, str)) {
            return false;
        }
        if (!ECH.A1a(C0RG.A0Y, str) && i3 != i4 - 1) {
            return false;
        }
        Iterable iterableA09 = AbstractC066207a.A09(i + 1, i2);
        if ((iterableA09 instanceof Collection) && ((Collection) iterableA09).isEmpty()) {
            return true;
        }
        Iterator it = iterableA09.iterator();
        while (it.hasNext()) {
            C30294EGz c30294EGzA07 = c30291EGv.A07(((AbstractC09700Me) it).A00());
            if (c30294EGzA07 != null && c30294EGzA07.A00 == 1) {
                return false;
            }
        }
        return true;
    }
}
