package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6Fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131296Fy {
    public final Map A00;
    public final Map A01;
    public final Map A02;
    public final Set A03;
    public final Set A04;

    public C131296Fy() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        C24750yX.A0C(mapSynchronizedMap);
        this.A02 = mapSynchronizedMap;
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        C24750yX.A0C(setSynchronizedSet);
        this.A04 = setSynchronizedSet;
        Set setSynchronizedSet2 = Collections.synchronizedSet(new HashSet(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        C24750yX.A0C(setSynchronizedSet2);
        this.A03 = setSynchronizedSet2;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        C24750yX.A0C(mapSynchronizedMap2);
        this.A01 = mapSynchronizedMap2;
        Map mapSynchronizedMap3 = Collections.synchronizedMap(new HashMap(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        C24750yX.A0C(mapSynchronizedMap3);
        this.A00 = mapSynchronizedMap3;
    }
}
