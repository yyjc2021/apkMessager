package p000X;

import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.DPq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28192DPq implements EAZ {
    public Context A00;
    public C23923BRa A01;

    @Override // p000X.EAZ
    public C49332Fj AG2() {
        return C22690Apq.A00(this, 43);
    }

    @Override // p000X.EAZ
    public int AI7() {
        return 2132031506;
    }

    @Override // p000X.EAZ
    public EnumC34131dQ BSq() {
        return EnumC34131dQ.A4h;
    }

    @Override // p000X.EAZ
    public String DDj() {
        return C0RB.A00(C18N.A0F(this.A00), Integer.valueOf(this.A01.A01.A01), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
    }
}
