package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Mav */
/* loaded from: classes9.dex */
public abstract class AbstractC47028Mav {
    public static final Set A00(String str) {
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        if (listA0w != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA0w) {
                Iterator<E> it = EnumC46574MGb.A00.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (C24750yX.areEqual(((EnumC46574MGb) next).name(), obj)) {
                            if (next != null) {
                                arrayListA0t.add(next);
                            }
                        }
                    }
                }
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
            if (!setA0x.isEmpty()) {
                return setA0x;
            }
        }
        return AbstractC23750vr.A07(EnumC46574MGb.A07, EnumC46574MGb.A08);
    }
}
