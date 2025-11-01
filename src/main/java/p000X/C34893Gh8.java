package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Gh8 */
/* loaded from: classes7.dex */
public final class C34893Gh8 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MarkFriendRequestsSeenMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("seen", "true"));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        if (obj != null) {
            arrayListA0t.add(new BasicNameValuePair("badge_count", obj.toString()));
        }
        return new C864740u(C0RG.A01, "markFriendRequestsSeen", "POST", "me/friendrequests", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
