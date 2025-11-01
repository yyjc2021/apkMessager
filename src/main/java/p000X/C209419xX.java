package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.9xX */
/* loaded from: classes5.dex */
public final class C209419xX {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Long A03;
    public Long A04;
    public Long A05;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 2:
                return "halo_primary_controls";
            case 3:
                return "halo_details";
            case 4:
                return "reactions_tray";
            default:
                return "lower_hand_reminder_cta";
        }
    }

    public final void A01(Integer num) {
        C24750yX.A0G(num, 0);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
        long jGenerateNewFlowId = userFlowLoggerA0O.generateNewFlowId(989473313);
        C18O.A1I(userFlowLoggerA0O, A00(num), jGenerateNewFlowId, true);
        this.A03 = Long.valueOf(jGenerateNewFlowId);
    }

    public final void A02(boolean z, Integer num) {
        C24750yX.A0G(num, 0);
        if (!z) {
            A01(num);
            return;
        }
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
        long jGenerateNewFlowId = userFlowLoggerA0O.generateNewFlowId(989468398);
        C18O.A1I(userFlowLoggerA0O, A00(num), jGenerateNewFlowId, true);
        this.A05 = Long.valueOf(jGenerateNewFlowId);
    }
}
