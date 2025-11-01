package p000X;

import android.content.Context;
import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.InstagramPasswordUserInfo;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.phoneconfirmation.protocol.CheckConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.CheckConfirmationCodeResult;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ghh */
/* loaded from: classes7.dex */
public final class C34928Ghh implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CheckConfirmationCodeMethod";
    public final C30841Pv A01 = (C30841Pv) C272118f.A01(65570);
    public final C0M4 A02 = C271818c.A00(114698);
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        InstagramPasswordCredentials instagramPasswordCredentials;
        String str;
        String str2;
        String str3;
        CheckConfirmationCodeParams checkConfirmationCodeParams = (CheckConfirmationCodeParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", ((C30851Pw) this.A02.get()).A03()));
        arrayListA0t.add(new BasicNameValuePair("family_device_id", this.A01.A04(C1QL.A2X)));
        String str4 = checkConfirmationCodeParams.A02;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("code", str4));
        }
        arrayListA0t.add(new BasicNameValuePair("pic_size_px", Integer.toString(C0CS.A03(this.A00.getResources(), 100.0f))));
        arrayListA0t.add(new BasicNameValuePair("phone_number", checkConfirmationCodeParams.A03));
        InstagramUserInfo instagramUserInfo = checkConfirmationCodeParams.A00;
        if (instagramUserInfo != null) {
            if ((instagramUserInfo instanceof InstagramSSOUserInfo) && (str2 = ((InstagramSSOUserInfo) instagramUserInfo).A00.A02) != null) {
                str3 = "ig_access_token";
            } else if ((instagramUserInfo instanceof InstagramPasswordUserInfo) && (str = (instagramPasswordCredentials = ((InstagramPasswordUserInfo) instagramUserInfo).A00).A00) != null && (str2 = instagramPasswordCredentials.A01) != null) {
                arrayListA0t.add(new BasicNameValuePair("instagram_identifier", str));
                str3 = "instagram_password";
            }
            arrayListA0t.add(new BasicNameValuePair(str3, str2));
        }
        String str5 = checkConfirmationCodeParams.A01;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair("account_recovery_id", str5));
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "confirmMessengerOnlyConfirmationCode");
        ECH.A1H(c864640t, "method/user.confirmMessengerOnlyPhone", arrayListA0t);
        c864640t.A02();
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        CheckConfirmationCodeParams checkConfirmationCodeParams = (CheckConfirmationCodeParams) obj;
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        RecoveredAccount recoveredAccountA00 = RecoveredAccount.A00(abstractC38141kxA0h, 0);
        AbstractC38141kx abstractC38141kxA0F = abstractC38141kxA0h.A0F("recovered_messenger_account");
        RecoveredAccount recoveredAccountA002 = abstractC38141kxA0F != null ? RecoveredAccount.A00(abstractC38141kxA0F, 1) : null;
        String str = checkConfirmationCodeParams.A02;
        CheckConfirmationCodeResult checkConfirmationCodeResult = new CheckConfirmationCodeResult();
        checkConfirmationCodeResult.A02 = str;
        checkConfirmationCodeResult.A00 = recoveredAccountA00;
        checkConfirmationCodeResult.A01 = recoveredAccountA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkConfirmationCodeResult;
    }
}
