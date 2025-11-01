package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.NEz */
/* loaded from: classes9.dex */
public final class C48660NEz {
    public static Handler A02;
    public static HandlerThread A03;
    public boolean A00;
    public final JSONObject A01 = AnonymousClass001.A15();

    public static void A00(C48660NEz c48660NEz, String str, String str2) throws JSONException {
        try {
            c48660NEz.A01.put(str, str2);
        } catch (JSONException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public void A01(final Account account, Context context) {
        String str;
        String str2;
        final AccountManager accountManager = AccountManager.get(context);
        synchronized (C48660NEz.class) {
            if (!this.A00) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfoA00 = C56X.A00(account, context, null);
                JSONObject jSONObject = this.A01;
                if (jSONObject.length() == 0) {
                    if (firstPartySsoSessionInfoA00 == null) {
                    }
                } else if (firstPartySsoSessionInfoA00 != null) {
                }
                if (!jSONObject.has("userId")) {
                    A00(this, "userId", firstPartySsoSessionInfoA00.A08);
                }
                if (!jSONObject.has("accessToken")) {
                    A00(this, "accessToken", firstPartySsoSessionInfoA00.A05);
                }
                if (!jSONObject.has("name")) {
                    A00(this, "name", firstPartySsoSessionInfoA00.A06);
                }
                if (!jSONObject.has("userName") && (str2 = firstPartySsoSessionInfoA00.A09) != null) {
                    A00(this, "userName", str2);
                }
                if (!jSONObject.has("profilePicUrl") && (str = firstPartySsoSessionInfoA00.A07) != null) {
                    A00(this, "profilePicUrl", str);
                }
                Map map = firstPartySsoSessionInfoA00.A0A;
                if (map != null) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (!jSONObject.has(AbstractC10760Rg.A0Z("customKey", AnonymousClass001.A0j(entryA13)))) {
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            String strA0i = AnonymousClass001.A0i(entryA13);
                            if (strA0i != null) {
                                A00(this, AbstractC10760Rg.A0Z("customKey", strA0j), strA0i);
                            }
                        }
                    }
                }
            }
            JSONObject jSONObject2 = this.A01;
            final String string = jSONObject2.length() != 0 ? jSONObject2.toString() : null;
            AbstractC056702i.A00();
            synchronized (this) {
                if (A03 == null) {
                    HandlerThread handlerThread = new HandlerThread("SsoWriteThread");
                    AbstractC11190Tg.A00(handlerThread);
                    A03 = handlerThread;
                    handlerThread.start();
                    A02 = AbstractC36437HSs.A0W(A03);
                }
                A02.post(new Runnable() { // from class: X.OEi
                    public static final String __redex_internal_original_name = "SsoToAccountManagerWriter$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        try {
                            accountManager.setUserData(account, "sso_data", string);
                        } catch (SecurityException e) {
                            e = e;
                            str3 = "writeToAccount";
                            C18960nH.A0H("SsoToAccountManagerWriter", str3, e);
                        } catch (RuntimeException e2) {
                            e = e2;
                            str3 = "DeadObjectException on setUserData";
                            C18960nH.A0H("SsoToAccountManagerWriter", str3, e);
                        }
                    }
                });
            }
        }
    }
}
