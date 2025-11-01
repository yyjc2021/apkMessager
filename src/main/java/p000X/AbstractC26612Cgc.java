package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cgc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26612Cgc {
    public static final C0GK A00(String str) throws NumberFormatException {
        C0GK c0gk = new C0GK();
        Iterator it = C18O.A0w(str, ";", 0).iterator();
        while (it.hasNext()) {
            List listA0w = C18O.A0w(AnonymousClass001.A0h(it), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            if (listA0w.size() >= 3) {
                Object obj = listA0w.get(0);
                String strA0w = C18N.A0w(listA0w, 1);
                String strA0w2 = C18N.A0w(listA0w, 2);
                Integer numValueOf = null;
                if (!C24750yX.areEqual(strA0w, "_")) {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(strA0w));
                    } catch (NumberFormatException unused) {
                    }
                }
                if (!C24750yX.areEqual(strA0w2, "_")) {
                    try {
                        Integer.parseInt(strA0w2);
                    } catch (NumberFormatException unused2) {
                    }
                }
                C24750yX.A0G(obj, 1);
                C26091CRk c26091CRk = new C26091CRk();
                c26091CRk.A00 = numValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0gk.put(obj, c26091CRk);
            }
        }
        return c0gk.A06();
    }
}
