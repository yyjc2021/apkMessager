package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;

/* loaded from: classes9.dex */
public final class OJY implements InterfaceC22155Agf {
    public final /* synthetic */ Account A00;
    public final /* synthetic */ AccountManager A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    public OJY(Account account, AccountManager accountManager, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = accountManager;
        this.A00 = account;
        this.A03 = interfaceC44543KyP;
        this.A02 = c36624HaZ;
    }

    @Override // p000X.InterfaceC22155Agf
    public void C4R() {
    }

    @Override // p000X.InterfaceC22155Agf
    public void onSuccess() {
        String userData = this.A01.getUserData(this.A00, "sso_settings_v2");
        if (userData != null) {
            C2IO.A01(new OD1(this.A02, this.A03, userData));
        }
    }
}
