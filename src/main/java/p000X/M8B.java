package p000X;

import android.content.Intent;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M8B extends AbstractC63332tk {
    public static final C33511cA A01;
    public static final L7I A02;
    public static final C1c2 A03;
    public String A00;

    static {
        C1c2 c1c2 = new C1c2();
        A03 = c1c2;
        C46476M7o c46476M7o = new C46476M7o();
        A02 = c46476M7o;
        A01 = new C33511cA(c46476M7o, c1c2, "Auth.Api.Identity.SignIn.API");
    }

    public final SignInCredential A04(Intent intent) throws C682739i {
        if (intent == null) {
            throw new C682739i(Status.A06);
        }
        Status status = (Status) AbstractC44813L6s.A0Q(intent, Status.CREATOR, "status");
        if (status == null) {
            throw new C682739i(Status.A04);
        }
        if (status.A00 > 0) {
            throw new C682739i(status);
        }
        SignInCredential signInCredential = (SignInCredential) AbstractC44813L6s.A0Q(intent, SignInCredential.CREATOR, "sign_in_credential");
        if (signInCredential != null) {
            return signInCredential;
        }
        throw new C682739i(Status.A06);
    }

    public final AnonymousClass416 A05() {
        this.A01.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set<L7H> set = L7H.A00;
        synchronized (set) {
        }
        for (L7H l7h : set) {
            if (!(l7h instanceof M8F)) {
                throw AnonymousClass001.A0p();
            }
            InterfaceC50560OYp interfaceC50560OYp = ((M8F) l7h).A09;
            if (interfaceC50560OYp != null) {
                interfaceC50560OYp.DN8();
            }
        }
        C33631cM.A03();
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC47629MlY.A01};
        O2T o2t = new O2T();
        o2t.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2t;
        lggA00.A02 = false;
        return LGG.A00(this, lggA00, 1554, 1);
    }
}
