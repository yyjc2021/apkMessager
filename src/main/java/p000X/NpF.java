package p000X;

import com.facebook.auth.protocol.CreateMessengerAccountCredentials;
import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.InstagramPasswordUserInfo;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.SuggestedFacebookAccountInfo;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NpF implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CreateMessengerAccountMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final N06 A00 = AbstractC44812L6r.A0J();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        InstagramPasswordCredentials instagramPasswordCredentials;
        String str;
        String str2;
        String str3;
        MUk mUk = (MUk) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        CreateMessengerAccountCredentials createMessengerAccountCredentials = mUk.A00;
        arrayListA0t.add(new BasicNameValuePair("phone_number", createMessengerAccountCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("first_name", createMessengerAccountCredentials.A00));
        arrayListA0t.add(new BasicNameValuePair("last_name", createMessengerAccountCredentials.A01));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A01)));
        String str4 = mUk.A03;
        arrayListA0t.add(str4 != null ? new BasicNameValuePair("machine_id", str4) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        if (mUk.A05) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        if (mUk.A04) {
            arrayListA0t.add(new BasicNameValuePair("seek_match", ConstantsKt.CAMERA_ID_BACK));
        }
        arrayListA0t.add(new BasicNameValuePair("account_recovery_id", mUk.A02));
        InstagramUserInfo instagramUserInfo = mUk.A01;
        if (instagramUserInfo != null) {
            if ((instagramUserInfo instanceof InstagramSSOUserInfo) && (str2 = ((InstagramSSOUserInfo) instagramUserInfo).A00.A02) != null) {
                str3 = "ig_access_token";
            } else if ((instagramUserInfo instanceof InstagramPasswordUserInfo) && (str = (instagramPasswordCredentials = ((InstagramPasswordUserInfo) instagramUserInfo).A00).A00) != null && (str2 = instagramPasswordCredentials.A01) != null) {
                arrayListA0t.add(new BasicNameValuePair(ECE.A00(170), str));
                str3 = "instagram_password";
            }
            arrayListA0t.add(new BasicNameValuePair(str3, str2));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "createMessengerOnlyAccount");
        return AbstractC44813L6s.A0E(c864640tA0G, "method/user.createMessengerOnlyAccount", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws C46689MLt {
        MUk mUk = (MUk) obj;
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        if (abstractC38141kxA0h.A0d("suggested_facebook_user")) {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("suggested_facebook_user");
            AnonymousClass066.A00(abstractC38141kxA0G);
            if (abstractC38141kxA0G.A0d("account_id")) {
                String strA0J = C0FA.A0J(abstractC38141kxA0G.A0G("account_id"), null);
                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G, "first_name", null);
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "last_name", null);
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0G, "profile_pic", null);
                SuggestedFacebookAccountInfo suggestedFacebookAccountInfo = new SuggestedFacebookAccountInfo();
                suggestedFacebookAccountInfo.A00 = strA0J;
                suggestedFacebookAccountInfo.A01 = strA0q;
                suggestedFacebookAccountInfo.A02 = strA0q2;
                suggestedFacebookAccountInfo.A03 = strA0q3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C46689MLt c46689MLt = new C46689MLt();
                c46689MLt.mSuggestedFacebookAccountInfo = suggestedFacebookAccountInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c46689MLt;
            }
        }
        String str = mUk.A00.A02;
        return this.A00.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), mUk.A05);
    }
}
