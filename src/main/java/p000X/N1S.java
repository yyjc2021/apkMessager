package p000X;

import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.msys.mci.TraceLogger;

/* loaded from: classes9.dex */
public final class N1S {
    public final /* synthetic */ C46193Lt3 A00;

    public N1S(C46193Lt3 c46193Lt3) {
        this.A00 = c46193Lt3;
    }

    public void A00() {
        C46193Lt3 c46193Lt3 = this.A00;
        if (c46193Lt3.getContext() != null) {
            C28051Cd c28051Cd = C46193Lt3.A0x;
            ((C41758Jn3) c46193Lt3.A0Y.get()).A03(EnumC40074Izo.A0E, c46193Lt3.A03, C0RG.A01, "msgr_login_page");
        }
        C46193Lt3.A05(c46193Lt3);
        ((C48390N2d) c46193Lt3.A0b.get()).A01("regular_login");
        AbstractC44810L6p.A0J(c46193Lt3.A0S).A07(EnumC46611MHt.A0x);
        c46193Lt3.A0f.get();
        TraceLogger.broadcastEvent(10000008, 0, null);
        ((C2OL) c46193Lt3.A0T.get()).A02(LtJ.__redex_internal_original_name);
        ((C37931kS) c46193Lt3.A0R.get()).A08(EnumC46611MHt.A06, c46193Lt3.A02);
        AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
        C46193Lt3.A07(c46193Lt3, accountLoginSegueCredentials.A0A, accountLoginSegueCredentials.A0D, c46193Lt3.A1X() == MGO.A06 ? "switcher_add_account" : "login", true);
    }

    public void A01(String str) {
        C46193Lt3 c46193Lt3 = this.A00;
        ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0A = str;
        C28051Cd c28051Cd = C46193Lt3.A0x;
        if (c46193Lt3.A0E) {
            c46193Lt3.A0E = false;
            c46193Lt3.A1d();
        }
        if (c46193Lt3.A0G) {
            c46193Lt3.A0G = false;
            ((C37931kS) c46193Lt3.A0R.get()).A08(EnumC46611MHt.A02, c46193Lt3.A02);
        }
    }
}
