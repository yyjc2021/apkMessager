package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3MM */
/* loaded from: classes2.dex */
public final class C3MM {
    public static final long A01 = C065606s.A04(AbstractC065506r.A02(C06q.A06, 2));
    public final C273418w A00 = C273518x.A00(65687);

    @NeverInline
    public static final long A00(C3MM c3mm, String str) {
        return ((UserFlowLogger) C273418w.A0D(c3mm.A00)).generateFlowId(716770366, str.hashCode());
    }

    public final void A01(EnumC46617MHz enumC46617MHz, String str) {
        C24750yX.A0G(str, 1);
        long jA00 = A00(this, str);
        if (((UserFlowLogger) C273418w.A0D(this.A00)).isOngoingFlow(jA00)) {
            ((UserFlowLogger) C273418w.A0D(this.A00)).flowMarkPoint(jA00, AbstractC10760Rg.A0k("qp_", enumC46617MHz.analyticEventName, "_click"));
        }
    }

    public final void A02(String str) {
        long jA00 = A00(this, str);
        if (((UserFlowLogger) C273418w.A0D(this.A00)).isOngoingFlow(jA00)) {
            ((UserFlowLogger) C273418w.A0D(this.A00)).flowMarkPoint(jA00, "qp_render_end");
            ((UserFlowLogger) C273418w.A0D(this.A00)).flowEndSuccess(jA00);
        }
    }

    public final void A03(String str, Integer num) {
        C24750yX.A0G(num, 1);
        long jA00 = A00(this, str);
        if (((UserFlowLogger) C273418w.A0D(this.A00)).isOngoingFlow(jA00)) {
            ((UserFlowLogger) C273418w.A0D(this.A00)).flowMarkPoint(jA00, AbstractC10760Rg.A0Z("qp_dismiss_", num.intValue() != 0 ? "new_fetch_initiated" : "user_action"));
        }
    }
}
