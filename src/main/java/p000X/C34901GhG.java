package p000X;

import com.facebook.messaging.service.model.IgnoreMessageRequestsParams;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhG */
/* loaded from: classes7.dex */
public final class C34901GhG implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "IgnoreMessageRequestsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        IgnoreMessageRequestsParams ignoreMessageRequestsParams = (IgnoreMessageRequestsParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("thread_ids", ImmutableList.copyOf(AbstractC53412Zr.A01(ECW.A00(ignoreMessageRequestsParams, 50), ignoreMessageRequestsParams.A00)).toString()));
        String str = ignoreMessageRequestsParams.A01;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(TraceFieldType.RequestID, str));
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "ignoreMessageRequests");
        c864640t.A0F = "/me/message_ignore_requests";
        c864640t.A0J = arrayListA0t;
        c864640t.A06 = C0RG.A00;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
