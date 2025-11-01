package p000X;

import java.util.HashMap;
import java.util.UUID;

/* renamed from: X.O1z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49873O1z implements OVF {
    @Override // p000X.OVF
    public /* bridge */ /* synthetic */ void CcJ(Object obj) {
        MX4 mx4 = (MX4) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("session_id", UUID.randomUUID().toString());
        mapA0w.put("flow_name", "FBPAY_HUB");
        Throwable th = mx4.A01;
        if (th != null) {
            mapA0w.put("throwable", th);
        }
        C95914eP.A0A().A00.Beu(mx4.A01 == null ? "fbpay_auth_ticket_query_success" : "fbpay_auth_ticket_query_fail", mapA0w);
    }
}
