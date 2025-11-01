package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.95A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95A {
    public final Map A00;
    public final Map A01;

    @NeverInline
    public C95A() {
        Map mapSynchronizedMap = Collections.synchronizedMap(AnonymousClass001.A0w());
        C24750yX.A0C(mapSynchronizedMap);
        this.A01 = mapSynchronizedMap;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(AnonymousClass001.A0w());
        C24750yX.A0C(mapSynchronizedMap2);
        this.A00 = mapSynchronizedMap2;
    }
}
