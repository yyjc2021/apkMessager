package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.auth.credentials.DBLLocalAuthCredentials;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OGG implements Runnable {
    public static final String __redex_internal_original_name = "DblDataMigrationManager$1";
    public final /* synthetic */ C103824tL A00;
    public final /* synthetic */ DBLFacebookCredentials A01;
    public final /* synthetic */ DBLLocalAuthCredentials A02;

    public OGG(C103824tL c103824tL, DBLFacebookCredentials dBLFacebookCredentials, DBLLocalAuthCredentials dBLLocalAuthCredentials) {
        this.A00 = c103824tL;
        this.A02 = dBLLocalAuthCredentials;
        this.A01 = dBLFacebookCredentials;
    }

    public static final String A00(C57L c57l) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("user_id", c57l.A03);
        jSONObjectA15.put("auth_token", c57l.A02);
        jSONObjectA15.put("account_type", c57l.A01);
        jSONObjectA15.put("app_source", c57l.A05);
        JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(c57l.A06, "credential_source", jSONObjectA15);
        Map map = c57l.A04;
        if (map != null) {
            Iterator itA0v = C18O.A0v(map);
            while (itA0v.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0v);
                jSONObjectA0r.put(strA0h, map.get(strA0h));
            }
        }
        jSONObjectA15.put("generic_data", jSONObjectA0r);
        return C24750yX.A03(jSONObjectA15);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x01df, code lost:
    
        r0 = new p000X.C47P();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01e4, code lost:
    
        if (r6 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01e6, code lost:
    
        r7.setUserData(r6, "account_switcher_data", r0.A0T(r4));
        r7.setUserData(r6, "persisted_ts", java.lang.String.valueOf(java.lang.System.currentTimeMillis()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01fc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01fd, code lost:
    
        r6 = new android.accounts.Account(r4.A01.A02, r9);
        r7.addAccountExplicitly(r6, null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x020a, code lost:
    
        r7.setUserData(r6, "account_switcher_data", new p000X.C47P().A0T(r4));
        r7.setUserData(r6, "persisted_ts", java.lang.String.valueOf(java.lang.System.currentTimeMillis()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0225, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0226, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0227, code lost:
    
        android.util.Log.e(r2, p000X.AbstractC10760Rg.A1C("Failed to serialize ssoCredentials exception", r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0230, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0231, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0232, code lost:
    
        android.util.Log.e(r2, p000X.AbstractC10760Rg.A1C(p000X.C18M.A00(740), r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x023f, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Account account;
        C57L c57l;
        QuickPerformanceLogger quickPerformanceLogger;
        QuickPerformanceLogger quickPerformanceLogger2;
        try {
            C103824tL c103824tL = this.A00;
            if (C18N.A1X(C18N.A0N(c103824tL.A06), 18302582225186747L)) {
                Context context = c103824tL.A00;
                L9J l9j = (L9J) c103824tL.A01.get();
                DBLLocalAuthCredentials dBLLocalAuthCredentials = this.A02;
                DBLFacebookCredentials dBLFacebookCredentials = this.A01;
                if (dBLLocalAuthCredentials.accessToken == null || dBLLocalAuthCredentials.uid == null || dBLFacebookCredentials.mPicUrl == null || dBLFacebookCredentials.mFullName == null) {
                    c57l = null;
                } else {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("user_name", dBLFacebookCredentials.mUsername);
                    String str = dBLFacebookCredentials.mPicUrl;
                    if (str != null) {
                        mapA0w.put(AbstractC93724aA.A00(1504), str);
                    }
                    String str2 = dBLLocalAuthCredentials.uid;
                    String str3 = dBLLocalAuthCredentials.accessToken;
                    EnumC1081956b enumC1081956b = EnumC1081956b.A03;
                    EnumC1082056c enumC1082056c = EnumC1082056c.A05;
                    if (mapA0w.isEmpty()) {
                        mapA0w = null;
                    }
                    c57l = new C57L(str2, str3, "FACEBOOK", mapA0w, enumC1081956b, enumC1082056c);
                }
                C57L[] c57lArr = {c57l};
                C24750yX.A0G(context, 0);
                if (l9j != null) {
                    l9j.A00 = "3.0";
                }
                String strA0i = C18P.A0i();
                C57L c57l2 = c57lArr[0];
                if (l9j != null) {
                    String strName = c57l2.A05.name();
                    String strName2 = c57l2.A06.name();
                    L9J.A01(EnumC46662MKo.A09, C0RG.A00, strName, strName2, null, null, null, l9j.A03("waterfall_id", strA0i), l9j);
                    if (l9j.A04() != null) {
                        l9j.A04().A00(strName, strName2, 857814589);
                    }
                }
                try {
                    EnumC1081956b enumC1081956b2 = c57l2.A05;
                    String str4 = enumC1081956b2.accountManagerType;
                    C24750yX.A0G(str4, 2);
                    AccountManager accountManager = AccountManager.get(context);
                    C24750yX.A0C(accountManager);
                    Account[] accountsByType = accountManager.getAccountsByType(str4);
                    C24750yX.A0C(accountsByType);
                    int length = accountsByType.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            Account account2 = new Account(c57l2.A03, str4);
                            accountManager.addAccountExplicitly(account2, null, null);
                            accountManager.setUserData(account2, "account_switcher_data", A00(c57l2));
                            accountManager.setUserData(account2, "persisted_ts", String.valueOf(System.currentTimeMillis()));
                            break;
                        }
                        Account account3 = accountsByType[i];
                        if (C24750yX.areEqual(account3.name, c57l2.A03)) {
                            accountManager.setUserData(account3, "account_switcher_data", A00(c57l2));
                            accountManager.setUserData(account3, "persisted_ts", String.valueOf(System.currentTimeMillis()));
                            break;
                        }
                        i++;
                    }
                    if (l9j != null) {
                        L9J.A01(EnumC46662MKo.A0A, C0RG.A00, enumC1081956b2.name(), c57l2.A06.name(), null, null, null, l9j.A03("waterfall_id", strA0i), l9j);
                        if (l9j.A04() == null || (quickPerformanceLogger2 = l9j.A04().A00) == null) {
                            return;
                        }
                        quickPerformanceLogger2.markerEnd(857814589, (short) 2);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if (l9j != null) {
                        L9J.A01(EnumC46662MKo.A08, C0RG.A00, c57l2.A05.name(), c57l2.A06.name(), null, LGR.A00(C0RG.A05), null, l9j.A03("errors", e.getMessage(), "waterfall_id", strA0i), l9j);
                        if (l9j.A04() == null || (quickPerformanceLogger = l9j.A04().A00) == null) {
                            return;
                        }
                        quickPerformanceLogger.markerEnd(857814589, (short) 3);
                        return;
                    }
                    return;
                }
            }
            C57E c57eA00 = C103824tL.A00(this.A01, this.A02);
            if (c57eA00 == null) {
                return;
            }
            c103824tL.A02.get();
            Context context2 = c103824tL.A00;
            C56Y c56y = C56Y.A02;
            C24750yX.A0G(context2, 0);
            String strA00 = C18M.A00(778);
            String str5 = c56y.accountManagerType;
            C24750yX.A0G(str5, 2);
            AccountManager accountManager2 = AccountManager.get(context2);
            C24750yX.A0C(accountManager2);
            Account[] accountsByType2 = accountManager2.getAccountsByType(str5);
            C24750yX.A0C(accountsByType2);
            int length2 = accountsByType2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    account = null;
                    break;
                } else {
                    account = accountsByType2[i2];
                    if (!C24750yX.areEqual(account.name, c57eA00.A01.A02)) {
                        i2++;
                    }
                }
            }
        } catch (SecurityException e2) {
            C18N.A0I(this.A00.A03).softReport("DblDataMigrationManager", "SecurityException trying to create an account", e2);
        }
        C18N.A0I(this.A00.A03).softReport("DblDataMigrationManager", "SecurityException trying to create an account", e2);
    }
}
