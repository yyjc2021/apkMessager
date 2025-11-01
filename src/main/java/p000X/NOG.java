package p000X;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOG {
    public static NOG A02;
    public static final Lock A03 = new ReentrantLock();
    public SharedPreferences A00;
    public Lock A01;

    public static NOG A00(Context context) {
        C1ZW.A02(context);
        Lock lock = A03;
        lock.lock();
        try {
            NOG nog = A02;
            if (nog == null) {
                Context applicationContext = context.getApplicationContext();
                nog = new NOG();
                nog.A01 = new ReentrantLock();
                nog.A00 = applicationContext.getSharedPreferences("com.google.android.gms.signin", 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A02 = nog;
            }
            return nog;
        } finally {
            lock.unlock();
        }
    }

    public static final String A01(NOG nog, String str) {
        Lock lock = nog.A01;
        lock.lock();
        try {
            return nog.A00.getString(str, null);
        } finally {
            lock.unlock();
        }
    }

    public static final void A02(NOG nog, String str) {
        Lock lock = nog.A01;
        lock.lock();
        try {
            nog.A00.edit().remove(str).apply();
        } finally {
            lock.unlock();
        }
    }

    public static final void A03(NOG nog, String str, String str2) {
        Lock lock = nog.A01;
        lock.lock();
        try {
            nog.A00.edit().putString(str, str2).apply();
        } finally {
            lock.unlock();
        }
    }

    public GoogleSignInAccount A04() {
        String strA01;
        String strA012 = A01(this, "defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strA012) && (strA01 = A01(this, AbstractC10760Rg.A0k("googleSignInAccount", ":", strA012))) != null) {
            try {
                if (!TextUtils.isEmpty(strA01)) {
                    JSONObject jSONObjectA18 = C18N.A18(strA01);
                    String strOptString = jSONObjectA18.optString("photoUrl");
                    Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
                    long j = Long.parseLong(jSONObjectA18.getString("expirationTime"));
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    JSONArray jSONArray = jSONObjectA18.getJSONArray("grantedScopes");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        hashSetA0x.add(new Scope(jSONArray.getString(i)));
                    }
                    String strOptString2 = jSONObjectA18.optString("id");
                    String strOptString3 = jSONObjectA18.has("tokenId") ? jSONObjectA18.optString("tokenId") : null;
                    String strOptString4 = jSONObjectA18.has("email") ? jSONObjectA18.optString("email") : null;
                    String strOptString5 = jSONObjectA18.has("displayName") ? jSONObjectA18.optString("displayName") : null;
                    String strOptString6 = jSONObjectA18.has("givenName") ? jSONObjectA18.optString("givenName") : null;
                    String strOptString7 = jSONObjectA18.has("familyName") ? jSONObjectA18.optString("familyName") : null;
                    String string = jSONObjectA18.getString("obfuscatedIdentifier");
                    C1ZW.A04(string);
                    ArrayList arrayListA0v = AnonymousClass001.A0v(hashSetA0x);
                    GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount();
                    googleSignInAccount.A0C = AnonymousClass001.A0x();
                    googleSignInAccount.A00 = 3;
                    googleSignInAccount.A03 = strOptString2;
                    googleSignInAccount.A04 = strOptString3;
                    googleSignInAccount.A05 = strOptString4;
                    googleSignInAccount.A06 = strOptString5;
                    googleSignInAccount.A02 = uri;
                    googleSignInAccount.A07 = null;
                    googleSignInAccount.A01 = j;
                    googleSignInAccount.A08 = string;
                    googleSignInAccount.A0B = arrayListA0v;
                    googleSignInAccount.A09 = strOptString6;
                    googleSignInAccount.A0A = strOptString7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    googleSignInAccount.A07 = jSONObjectA18.has("serverAuthCode") ? jSONObjectA18.optString("serverAuthCode") : null;
                    return googleSignInAccount;
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public GoogleSignInOptions A05() {
        String strA01;
        String strA012 = A01(this, "defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strA012) && (strA01 = A01(this, AbstractC10760Rg.A0k("googleSignInOptions", ":", strA012))) != null) {
            try {
                Parcelable.Creator creator = GoogleSignInOptions.CREATOR;
                if (!TextUtils.isEmpty(strA01)) {
                    JSONObject jSONObjectA18 = C18N.A18(strA01);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    JSONArray jSONArray = jSONObjectA18.getJSONArray("scopes");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        hashSetA0x.add(new Scope(jSONArray.getString(i)));
                    }
                    String strOptString = jSONObjectA18.has("accountName") ? jSONObjectA18.optString("accountName") : null;
                    return new GoogleSignInOptions(!TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObjectA18.has("serverClientId") ? jSONObjectA18.optString("serverClientId") : null, jSONObjectA18.has("hostedDomain") ? jSONObjectA18.optString("hostedDomain") : null, null, AnonymousClass001.A0v(hashSetA0x), AnonymousClass001.A0w(), 3, jSONObjectA18.getBoolean("idTokenRequested"), jSONObjectA18.getBoolean("serverAuthRequested"), jSONObjectA18.getBoolean("forceCodeForRefreshToken"));
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
