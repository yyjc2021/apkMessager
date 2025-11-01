package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1DI */
/* loaded from: classes2.dex */
public final class C1DI {
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public InterfaceC056402f A00;
    public final C16390h0 A01;
    public final C273418w A02 = C273518x.A00(65663);

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A03;
        C4JC c4jcA06 = c28051Cd.A06("sso_stored_in_account_manager");
        C24750yX.A0C(c4jcA06);
        A03 = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("sso_version_stored_in_account_manager");
        C24750yX.A0C(c4jcA062);
        A04 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("username_stored_in_account_manager");
        C24750yX.A0C(c4jcA063);
        A05 = (C28051Cd) c4jcA063;
    }

    public C1DI() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        this.A01 = c16390h0A01;
        if (c16390h0A01.ABR) {
            this.A00 = ((C056302e) C272118f.A01(66309)).A00("sso_version_stored_in_account_manager");
        }
    }

    public final void A00() {
        InterfaceC056402f interfaceC056402f;
        C48c c48cA0A = C273418w.A0A(this.A02);
        c48cA0A.Ck8(A04, 1);
        c48cA0A.commit();
        if (!this.A01.ABR || (interfaceC056402f = this.A00) == null) {
            return;
        }
        C06F c06fAQD = interfaceC056402f.AQD();
        c06fAQD.A08("sso_version_stored_in_account_manager", 1);
        c06fAQD.A0D();
    }
}
