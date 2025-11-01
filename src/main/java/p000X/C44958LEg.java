package p000X;

import android.os.Bundle;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Set;

/* renamed from: X.LEg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44958LEg extends LEV {
    public final Set A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C44958LEg(Set set, Set set2) {
        boolean zA1W = AbstractC93744aC.A1W(set);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS", AnonymousClass001.A0v(set));
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS", AnonymousClass001.A0v(set));
        super(bundleA0G, bundleA0G2, "android.credentials.TYPE_PASSWORD_CREDENTIAL", set2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, zA1W, zA1W);
        this.A00 = set;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C44958LEg() {
        C18170lm c18170lm = C18170lm.A00;
        this(c18170lm, c18170lm);
    }
}
