package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhH */
/* loaded from: classes7.dex */
public final class C34902GhH implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PushTraceInfoConfirmationMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("event_info", "device_received"));
        arrayListA0t.add(new BasicNameValuePair("event_time", String.valueOf(System.currentTimeMillis())));
        arrayListA0t.add(new BasicNameValuePair("trace_info", (String) obj));
        return new C864740u(C0RG.A00, "pushTraceInfoConfirmation", "POST", "method/user.tracePush", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
