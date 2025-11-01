package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class OGE implements Runnable {
    public static final String __redex_internal_original_name = "DblDataMigrationManager$2";
    public final /* synthetic */ C103824tL A00;
    public final /* synthetic */ String A01;

    public OGE(C103824tL c103824tL, String str) {
        this.A00 = c103824tL;
        this.A01 = str;
    }

    public static final void A00(Context context, String str, String str2) {
        C24750yX.A0G(str2, 2);
        AccountManager accountManager = AccountManager.get(context);
        C24750yX.A0C(accountManager);
        Account[] accountsByType = accountManager.getAccountsByType(str2);
        C24750yX.A0C(accountsByType);
        for (Account account : accountsByType) {
            if (C24750yX.areEqual(account.name, str)) {
                accountManager.removeAccount(account, null, null);
                return;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        QuickPerformanceLogger quickPerformanceLogger;
        QuickPerformanceLogger quickPerformanceLogger2;
        C103824tL c103824tL = this.A00;
        if (!C18N.A1X(C18N.A0N(c103824tL.A06), 18302582225186747L)) {
            c103824tL.A02.get();
            Context context = c103824tL.A00;
            C56Y c56y = C56Y.A02;
            String str = this.A01;
            AbstractC93754aD.A1K(context, str);
            A00(context, str, c56y.accountManagerType);
            return;
        }
        Context context2 = c103824tL.A00;
        L9J l9j = (L9J) c103824tL.A01.get();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new C1082256e(this.A01, null, EnumC1081956b.A03, EnumC1082056c.A05));
        C24750yX.A0G(context2, 0);
        if (l9j != null) {
            l9j.A00 = "3.0";
        }
        String strA0i = C18P.A0i();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C1082256e c1082256e = (C1082256e) it.next();
            if (l9j != null) {
                String strName = c1082256e.A02.name();
                String strName2 = c1082256e.A03.name();
                L9J.A01(EnumC46662MKo.A06, C0RG.A00, strName, strName2, null, null, null, l9j.A03("waterfall_id", strA0i), l9j);
                if (l9j.A04() != null) {
                    l9j.A04().A00(strName, strName2, 857814851);
                }
            }
            try {
                String str2 = c1082256e.A00;
                EnumC1081956b enumC1081956b = c1082256e.A02;
                A00(context2, str2, enumC1081956b.accountManagerType);
                if (l9j != null) {
                    L9J.A01(EnumC46662MKo.A07, C0RG.A00, enumC1081956b.toString(), c1082256e.A03.toString(), null, null, null, l9j.A03("waterfall_id", strA0i), l9j);
                    if (l9j.A04() != null && (quickPerformanceLogger2 = l9j.A04().A00) != null) {
                        quickPerformanceLogger2.markerEnd(857814851, (short) 2);
                    }
                }
            } catch (Exception e) {
                if (l9j != null) {
                    L9J.A01(EnumC46662MKo.A05, C0RG.A00, c1082256e.A02.name(), c1082256e.A03.name(), null, LGR.A00(C0RG.A05), null, l9j.A03("errors", e.getMessage(), "waterfall_id", strA0i), l9j);
                    if (l9j.A04() != null && (quickPerformanceLogger = l9j.A04().A00) != null) {
                        quickPerformanceLogger.markerEnd(857814851, (short) 3);
                    }
                }
            }
        }
    }
}
