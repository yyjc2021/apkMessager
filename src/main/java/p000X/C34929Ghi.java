package p000X;

import android.content.Context;
import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.InstagramPasswordUserInfo;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.ResponseConfirmationCodeParams;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ghi */
/* loaded from: classes7.dex */
public final class C34929Ghi implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MessengerOnlyRequestCodeMethod";
    public final C30841Pv A01 = (C30841Pv) C272118f.A01(65570);
    public final C0M4 A02 = C271818c.A00(114698);
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        InstagramPasswordCredentials instagramPasswordCredentials;
        String str;
        String str2;
        String str3;
        RequestConfirmationCodeParams requestConfirmationCodeParams = (RequestConfirmationCodeParams) obj;
        Preconditions.checkNotNull(requestConfirmationCodeParams);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", ((C30851Pw) this.A02.get()).A03()));
        arrayListA0t.add(new BasicNameValuePair("country", requestConfirmationCodeParams.A04));
        arrayListA0t.add(new BasicNameValuePair("phone_number", requestConfirmationCodeParams.A05));
        arrayListA0t.add(new BasicNameValuePair("family_device_id", this.A01.A04(C1QL.A2h)));
        String str4 = requestConfirmationCodeParams.A02;
        arrayListA0t.add(new BasicNameValuePair("account_recovery_id", str4));
        arrayListA0t.add(new BasicNameValuePair("account_recovery_previous_known_device_id", str4));
        arrayListA0t.add(new BasicNameValuePair("allow_auto_confirmation", "true"));
        arrayListA0t.add(new BasicNameValuePair("pic_size_px", Integer.toString(C0CS.A03(this.A00.getResources(), 100.0f))));
        arrayListA0t.add(new BasicNameValuePair("allow_account_with_password_match", requestConfirmationCodeParams.A09 ? "true" : "false"));
        InstagramUserInfo instagramUserInfo = requestConfirmationCodeParams.A01;
        if (instagramUserInfo != null) {
            if ((instagramUserInfo instanceof InstagramSSOUserInfo) && (str2 = ((InstagramSSOUserInfo) instagramUserInfo).A00.A02) != null) {
                str3 = "ig_access_token";
            } else if ((instagramUserInfo instanceof InstagramPasswordUserInfo) && (str = (instagramPasswordCredentials = ((InstagramPasswordUserInfo) instagramUserInfo).A00).A00) != null && (str2 = instagramPasswordCredentials.A01) != null) {
                arrayListA0t.add(new BasicNameValuePair("instagram_identifier", str));
                str3 = "instagram_password";
            }
            arrayListA0t.add(new BasicNameValuePair(str3, str2));
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "requestMessengerOnlyConfirmationCode");
        ECH.A1H(c864640t, "method/user.sendMessengerOnlyPhoneConfirmationCode", arrayListA0t);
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
