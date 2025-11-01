package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.DeleteThreadParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhF */
/* loaded from: classes7.dex */
public final class C34900GhF implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeleteThreadMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ThreadKey threadKey = ((DeleteThreadParams) obj).A00;
        AnonymousClass066.A00(threadKey);
        arrayListA0t.add(new BasicNameValuePair("id", AbstractC10760Rg.A0W("t_", threadKey.A0w())));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        return new C864740u(C0RG.A00, C18M.A00(1213), "DELETE", "", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
