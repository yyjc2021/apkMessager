package p000X;

import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Fg */
/* loaded from: classes2.dex */
public abstract class AbstractC69313Fg {
    public static final AbstractC69313Fg A00;

    static {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(AnonymousClass001.A0w());
        if (mapUnmodifiableMap == null) {
            throw AnonymousClass001.A0R("Null splitInstallErrorCodeByModule");
        }
        C37J c37j = new C37J();
        c37j.A00 = null;
        c37j.A01 = mapUnmodifiableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c37j;
    }
}
