package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Process;

/* renamed from: X.7To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156027To {
    public static Account A00(Context context, String str) {
        context.checkPermission("android.permission.GET_ACCOUNTS", Process.myPid(), Process.myUid());
        AccountManager accountManager = AccountManager.get(context.getApplicationContext());
        Account[] accountsByType = accountManager == null ? new Account[0] : accountManager.getAccountsByType(str);
        int length = accountsByType.length;
        if (length > 1) {
            C18960nH.A0N("AccountManagerUtils", "Only a single account of type %s is expected, but %d account found", AnonymousClass001.A1a(str, length));
        } else if (length == 0) {
            return null;
        }
        return accountsByType[0];
    }
}
