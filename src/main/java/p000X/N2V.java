package p000X;

import android.os.Handler;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class N2V {
    public FragmentActivity A00;
    public C48300Mys A01;
    public JKF A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC50407ORi A06;
    public Integer A07;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "account_switcher";
            case 2:
                return "login_silent";
            case 3:
                return "splash_page";
            case 4:
                return "account_switcher_add_account";
            case 5:
                return "caa_login_form";
            case 6:
                return "caa_client_data_fetch";
            default:
                return "login_form";
        }
    }

    public void A01(int i) {
        if ((i != 0 || this.A06 == null) && this.A06 == null) {
            if (i != -1) {
                C18960nH.A0E("MessengerSmartLockRetrievalController", "could not handle multiple credential result");
                return;
            }
            if (C18N.A1X(C18N.A0N(this.A05), 18309759118693718L)) {
                this.A01.A00("multiple_account_case_dialog_login");
                if (this.A06 != null) {
                    throw AnonymousClass001.A0R("getId");
                }
            } else if (this.A06 != null) {
                this.A01.A00("multiple_account_case_prefill");
                throw AnonymousClass001.A0R("getId");
            }
        }
    }

    public void A02(InterfaceC50407ORi interfaceC50407ORi) {
        FragmentActivity fragmentActivity = this.A00;
        ((C48702NLo) this.A04.get()).A04(C0RG.A0B, A00(this.A07));
        if (interfaceC50407ORi == null || fragmentActivity == null) {
            return;
        }
        Integer num = this.A07;
        if (num == C0RG.A0N || num == C0RG.A0Y || C18N.A0Q(this.A03).Atr(AbstractC37941kT.A0L, 0) < 3) {
            this.A06 = interfaceC50407ORi;
            C48300Mys c48300Mys = this.A01;
            C0M4 c0m4 = c48300Mys.A01;
            c48300Mys.A00 = ECF.A0y(c0m4).generateNewFlowId(2298329);
            C18O.A1I(ECF.A0y(c0m4), "smartlock", c48300Mys.A00, true);
            String strA00 = A00(num);
            ECF.A0y(c48300Mys.A01).flowAnnotate(c48300Mys.A00, strA00, "");
            ((C48702NLo) this.A04.get()).A04(C0RG.A0A, strA00);
            ((Handler) this.A02.A00.getValue()).post(new O71(new O86(this)));
        }
    }
}
