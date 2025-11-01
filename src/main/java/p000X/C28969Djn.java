package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import java.util.List;

/* renamed from: X.Djn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28969Djn implements InterfaceC22155Agf {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Account A01;
    public final /* synthetic */ C30034E5x A02;
    public final /* synthetic */ C0CN A03;

    public C28969Djn(Account account, C30034E5x c30034E5x, C0CN c0cn, int i) {
        this.A02 = c30034E5x;
        this.A01 = account;
        this.A03 = c0cn;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC22155Agf
    public void C4R() {
        C18960nH.A0E(C30034E5x.__redex_internal_original_name, "Update failed");
        C30034E5x c30034E5x = this.A02;
        String str = AbstractC37439Hqf.__redex_internal_original_name;
        c30034E5x.A0A.add("Graphql Fetch Failed");
        C0CN c0cn = this.A03;
        int i = c0cn.element + 1;
        c0cn.element = i;
        Account[] accountArr = c30034E5x.A06;
        if (accountArr == null) {
            C24750yX.A0O("accounts");
            throw C0RU.createAndThrow();
        }
        if (i == accountArr.length) {
            c30034E5x.A0E(c30034E5x.A0F(this.A00));
        }
    }

    @Override // p000X.InterfaceC22155Agf
    public void onSuccess() {
        String str;
        C30034E5x c30034E5x = this.A02;
        String str2 = AbstractC37439Hqf.__redex_internal_original_name;
        AccountManager accountManager = c30034E5x.A00;
        if (accountManager == null) {
            str = "accountManager";
        } else {
            String userData = accountManager.getUserData(this.A01, AnonymousClass000.A00(263));
            List list = c30034E5x.A0A;
            if (userData == null) {
                userData = "no data";
            }
            list.add(userData);
            C0CN c0cn = this.A03;
            int i = c0cn.element + 1;
            c0cn.element = i;
            Account[] accountArr = c30034E5x.A06;
            if (accountArr != null) {
                if (i == accountArr.length) {
                    c30034E5x.A0E(c30034E5x.A0F(this.A00));
                    return;
                }
                return;
            }
            str = "accounts";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
