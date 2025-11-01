package p000X;

import com.google.common.collect.ImmutableList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.5fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117435fY implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "UpdateMessageForHiResMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C7Q9 c7q9 = (C7Q9) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new BasicNameValuePair("fbid", Long.toString(c7q9.A00)));
        builder.add((Object) new BasicNameValuePair("message_id", c7q9.A01));
        C864640t c864640t = new C864640t();
        c864640t.A0D = "updateMessageForHiRes";
        c864640t.A0E = "POST";
        c864640t.A0F = "me/message_forced_fetch";
        c864640t.A0J = builder.build();
        c864640t.A06 = C0RG.A01;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return Boolean.valueOf(C0FA.A0L(c867842a.A01().A0G("success"), false));
    }
}
