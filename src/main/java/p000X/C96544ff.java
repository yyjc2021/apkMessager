package p000X;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.4ff */
/* loaded from: classes4.dex */
public final class C96544ff {
    public final AtomicLong A00 = new AtomicLong(System.currentTimeMillis());

    public Bundle A00(C5RC c5rc) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable(ECE.A00(470), c5rc);
        bundleA0G.putLong("paramsId", this.A00.incrementAndGet());
        return bundleA0G;
    }
}
