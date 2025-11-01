package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Process;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23930wc {
    public static String[] A00(Context context, String str, String str2) throws JSONException {
        context.checkPermission("android.permission.GET_ACCOUNTS", Process.myPid(), Process.myUid());
        AccountManager accountManager = AccountManager.get(context.getApplicationContext());
        C24750yX.A0C(accountManager);
        Account[] accountsByType = accountManager.getAccountsByType("com.facebook.messenger");
        C24750yX.A0C(accountsByType);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Account account : accountsByType) {
            if (account != null) {
                try {
                    String userData = accountManager.getUserData(account, str2);
                    String userData2 = accountManager.getUserData(account, "sso_settings_v2");
                    if (userData != null && userData.length() > 0) {
                        if (userData2 == null || userData2.length() == 0) {
                            arrayListA0t.add(userData);
                        } else {
                            JSONObject jSONObject = new JSONObject(userData);
                            jSONObject.put("sso_settings_v2", userData2);
                            arrayListA0t.add(C24750yX.A03(jSONObject));
                        }
                    }
                } catch (NullPointerException e) {
                    C18960nH.A0H(str, "LiteProvider data fetch failed", e);
                }
            }
        }
        return (String[]) arrayListA0t.toArray(new String[0]);
    }

    public C23930wc() {
        C24750yX.A0C(C23930wc.class.getName());
    }
}
