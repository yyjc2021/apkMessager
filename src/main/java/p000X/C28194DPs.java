package p000X;

import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.DPs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28194DPs implements EAZ {
    public Context A00;
    public C23923BRa A01;
    public C26995Cmx A02;

    @Override // p000X.EAZ
    public C49332Fj AG2() {
        return C22690Apq.A00(this, 44);
    }

    @Override // p000X.EAZ
    public int AI7() {
        return 2132031508;
    }

    @Override // p000X.EAZ
    public EnumC34131dQ BSq() {
        return EnumC34131dQ.A3Z;
    }

    @Override // p000X.EAZ
    public String DDj() {
        return C0RB.A00(C18N.A0F(this.A00), Integer.valueOf(this.A01.A01.A02), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
    }
}
