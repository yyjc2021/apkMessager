package p000X;

import android.accounts.Account;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class NQM implements AccountManagerCallback {
    public final /* synthetic */ Account A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C5H2 A02;

    public NQM(Account account, FbUserSession fbUserSession, C5H2 c5h2) {
        this.A02 = c5h2;
        this.A00 = account;
        this.A01 = fbUserSession;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture accountManagerFuture) {
        C5H2 c5h2 = this.A02;
        C273418w.A0E(c5h2.A05).execute(new RunnableC50068OBg(this.A01, c5h2));
    }
}
