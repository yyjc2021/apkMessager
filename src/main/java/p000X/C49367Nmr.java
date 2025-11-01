package p000X;

import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.LinkedHashMap;

/* renamed from: X.Nmr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49367Nmr implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f2884$t;
    public final Object A00;
    public final Object A01;

    public C49367Nmr(Object obj, Object obj2, int i) {
        this.f2884$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        if (this.f2884$t != 0) {
            C5H9 c5h9 = (C5H9) this.A00;
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
            C18N.A0I(c5h9.A09).DBK(AbstractC93724aA.A00(112), "Error executing FetchZeroTokenQuery", th, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            abstractC62992t9.setException(th);
            return;
        }
        C110965Ii c110965Ii = (C110965Ii) this.A01;
        if (c110965Ii != null) {
            PushInfraMetaData pushInfraMetaData = (PushInfraMetaData) this.A00;
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            C24750yX.A0G(pushInfraMetaData, 0);
            String strA00 = AbstractC93724aA.A00(1427);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put("exception", message);
            C110965Ii.A00(c110965Ii, pushInfraMetaData, strA00, "", linkedHashMapA10);
        }
    }
}
