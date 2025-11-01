package p000X;

import android.os.Bundle;
import com.facebook.messaging.neue.nux.acctlogin.AccountSSOAutoLoginCardFragment;

/* renamed from: X.MeR */
/* loaded from: classes9.dex */
public abstract class AbstractC47218MeR {
    public static final AccountSSOAutoLoginCardFragment A00(C47933Mqk c47933Mqk, String str, String str2, String str3, boolean z, boolean z2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("user_name", str);
        bundleA0G.putString("user_id", str2);
        bundleA0G.putString("logging_prefix", str3);
        bundleA0G.putBoolean("is_from_oauth", z);
        bundleA0G.putBoolean("is_from_multi_sso", z2);
        AccountSSOAutoLoginCardFragment accountSSOAutoLoginCardFragment = new AccountSSOAutoLoginCardFragment();
        accountSSOAutoLoginCardFragment.setArguments(bundleA0G);
        accountSSOAutoLoginCardFragment.A01 = c47933Mqk;
        return accountSSOAutoLoginCardFragment;
    }
}
