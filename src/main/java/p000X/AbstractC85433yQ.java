package p000X;

import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3yQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85433yQ {
    public static final MessengerAccountInfo A00(LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo) {
        String str = linkedFbUserFromIgSessionInfo.A02;
        return new MessengerAccountInfo(MessengerAccountType.A03, null, linkedFbUserFromIgSessionInfo.A03, null, null, null, null, str, 0, -1L, 0L, false, false, false, false, false, false);
    }

    public static final MessengerAccountInfo A01(FirstPartySsoSessionInfo firstPartySsoSessionInfo) {
        String str = firstPartySsoSessionInfo.A08;
        return new MessengerAccountInfo(MessengerAccountType.A03, null, firstPartySsoSessionInfo.A06, null, null, null, null, str, 0, -1L, 0L, false, false, false, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[PHI: r2
      0x0048: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v24 java.lang.String) binds: [B:9:0x003e, B:11:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MessengerAccountInfo A02(String str) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject(str);
        boolean z = false;
        MessengerAccountType messengerAccountTypeValueOf = MessengerAccountInfo.A0H;
        String string2 = jSONObject.has("uid") ? jSONObject.getString("uid") : null;
        String string3 = jSONObject.has("name") ? jSONObject.getString("name") : null;
        String str2 = "profile_username";
        if (!jSONObject.has("profile_username")) {
            str2 = "soap_profile_username";
            string = jSONObject.has("soap_profile_username") ? jSONObject.getString(str2) : null;
        }
        long j = jSONObject.has("last_logout_timestamp") ? jSONObject.getLong("last_logout_timestamp") : -1L;
        String string4 = jSONObject.has("unseen_count_access_token") ? jSONObject.getString("unseen_count_access_token") : null;
        long j2 = jSONObject.has("last_unseen_timestamp") ? jSONObject.getLong("last_unseen_timestamp") : 0L;
        if (jSONObject.has("messenger_account_type")) {
            String string5 = jSONObject.getString("messenger_account_type");
            C24750yX.A0C(string5);
            messengerAccountTypeValueOf = MessengerAccountType.valueOf(string5);
            C24750yX.A0G(messengerAccountTypeValueOf, 0);
            z = true;
            z = messengerAccountTypeValueOf == MessengerAccountType.A07;
            z = messengerAccountTypeValueOf == MessengerAccountType.A08;
            z = messengerAccountTypeValueOf == MessengerAccountType.A09;
            z = messengerAccountTypeValueOf == MessengerAccountType.A05;
            if (messengerAccountTypeValueOf != MessengerAccountType.A03) {
                z = false;
            }
        }
        if (jSONObject.has("is_page_account") && (z = jSONObject.getBoolean("is_page_account"))) {
            messengerAccountTypeValueOf = MessengerAccountType.A07;
        }
        if (jSONObject.has("is_soap_account") && (z = jSONObject.getBoolean("is_soap_account"))) {
            messengerAccountTypeValueOf = MessengerAccountType.A08;
        }
        if (jSONObject.has("is_spectra_account") && (z = jSONObject.getBoolean("is_spectra_account"))) {
            messengerAccountTypeValueOf = MessengerAccountType.A09;
        }
        boolean z2 = jSONObject.has("is_spectra_guardian") ? jSONObject.getBoolean("is_spectra_guardian") : false;
        if (jSONObject.has("is_instagram_account") && (z = jSONObject.getBoolean("is_instagram_account"))) {
            messengerAccountTypeValueOf = MessengerAccountType.A05;
        }
        if (jSONObject.has("is_cloud_nonce_account") && (z = jSONObject.getBoolean("is_cloud_nonce_account"))) {
            messengerAccountTypeValueOf = MessengerAccountType.A03;
        }
        return new MessengerAccountInfo(messengerAccountTypeValueOf, jSONObject.has("access_token") ? jSONObject.getString("access_token") : null, string3, jSONObject.has("profile_picture_override") ? jSONObject.getString("profile_picture_override") : null, string, jSONObject.has("session_cookies") ? jSONObject.getString("session_cookies") : null, string4, string2, jSONObject.has("page_badge_count") ? jSONObject.getInt("page_badge_count") : 0, j, j2, z, z, z, z, z, z2);
    }
}
