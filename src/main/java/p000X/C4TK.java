package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4TK, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4TK {
    public static final String A00(String str) {
        C24750yX.A0G(str, 0);
        Iterator it = AbstractC18130li.A0N(str, new String[]{"&"}, 0).iterator();
        while (it.hasNext()) {
            List listA0w = C18O.A0w(AnonymousClass001.A0h(it), InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, 0);
            if (listA0w.size() == 2 && C24750yX.areEqual(listA0w.get(0), "thread_id")) {
                return AbstractC18130li.A0J(C18N.A0w(listA0w, 1), '\'');
            }
        }
        return null;
    }
}
