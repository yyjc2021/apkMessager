package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Process;
import com.facebook.privacy.e2ee.EncryptedBlob;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.57H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57H {
    public final String A00;

    public C57H() {
        String name = C57H.class.getName();
        C24750yX.A0C(name);
        this.A00 = name;
    }

    public static final String A00(Account account, Context context, String str, C57H c57h) {
        try {
            return AccountManager.get(context).getUserData(account, str);
        } catch (SecurityException e) {
            C18960nH.A0N(c57h.A00, AnonymousClass000.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), str, e);
            return null;
        }
    }

    public final C57E A01(Account account, Context context) {
        String string;
        if (account != null) {
            AccountManager.get(context);
            String strA00 = A00(account, context, "sso_data", this);
            if (strA00 != null && strA00.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(strA00);
                    if (jSONObject.has("accessToken") && (string = jSONObject.getString("accessToken")) != null && string.length() != 0) {
                        return new C57E(jSONObject.has("accessToken") ? jSONObject.getString("accessToken") : "", new C57I(jSONObject.has("userId") ? jSONObject.getString("userId") : "", jSONObject.has("name") ? jSONObject.getString("name") : "", jSONObject.has("profilePicUrl") ? jSONObject.getString("profilePicUrl") : ""));
                    }
                } catch (JSONException e) {
                    C18960nH.A0H(this.A00, "JSONException when parsing account data.", e);
                    return null;
                }
            }
        }
        return null;
    }

    public final Account[] A02(Context context, String str) {
        C24750yX.A0G(str, 1);
        context.checkPermission("android.permission.GET_ACCOUNTS", Process.myPid(), Process.myUid());
        AccountManager accountManager = AccountManager.get(context);
        C24750yX.A0C(accountManager);
        Account[] accountsByType = accountManager.getAccountsByType(str);
        C24750yX.A0C(accountsByType);
        return accountsByType;
    }
}
