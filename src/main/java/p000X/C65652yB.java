package p000X;

import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.2yB */
/* loaded from: classes2.dex */
public final class C65652yB {
    public static int A02 = -2;
    public final C0M4 A00 = C271818c.A00(16518);
    public final C0M4 A01 = C271818c.A00(131140);

    @NeverInline
    public void A00() {
        if (C02P.A0D.equals(((C02S) this.A01.get()).A02) && A02 == -2) {
            A02 = -1;
        }
    }

    public void A01(String str, Throwable th) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("state", str);
        mapA0w.put("exception_type", AnonymousClass001.A0Y(th));
        mapA0w.put("exception_message", th.getMessage());
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A00.get()), C1OD.A04, "login_event_client");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f(TraceFieldType.AdhocEventName, "oauth_token_fetch_state");
            c62112rgA00.A6Z("event_info", mapA0w);
            c62112rgA00.Beo();
        }
    }
}
