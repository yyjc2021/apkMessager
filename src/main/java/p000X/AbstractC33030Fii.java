package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.LinkedHashMap;

/* renamed from: X.Fii, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33030Fii {
    public static LinkedHashMap A00(int i) {
        String strA0V = "until_i_turn_it_back_on";
        LinkedHashMap linkedHashMapA07 = C05A.A07(new C03R("15_min", ConstantsKt.CAMERA_ID_FRONT), new C03R("1_hour", ConstantsKt.CAMERA_ID_FRONT), new C03R("8_hour", ConstantsKt.CAMERA_ID_FRONT), new C03R("24_hour", ConstantsKt.CAMERA_ID_FRONT), new C03R("until_i_turn_it_back_on", ConstantsKt.CAMERA_ID_FRONT));
        if (i == 0) {
            strA0V = "15_min";
        } else if (i == 1) {
            strA0V = "1_hour";
        } else if (i == 2) {
            strA0V = "8_hour";
        } else if (i == 3) {
            strA0V = "24_hour";
        } else if (i != 4) {
            strA0V = AbstractC10760Rg.A0V("unknown_mute_option_", i);
        }
        linkedHashMapA07.put(strA0V, ConstantsKt.CAMERA_ID_BACK);
        return linkedHashMapA07;
    }
}
