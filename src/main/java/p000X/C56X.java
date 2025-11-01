package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.DeadObjectException;
import android.os.Process;
import android.text.TextUtils;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.56X, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C56X {
    public static FirstPartySsoSessionInfo A00(Account account, Context context, SsoSource ssoSource) {
        context.checkPermission("android.permission.AUTHENTICATE_ACCOUNTS", Process.myPid(), Process.myUid());
        try {
            String userData = AccountManager.get(context).getUserData(account, "sso_data");
            if (userData == null) {
                return null;
            }
            try {
                JSONObject jSONObjectA18 = C18N.A18(userData);
                String string = jSONObjectA18.getString("userId");
                String string2 = jSONObjectA18.getString("accessToken");
                String string3 = jSONObjectA18.getString("name");
                String string4 = jSONObjectA18.has("userName") ? jSONObjectA18.getString("userName") : null;
                String string5 = jSONObjectA18.has("profilePicUrl") ? jSONObjectA18.getString("profilePicUrl") : null;
                Iterator<String> itKeys = jSONObjectA18.keys();
                HashMap mapA0w = null;
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    if (strA0h.startsWith("customKey")) {
                        String string6 = jSONObjectA18.getString(strA0h);
                        String strSubstring = strA0h.substring(9);
                        if (mapA0w == null) {
                            mapA0w = AnonymousClass001.A0w();
                        }
                        mapA0w.put(strSubstring, string6);
                    }
                }
                return new FirstPartySsoSessionInfo(ssoSource, string, string3, string2, string4, string5, mapA0w);
            } catch (JSONException e) {
                C18960nH.A0H("UnifiedSsoLoginUtil", "Invalid data associated with account", e);
                return null;
            }
        } catch (SecurityException e2) {
            C18960nH.A0H("UnifiedSsoLoginUtil", "Could not read SSO session info from account's user data", e2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0034 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0029, B:6:0x002f, B:7:0x0034), top: B:15:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A01(ContentResolver contentResolver, String str, String str2, String str3) {
        String string;
        Cursor cursorA01 = C09J.A01(contentResolver, C0C4.A04(AbstractC10760Rg.A12("content://", str, ".provider.", str2, "/user_values")), str3, null, new String[]{"name", "value"}, null, -442936304);
        if (cursorA01 != null) {
            try {
                if (cursorA01.moveToNext()) {
                    string = cursorA01.getString(1);
                } else {
                    C18960nH.A0O("UnifiedSsoLoginUtil", "%s content provider has no session entry.", str);
                    string = null;
                }
            } catch (Throwable th) {
                if (cursorA01 != null) {
                    cursorA01.close();
                }
                throw th;
            }
        }
        if (cursorA01 != null) {
            cursorA01.close();
        }
        return string;
    }

    public static ArrayList A02(ContentResolver contentResolver, Context context, SsoSource ssoSource) {
        String strA01;
        String str;
        Object[] objArr;
        String string;
        String string2;
        String str2 = ssoSource.A03;
        ApplicationInfo applicationInfoA00 = null;
        try {
            applicationInfoA00 = AbstractC08370Ex.A00(context, context.getPackageName(), 64);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (RuntimeException e) {
            if (!(e.getCause() instanceof DeadObjectException)) {
                throw e;
            }
        }
        ApplicationInfo applicationInfoA002 = null;
        try {
            applicationInfoA002 = AbstractC08370Ex.A00(context, str2, 64);
        } catch (PackageManager.NameNotFoundException unused2) {
        } catch (RuntimeException e2) {
            if (!(e2.getCause() instanceof DeadObjectException)) {
                throw e2;
            }
        }
        if (applicationInfoA00 == null) {
            C18960nH.A0E("UnifiedSsoLoginUtil", "No appinfo found for the current application.");
        } else {
            if (applicationInfoA002 != null) {
                String str3 = ssoSource.A02;
                if (str3 == null) {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        Preconditions.checkNotNull(packageManager);
                        throw C0RU.createAndThrow();
                    }
                    str3 = packageManager.checkSignatures(applicationInfoA00.uid, applicationInfoA002.uid) == 0 ? "UserValuesProvider" : "FirstPartyUserValuesProvider";
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                try {
                    int i = ssoSource.A00;
                    if (i == 0) {
                        arrayList2.add(A01(contentResolver, str2, str3, "name='active_session_info'"));
                    } else if (i == 1 && (strA01 = A01(contentResolver, str2, str3, "name='all_session_info'")) != null) {
                        JSONArray jSONArray = new JSONArray(strA01);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            C18N.A1L(jSONArray.get(i2), arrayList2);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String str4 = (String) it.next();
                        if (TextUtils.isEmpty(str4)) {
                            str = "sso session information from %s is empty!";
                            objArr = new Object[]{str2};
                        } else {
                            JSONObject jSONObject = new JSONObject(str4);
                            JSONObject jSONObject2 = jSONObject.getJSONObject("profile");
                            if (jSONObject2.has("uid") && jSONObject2.has("name") && jSONObject.has("access_token")) {
                                String string3 = jSONObject2.getString("uid");
                                String string4 = jSONObject2.getString("name");
                                String string5 = jSONObject.getString("access_token");
                                try {
                                    string = jSONObject.getString("username");
                                } catch (JSONException unused3) {
                                    string = string3;
                                }
                                try {
                                    try {
                                        string2 = jSONObject2.getString("profile_pic_url");
                                    } catch (JSONException unused4) {
                                        string2 = jSONObject2.getString("pic_square");
                                    }
                                } catch (JSONException unused5) {
                                    string2 = null;
                                }
                                HashMap map = new HashMap();
                                try {
                                    map.put("machine_id", jSONObject.getString("machine_id"));
                                } catch (JSONException unused6) {
                                }
                                try {
                                    map.put("secret", jSONObject.getString("secret"));
                                } catch (JSONException unused7) {
                                }
                                try {
                                    map.put("active_uid", jSONObject.getString("active_uid"));
                                } catch (JSONException unused8) {
                                }
                                arrayList.add(new FirstPartySsoSessionInfo(ssoSource, string3, string4, string5, string, string2, map));
                            } else {
                                str = "%s session information is malformed";
                                objArr = new Object[]{str2};
                            }
                        }
                        C18960nH.A0N("UnifiedSsoLoginUtil", str, objArr);
                    }
                    return arrayList;
                } catch (Throwable th) {
                    C18960nH.A0H("UnifiedSsoLoginUtil", AbstractC10760Rg.A0Z("Exception occurred while resolving sso session from ", str2), th);
                    return arrayList;
                }
            }
            C18960nH.A0O("UnifiedSsoLoginUtil", "No appinfo found for %s", str2);
        }
        return new ArrayList();
    }

    public static ArrayList A03(Context context, List list) {
        FirstPartySsoSessionInfo firstPartySsoSessionInfoA00;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SsoSource ssoSource = (SsoSource) it.next();
            int i = ssoSource.A01;
            if (i == 0) {
                Iterator it2 = A02(context.getContentResolver(), context, ssoSource).iterator();
                while (it2.hasNext()) {
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) it2.next();
                    if (arrayList.indexOf(firstPartySsoSessionInfo.A08) < 0) {
                        arrayList2.add(firstPartySsoSessionInfo);
                    }
                }
            } else if (i == 1) {
                ArrayList arrayList3 = new ArrayList();
                String str = ssoSource.A03;
                context.checkPermission("android.permission.GET_ACCOUNTS", Process.myPid(), Process.myUid());
                AccountManager accountManager = AccountManager.get(context.getApplicationContext());
                for (Account account : accountManager == null ? new Account[0] : accountManager.getAccountsByType(str)) {
                    if (account != null && (firstPartySsoSessionInfoA00 = A00(account, context, ssoSource)) != null) {
                        arrayList3.add(firstPartySsoSessionInfoA00);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = (FirstPartySsoSessionInfo) it3.next();
                    if (arrayList.indexOf(firstPartySsoSessionInfo2.A08) < 0) {
                        arrayList2.add(firstPartySsoSessionInfo2);
                    }
                }
            }
        }
        return arrayList2;
    }
}
