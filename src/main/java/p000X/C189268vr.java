package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.8vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189268vr {
    public final int A00;
    public final HashMap A01;
    public final Set A02;
    public final ConcurrentHashMap A03;

    public C189268vr(Set set, int i) {
        C24750yX.A0G(set, 2);
        this.A00 = i;
        this.A02 = set;
        this.A01 = AnonymousClass001.A0w();
        this.A03 = new ConcurrentHashMap();
    }

    public C189268vr() {
        this(AnonymousClass001.A0x(), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
    }
}
