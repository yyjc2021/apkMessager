package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;

/* renamed from: X.1ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38561ld implements Serializable {
    public static C38561ld A00 = new C38561ld();
    public static final long serialVersionUID = 1;
    public final int _maxNestingDepth = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;

    public void A00(int i) {
        int i2 = this._maxNestingDepth;
        if (i > i2) {
            throw new C79403mW(String.format("Document nesting depth (%d) exceeds the maximum allowed (%d, from %s)", Integer.valueOf(i), Integer.valueOf(i2), AbstractC10760Rg.A0k("`StreamWriteConstraints.", "getMaxNestingDepth", "()`")));
        }
    }
}
