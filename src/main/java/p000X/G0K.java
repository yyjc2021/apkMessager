package p000X;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class G0K {
    public final Map A00;
    public final AtomicBoolean A01;

    public G0K() {
        Map mapSynchronizedMap = Collections.synchronizedMap(AnonymousClass001.A0w());
        C24750yX.A0C(mapSynchronizedMap);
        this.A00 = mapSynchronizedMap;
        this.A01 = AbstractC93744aC.A10();
    }
}
