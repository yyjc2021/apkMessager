package p000X;

import android.accounts.Account;
import android.content.Context;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.LFy */
/* loaded from: classes9.dex */
public final class C44984LFy {
    public final C273418w A00;
    public final C273418w A02;
    public final C273418w A04;
    public final HashMap A07;
    public final ConcurrentHashMap A09;
    public final C273418w A06 = C273318u.A00(65552);
    public final Context A08 = C18P.A0H();
    public final C273418w A01 = C273318u.A00(131538);
    public final C273418w A03 = C273318u.A00(114905);
    public final C273418w A05 = C273518x.A00(65777);

    public C44984LFy() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A00 = C273318u.A01(contextA0H, 114784);
        this.A02 = C273518x.A00(16962);
        this.A07 = AnonymousClass001.A0w();
        this.A09 = new ConcurrentHashMap();
        this.A04 = AbstractC165607oQ.A0P();
    }

    public final Account A00(String str) {
        C48268MyL c48268MyL;
        String str2;
        if (((L77) C273418w.A0D(this.A05)).A08("android.permission.GET_ACCOUNTS")) {
            Account[] accountArrA03 = ((LFt) C273418w.A0D(this.A00)).A03(false);
            C24750yX.A0C(accountArrA03);
            for (Account account : accountArrA03) {
                if (AbstractC18140lj.A0c(account.name, str, true)) {
                    return account;
                }
            }
            c48268MyL = (C48268MyL) C273418w.A0D(this.A01);
            str2 = "NO_ACCOUNT_IN_DEVICE";
        } else {
            c48268MyL = (C48268MyL) C273418w.A0D(this.A01);
            str2 = "GET_ACCOUNTS_PERMISSION_NOT_AVAILABLE";
        }
        c48268MyL.A00(str2);
        return null;
    }

    public final Integer A01(String str) {
        for (Integer num : C0RG.A00(1)) {
            if ("com.google".equals(str)) {
                return num;
            }
        }
        ((C48268MyL) C273418w.A0D(this.A01)).A00("NO_OPENID_CONNECT_PROVIDER");
        return null;
    }

    public final String A02(Account account) {
        String strA0Z = AbstractC10760Rg.A0Z("audience:server:client_id:", SignInWithGoogleFetchHelper.FB4A_CLIENT_ID);
        String strA03 = null;
        if (account == null) {
            return null;
        }
        try {
            Context context = this.A08;
            String strA032 = LG0.A03(account, context, strA0Z);
            C24750yX.A0C(strA032);
            LG0.A07(context, strA032);
            strA03 = LG0.A03(account, context, strA0Z);
            return strA03;
        } catch (Exception e) {
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A06);
            ((C65652yB) C273418w.A0D(this.A03)).A01("token_fetch_exception", e);
            ((C48268MyL) C273418w.A0D(this.A01)).A00(AbstractC10760Rg.A1C("Get ID token method exception: ", e));
            return strA03;
        }
    }

    public final String A03(String str) {
        if (str != null) {
            ConcurrentHashMap concurrentHashMap = this.A09;
            if (concurrentHashMap.containsKey(str)) {
                Object obj = concurrentHashMap.get(str);
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str2 = (String) ((C10230Ou) obj).A00;
                Object obj2 = concurrentHashMap.get(str);
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (AnonymousClass001.A07(((C10230Ou) obj2).A01) + TimeUnit.HOURS.toMillis(1L) > C273418w.A01(this.A04)) {
                    return str2;
                }
                concurrentHashMap.remove(str);
                return null;
            }
        }
        return null;
    }

    public final void A04(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (A03(str) == null) {
            this.A09.put(str, new C10230Ou(str2, Long.valueOf(C273418w.A01(this.A04))));
        }
    }
}
