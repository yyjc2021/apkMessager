package p000X;

import com.facebook.push.fbpushtoken.UnregisterPushTokenParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nor */
/* loaded from: classes9.dex */
public final class C49471Nor implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GraphUserUnregisterPushTokensMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("token", ((UnregisterPushTokenParams) obj).A00), arrayListA0t);
        ECF.A1P(c864640tA0M, "unregisterPush");
        c864640tA0M.A0F = "me/unregister_push_tokens";
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A06 = C0RG.A00;
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return Boolean.valueOf("true".equals(c867842a.A02()));
    }
}
