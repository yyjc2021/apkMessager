package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;

/* renamed from: X.01y */
/* loaded from: classes.dex */
public abstract class AbstractC055801y {
    public static volatile boolean A00;

    public static void A00() {
        A00 = true;
    }

    public static boolean A01(int i) {
        C055401p c055401p;
        return (!A00 || (c055401p = C055401p.A0C) == null || C055401p.A03(c055401p, i) == null) ? false : true;
    }

    public static boolean A02(String str) {
        C055401p c055401p;
        return A00 && (c055401p = C055401p.A0C) != null && (c055401p.A03.get() & 8) != 0 && TraceEvents.isEnabled(ProvidersRegistry.A00.A01(str));
    }
}
