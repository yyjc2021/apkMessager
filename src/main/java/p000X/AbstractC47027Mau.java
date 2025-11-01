package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: X.Mau */
/* loaded from: classes9.dex */
public abstract class AbstractC47027Mau {
    public static final Set A00(String str) {
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        if (listA0w != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA0w) {
                EnumC46573MGa[] enumC46573MGaArrValues = EnumC46573MGa.values();
                int length = enumC46573MGaArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        EnumC46573MGa enumC46573MGa = enumC46573MGaArrValues[i];
                        if (C24750yX.areEqual(enumC46573MGa.name(), obj)) {
                            arrayListA0t.add(enumC46573MGa);
                            break;
                        }
                        i++;
                    }
                }
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
            if (!setA0x.isEmpty()) {
                return setA0x;
            }
        }
        return AbstractC23750vr.A07(EnumC46573MGa.A07, EnumC46573MGa.A08);
    }
}
