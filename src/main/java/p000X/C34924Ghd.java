package p000X;

import com.facebook.messaging.registration.protocol.UpdateAccountRecoveryIdParams;
import com.facebook.phonenumbers.PhoneNumberUtil;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghd */
/* loaded from: classes7.dex */
public final class C34924Ghd implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "UpdateAccountRecoveryIdMethod";
    public final PhoneNumberUtil A01 = (PhoneNumberUtil) C272118f.A01(131168);
    public final C48395N2m A00 = (C48395N2m) C272118f.A01(98808);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("account_recovery_id", ((UpdateAccountRecoveryIdParams) obj).A00));
        C48395N2m c48395N2m = this.A00;
        String strA01 = c48395N2m.A01("");
        String strA00 = c48395N2m.A00("");
        PhoneNumberUtil phoneNumberUtil = this.A01;
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("phone_number", phoneNumberUtil.format(phoneNumberUtil.parse(strA01, strA00), PhoneNumberUtil.PhoneNumberFormat.E164)), arrayListA0t);
        ECF.A1P(c864640tA0M, "messengerOnlyAccountRecoveryIds");
        ECH.A1H(c864640tA0M, "/me/messenger_only_account_recovery_ids", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
