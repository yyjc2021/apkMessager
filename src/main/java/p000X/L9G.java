package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.push.fbpushtoken.RegisterPushTokenNoUserParams;
import com.facebook.push.fbpushtoken.RegisterPushTokenResult;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L9G implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "RegisterPushTokenNoUserMethod";
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C02S A00 = AbstractC44812L6r.A0N();

    @NeverInline
    public L9G() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        RegisterPushTokenNoUserParams registerPushTokenNoUserParams = (RegisterPushTokenNoUserParams) obj;
        ImmutableList immutableListM416of = ImmutableList.m416of((Object) new BasicNameValuePair("push_url", registerPushTokenNoUserParams.A04), (Object) new BasicNameValuePair("token", registerPushTokenNoUserParams.A03), (Object) new BasicNameValuePair("access_token", registerPushTokenNoUserParams.A00), (Object) new BasicNameValuePair("locale", Locale.US.toString()), (Object) new BasicNameValuePair("device_id", registerPushTokenNoUserParams.A01), (Object) new BasicNameValuePair("family_device_id", registerPushTokenNoUserParams.A02));
        String strA0Z = AbstractC10760Rg.A0Z("256002347743983", "/nonuserpushtokens");
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "registerPushNoUser");
        c864640tA0G.A0F = strA0Z;
        c864640tA0G.A0J = immutableListM416of;
        c864640tA0G.A03(RequestPriority.NON_INTERACTIVE);
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        boolean zA0L = C0FA.A0L(abstractC38141kxA0h.A0G("success"), false);
        int iA02 = AbstractC93744aC.A02(abstractC38141kxA0h, "disabled_source", 0);
        RegisterPushTokenResult registerPushTokenResult = new RegisterPushTokenResult(EnumC94414bQ.A06, C18P.A0D(this.A01));
        registerPushTokenResult.A02 = zA0L;
        registerPushTokenResult.A01 = false;
        registerPushTokenResult.A00 = iA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return registerPushTokenResult;
    }
}
