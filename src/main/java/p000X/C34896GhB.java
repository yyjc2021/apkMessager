package p000X;

import com.facebook.messaging.phoneconfirmation.protocol.ConfirmPhoneMethod$Params;
import com.google.common.collect.ImmutableList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhB */
/* loaded from: classes7.dex */
public final class C34896GhB implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ConfirmPhoneMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) new BasicNameValuePair("code", ((ConfirmPhoneMethod$Params) obj).A00), (Object) new BasicNameValuePair("format", "json"));
        immutableListM412of.toString();
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "confirmPhone");
        ECH.A1H(c864640t, "method/user.confirmMessengerPhone", immutableListM412of);
        c864640t.A02();
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A01().A0L();
        return null;
    }
}
