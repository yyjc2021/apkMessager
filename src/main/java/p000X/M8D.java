package p000X;

import android.accounts.Account;
import android.os.Bundle;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M8D extends AbstractC63332tk {
    public static final C33511cA A00;
    public static final L7I A01;
    public static final C1c2 A02;
    public static final C48358Mzw A03;

    static {
        C1c2 c1c2 = new C1c2();
        A02 = c1c2;
        C46478M7q c46478M7q = new C46478M7q();
        A01 = c46478M7q;
        A00 = new C33511cA(c46478M7q, c1c2, "GoogleAuthService.API");
        A03 = new C48358Mzw("Auth", "GoogleAuthServiceClient");
    }

    public static /* bridge */ /* synthetic */ void A02(Status status, AnonymousClass415 anonymousClass415, Object obj) {
        if (status.A00 <= 0 ? anonymousClass415.A00.A0G(obj) : anonymousClass415.A04(AbstractC47420Mhp.A00(status))) {
            return;
        }
        A03.A00("The task is already complete.", C18N.A1Z());
    }

    public final AnonymousClass416 A04(Account account, Bundle bundle, String str) {
        C1ZW.A03(account, "Account name cannot be null!");
        C1ZW.A06(str, "Scope cannot be null!");
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC47609MlE.A02};
        C49879O2g c49879O2g = new C49879O2g();
        c49879O2g.A02 = this;
        c49879O2g.A00 = account;
        c49879O2g.A03 = str;
        c49879O2g.A01 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = c49879O2g;
        return LGG.A00(this, lggA00, 1512, 1);
    }
}
