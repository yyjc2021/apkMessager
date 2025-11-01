package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KVY implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForOpenMonController$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C55S A01;

    public KVY(FbUserSession fbUserSession, C55S c55s) {
        this.A01 = c55s;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C55S c55s = this.A01;
        if (AbstractC93734aB.A0t(c55s.A02).A05("external_zbd")) {
            ((C49Y) c55s.A03.get()).Cus(C18M.A00(82));
        }
    }
}
