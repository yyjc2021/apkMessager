package p000X;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.2GC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2GC {
    public final Map A00;

    public C2GC() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A00 = mapSynchronizedMap;
    }
}
