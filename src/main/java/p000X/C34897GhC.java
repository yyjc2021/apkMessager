package p000X;

import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.ResponseConfirmationCodeParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.GhC */
/* loaded from: classes7.dex */
public final class C34897GhC implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "RequestCodeMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        RequestConfirmationCodeParams requestConfirmationCodeParams = (RequestConfirmationCodeParams) obj;
        ImmutableList immutableListM416of = ImmutableList.m416of((Object) new BasicNameValuePair("country", requestConfirmationCodeParams.A04), (Object) new BasicNameValuePair("phone_number", requestConfirmationCodeParams.A05), (Object) new BasicNameValuePair("activate_sms", String.valueOf(requestConfirmationCodeParams.A08)), (Object) new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, String.valueOf(requestConfirmationCodeParams.A07)), (Object) new BasicNameValuePair("qp_id", String.valueOf(requestConfirmationCodeParams.A06)), (Object) new BasicNameValuePair("format", "json"));
        immutableListM416of.toString();
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "requestCode");
        ECH.A1H(c864640t, "method/user.sendMessengerPhoneConfirmationCode", immutableListM416of);
        c864640t.A02();
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean zA0R;
        RecoveredAccount recoveredAccountA00;
        RequestConfirmationCodeParams requestConfirmationCodeParams = (RequestConfirmationCodeParams) obj;
        if (ECG.A0h(c867842a).A0d("found_account_with_password")) {
            AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G("found_account_with_password");
            Preconditions.checkNotNull(abstractC38141kxA0G);
            zA0R = abstractC38141kxA0G.A0R();
        } else {
            zA0R = false;
        }
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        boolean zA0L = C0FA.A0L(abstractC38141kxA01.A0F("auto_confirmed"), false);
        RecoveredAccount recoveredAccountA002 = null;
        String strA0J = zA0L ? C0FA.A0J(abstractC38141kxA01.A0F("code"), null) : null;
        AbstractC38141kx abstractC38141kxA0F = abstractC38141kxA01.A0F("account_data");
        if (abstractC38141kxA0F != null) {
            recoveredAccountA00 = RecoveredAccount.A00(abstractC38141kxA0F, 0);
            AbstractC38141kx abstractC38141kxA0F2 = abstractC38141kxA0F.A0F("recovered_messenger_account");
            if (abstractC38141kxA0F2 != null) {
                recoveredAccountA002 = RecoveredAccount.A00(abstractC38141kxA0F2, 1);
            }
        } else {
            recoveredAccountA00 = null;
        }
        ResponseConfirmationCodeParams responseConfirmationCodeParams = new ResponseConfirmationCodeParams();
        responseConfirmationCodeParams.A02 = requestConfirmationCodeParams;
        responseConfirmationCodeParams.A05 = zA0R;
        responseConfirmationCodeParams.A04 = zA0L;
        responseConfirmationCodeParams.A03 = strA0J;
        responseConfirmationCodeParams.A00 = recoveredAccountA00;
        responseConfirmationCodeParams.A01 = recoveredAccountA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return responseConfirmationCodeParams;
    }
}
