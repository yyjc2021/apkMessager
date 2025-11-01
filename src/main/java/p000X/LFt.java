package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LFt {
    public InterfaceC76673fl A00;
    public final C30841Pv A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final Context A05;
    public final C0M4 A06;
    public final L77 A07;

    public LFt(C45U c45u) {
        Context contextA0A = ECF.A0A(null);
        this.A05 = contextA0A;
        this.A07 = (L77) C272118f.A01(65777);
        this.A04 = AbstractC44811L6q.A0F();
        this.A01 = AbstractC44812L6r.A0O();
        this.A06 = ECF.A0W(null, 115421);
        this.A02 = C271818c.A00(16661);
        this.A00 = c45u.BBz();
        this.A03 = ECF.A0U(contextA0A, 49242);
    }

    public static final LFt A00(C45U c45u) {
        return new LFt(c45u);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List A01(AnonymousClass391 anonymousClass391, LFt lFt, String str, boolean z) {
        boolean z2;
        if (anonymousClass391 != null ? str != null : str == null) {
            throw AnonymousClass001.A0L("Exactly one value should be null");
        }
        List<Account> listA0t = AnonymousClass001.A0t();
        if (!z || lFt.A07.A08("android.permission.GET_ACCOUNTS")) {
            listA0t = Arrays.asList(AccountManager.get(lFt.A05).getAccountsByType("com.google"));
            if (!listA0t.isEmpty()) {
                if (anonymousClass391 != null) {
                    boolean zContains = AbstractC44812L6r.A1C(((MobileConfigUnsafeContext) C1CO.A08()).BGE(36875747389932138L, "")).contains(anonymousClass391.toString());
                    StringLocaleUtil.A00("%s: isWhitelisted = %s", anonymousClass391, Boolean.valueOf(zContains));
                    ((C35261ff) lFt.A02.get()).A00(StringLocaleUtil.A00("%s.%s", zContains ? "tnc_email_api_enforcement.whitelist_caller" : "tnc_email_api_enforcement.not_whitelist_caller", anonymousClass391));
                    if (zContains) {
                        return listA0t;
                    }
                }
                if (str == null) {
                    str = "UNKNOWN_PURPOSE";
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Account account : listA0t) {
                    if (!str.equals("OMNI_PURPOSE")) {
                        C48656NEv c48656NEv = (C48656NEv) lFt.A06.get();
                        String str2 = account.name;
                        Preconditions.checkNotNull(str2);
                        z2 = c48656NEv.A00(str2, str);
                    }
                    StringLocaleUtil.A00("returnEmail = %s", Boolean.valueOf(z2));
                    ((C35261ff) lFt.A02.get()).A00(StringLocaleUtil.A00("%s.%s", z2 ? "tnc_email_api_enforcement.return_number" : "tnc_email_api_enforcement.filter_number", str));
                    if (z2) {
                        arrayListA0t.add(account);
                    }
                }
                return arrayListA0t;
            }
        }
        return listA0t;
    }

    public ArrayList A02() {
        List listA01 = A01(null, this, "OMNI_PURPOSE", true);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA01.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((Account) it.next()).name);
        }
        return arrayListA0t;
    }

    @NeverInline
    public Account[] A03(boolean z) {
        AbstractC93744aC.A17(C18P.A0H());
        List listA01 = A01(null, this, "OMNI_PURPOSE", z);
        return (Account[]) listA01.toArray(new Account[listA01.size()]);
    }
}
