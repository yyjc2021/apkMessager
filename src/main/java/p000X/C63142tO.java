package p000X;

import com.facebook.endtoend.EndToEnd;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import java.util.Set;

/* renamed from: X.2tO */
/* loaded from: classes2.dex */
public final class C63142tO extends AbstractC63212tX {

    /* renamed from: $t */
    public final int f220$t;
    public final Object A00;
    public final Object A01;

    public C63142tO(Object obj, Object obj2, int i) {
        this.f220$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC63212tX
    public void A02(int i, short s) {
        Integer num;
        if (this.f220$t != 0) {
            A01(i);
            return;
        }
        C1RX c1rx = (C1RX) this.A01;
        ((C1VI) C273418w.A0D(c1rx.A0E)).A01(c1rx.A0L);
        ((C1SK) C273418w.A0D(c1rx.A09)).A01(c1rx.A0M);
        C1Oq c1Oq = (C1Oq) C273418w.A0D(c1rx.A0A);
        C1VX c1vx = new C1VX();
        if (i == 544413960) {
            num = C0RG.A00;
        } else if (i == 544421695) {
            num = C0RG.A01;
        } else if (i != 544423579) {
            return;
        } else {
            num = C0RG.A0C;
        }
        C24750yX.A0G(num, 0);
        c1vx.A00 = num;
        c1vx.A04(C0RG.A00);
        c1vx.A03(C0RG.A01);
        c1vx.A02 = Short.valueOf(s);
        AbstractC63212tX.A00(c1Oq, c1vx, c1rx.A03);
        if (C18N.A1X(C1CO.A08(), 36323805437907660L)) {
            components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerEndWithActionIdNative(i, 0, s);
        }
        if (EndToEnd.A05() || EndToEnd.A04() || EndToEnd.isRunningEndToEndTest()) {
            Set setA0x = AbstractC12100Xa.A0x(c1rx.A0O);
            c1rx.A0V("native_libs_loaded", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, setA0x, null));
            c1rx.A0P("native_libs_loaded_count", setA0x.size());
        }
        C273418w.A0I(c1rx.A0C, i);
    }
}
