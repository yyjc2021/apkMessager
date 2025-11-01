package p000X;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30651Ow {
    public final int A00;
    public final int A01;
    public final long A02;
    public final Map A03;
    public final Set A04;

    public C30651Ow(int i, int i2, long j) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A03 = mapSynchronizedMap;
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        C24750yX.A0C(setSynchronizedSet);
        this.A04 = setSynchronizedSet;
    }
}
