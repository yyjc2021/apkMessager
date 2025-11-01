package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gzj implements InterfaceC163847l9 {

    /* renamed from: $t */
    public final int f2001$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public Gzj(EVR evr, MigColorScheme migColorScheme, Function0 function0, int i) {
        this.f2001$t = i;
        this.A02 = evr;
        this.A00 = migColorScheme;
        this.A01 = function0;
    }

    private C31937Ew3 A00(C41681s6 c41681s6, ENZ enz) {
        C24750yX.A0I(c41681s6, enz);
        EVR evr = (EVR) this.A02;
        FbUserSession fbUserSession = evr.A00;
        if (fbUserSession != null) {
            MigColorScheme migColorScheme = (MigColorScheme) this.A00;
            AbstractC22352AkD.A1I(c41681s6);
            C32105Ez3 c32105Ez3 = new C32105Ez3();
            FbUserSession fbUserSession2 = evr.A00;
            if (fbUserSession2 != null) {
                c32105Ez3.A00 = fbUserSession2;
                c32105Ez3.A02 = enz;
                c32105Ez3.A01 = migColorScheme;
                C28262DSi c28262DSi = new C28262DSi((Function0) this.A01, 5);
                Bundle bundle = evr.mArguments;
                Long lA0j = bundle != null ? AbstractC22356AkH.A0j(bundle, "consumer_id") : null;
                C24750yX.A0G(migColorScheme, 2);
                C31937Ew3 c31937Ew3 = new C31937Ew3();
                c31937Ew3.A00 = fbUserSession;
                c31937Ew3.A02 = migColorScheme;
                c31937Ew3.A04 = enz;
                c31937Ew3.A01 = c32105Ez3;
                c31937Ew3.A03 = c28262DSi;
                c31937Ew3.A06 = "thread";
                c31937Ew3.A05 = lA0j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31937Ew3;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    private C31937Ew3 A01(C41681s6 c41681s6, ENZ enz) {
        C24750yX.A0I(c41681s6, enz);
        EVR evr = (EVR) this.A02;
        FbUserSession fbUserSession = evr.A00;
        if (fbUserSession != null) {
            MigColorScheme migColorScheme = (MigColorScheme) this.A00;
            AbstractC22352AkD.A1I(c41681s6);
            C32106Ez4 c32106Ez4 = new C32106Ez4();
            FbUserSession fbUserSession2 = evr.A00;
            if (fbUserSession2 != null) {
                c32106Ez4.A00 = fbUserSession2;
                c32106Ez4.A02 = enz;
                c32106Ez4.A01 = migColorScheme;
                C28262DSi c28262DSi = new C28262DSi((Function0) this.A01, 5);
                Bundle bundle = evr.mArguments;
                Long lA0j = bundle != null ? AbstractC22356AkH.A0j(bundle, "consumer_id") : null;
                C24750yX.A0G(migColorScheme, 2);
                C31937Ew3 c31937Ew3 = new C31937Ew3();
                c31937Ew3.A00 = fbUserSession;
                c31937Ew3.A02 = migColorScheme;
                c31937Ew3.A04 = enz;
                c31937Ew3.A01 = c32106Ez4;
                c31937Ew3.A03 = c28262DSi;
                c31937Ew3.A06 = "user_inbox";
                c31937Ew3.A05 = lA0j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31937Ew3;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163847l9
    public /* bridge */ /* synthetic */ C1GB Cpl(C41681s6 c41681s6, Object obj) {
        ENZ enz = (ENZ) obj;
        return this.f2001$t != 0 ? A01(c41681s6, enz) : A00(c41681s6, enz);
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        int i = this.f2001$t;
        C24750yX.A0G(c41681s6, 0);
        ENZ enzA00 = ENZ.A00();
        return i != 0 ? A01(c41681s6, enzA00) : A00(c41681s6, enzA00);
    }
}
