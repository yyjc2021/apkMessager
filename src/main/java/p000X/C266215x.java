package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.15x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C266215x {
    public final C0K4 A00 = AnonymousClass016.A00(C0RG.A0C, C16E.A00);

    public Set A00() {
        String str = ((C16390h0) this.A00.getValue()).A2X;
        if (str == null) {
            C16390h0.A00(str);
            throw C0RU.createAndThrow();
        }
        List listA0N = AbstractC18130li.A0N(str, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0N);
        Iterator it = listA0N.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC18130li.A0A(AnonymousClass001.A0h(it)).toString());
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = arrayListA1R.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayListA0t.add(next);
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }
}
