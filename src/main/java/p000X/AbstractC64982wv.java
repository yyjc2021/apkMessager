package p000X;

import android.os.Bundle;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.2wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64982wv {
    public int A00;
    public long A02;
    public String A04;
    public String A05;
    public long A03 = AbstractC1081355v.A06;
    public int A01 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;

    public AbstractC1081355v A00() {
        C675234l c675234l = (C675234l) this;
        String str = c675234l.A05;
        String str2 = c675234l.A04;
        String str3 = c675234l.A02;
        Bundle bundle = c675234l.A00;
        long j = c675234l.A03;
        long j2 = ((AbstractC64982wv) c675234l).A02;
        return new C675334m(bundle, c675234l.A01, str, str2, str3, ((AbstractC64982wv) c675234l).A00, ((AbstractC64982wv) c675234l).A01, j, j2);
    }
}
