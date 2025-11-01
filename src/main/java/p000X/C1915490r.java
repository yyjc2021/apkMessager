package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;

/* renamed from: X.90r */
/* loaded from: classes5.dex */
public final class C1915490r {
    public final C273418w A00 = C18N.A0L();
    public final FbUserSession A01;
    public final C1Ae A02;

    public C1915490r(C1Ae c1Ae) {
        this.A02 = c1Ae;
        C271918d c271918d = new C271918d(c1Ae.A00.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
    }

    @NeverInline
    public static final C28061Ce A00(C1915490r c1915490r) {
        return C28061Ce.A01.A03(C28081Cg.A02(AbstractC28041Cc.A0B, C24750yX.A03(AbstractC103204s7.A0T)), ((FbUserSessionImpl) c1915490r.A01).A00);
    }

    public final void A01(List list) {
        C0M4 c0m4 = this.A00.A00;
        Set setA0w = AbstractC12100Xa.A0w(AbstractC18130li.A0N(AbstractC93754aD.A0q(C18N.A0R(c0m4), A00(this)), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0));
        if (setA0w.addAll(list)) {
            String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, setA0w, null);
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.CkF(A00(this), strA0j);
            c48cA0U.commit();
        }
    }
}
