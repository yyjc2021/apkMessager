package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final class TmC implements U8a {
    public TLI A00;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0061  */
    @Override // p000X.U8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        boolean z;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (!(abstractC57240SjS instanceof SOP)) {
            if (abstractC57240SjS instanceof SOL) {
                SOL sol = (SOL) abstractC57240SjS;
                TLI tli = this.A00;
                String str = sol.A00;
                C59347Tmj c59347Tmj = new C59347Tmj(u8u, sol, this);
                FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                C110745Hh c110745Hh = (C110745Hh) tli.A03.get();
                ((Executor) c110745Hh.A03.get()).execute(new RunnableC59727TwO(new C58920Tf0(fbUserSessionA06, tli, c59347Tmj), c110745Hh, str, "", TLI.A01(tli)));
                return;
            }
            return;
        }
        SOP sop = (SOP) abstractC57240SjS;
        TLI tli2 = this.A00;
        String str2 = sop.A01;
        C30441Nv c30441Nv = sop.A00;
        C59346Tmi c59346Tmi = new C59346Tmi(u8u, sop, this);
        String str3 = sop.A02;
        FbUserSession fbUserSessionA062 = C1BN.A06(C18Q.A09());
        C110745Hh c110745Hh2 = (C110745Hh) tli2.A03.get();
        String strA03 = ((C30851Pw) tli2.A05.get()).A03();
        String strA0v = AbstractC36438HSt.A0v(tli2.A06);
        C58920Tf0 c58920Tf0 = new C58920Tf0(fbUserSessionA062, tli2, c59346Tmi);
        String strJoin = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, c30441Nv);
        boolean zA01 = TLI.A01(tli2);
        if (TLI.A01(tli2)) {
            z = ((C97454hG) tli2.A02.get()).A01();
        }
        c110745Hh2.A01(c58920Tf0, strA03, str2, strA0v, strJoin, str3, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC41983JtE.A00((C0NH) tli2.A00.get(), C18N.A0Q(tli2.A01), JK7.A01)), "", zA01, z, !AbstractC41983JtE.A00((C0NH) tli2.A00.get(), C18N.A0Q(tli2.A01), JK7.A02).isEmpty(), C18N.A0Q(tli2.A01).Ac7(JK7.A0A, false));
    }
}
