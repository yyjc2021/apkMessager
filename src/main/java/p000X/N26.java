package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N26 {
    public OYN A00;
    public OU5 A01;
    public List A02;

    public N26(OYN oyn) {
        this.A00 = oyn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final C46107LqW A00(String str) {
        C24750yX.A0G(str, 0);
        OYN oyn = this.A00;
        InterfaceC50836Of6 interfaceC50836Of6BMN = oyn.BMN();
        boolean zBa9 = interfaceC50836Of6BMN.Ba9();
        Double dValueOf = Double.valueOf(0.0d);
        if (!zBa9) {
            return AbstractC44810L6p.A0P(dValueOf, "Prediction is not enabled", false);
        }
        C5GU c5gu = new C5GU(oyn.B8J(), 1028134711);
        c5gu.A00();
        try {
            if (this.A01 == null) {
                return AbstractC44810L6p.A0P(dValueOf, "Predictor is not yet initialized", false);
            }
            if (interfaceC50836Of6BMN.Bbo()) {
                c5gu.A02("text_length", str.length());
            }
            if (interfaceC50836Of6BMN.BYX()) {
                C46107LqW c46107LqWA00 = oyn.Atw().A00(str);
                c5gu.A01("integrity_check_blocklist_end");
                if (!c46107LqWA00.A02 || !AnonymousClass001.A1U(c46107LqWA00.A00)) {
                    return AbstractC44811L6q.A0H(c46107LqWA00, dValueOf, false);
                }
            }
            List list = this.A02;
            if (list == null) {
                C24750yX.A0O("textValidators");
                throw C0RU.createAndThrow();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C46107LqW c46107LqWA002 = ((C46931MWv) it.next()).A00(str);
                if (!c46107LqWA002.A02) {
                    String str2 = c46107LqWA002.A01;
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c5gu.A01;
                    lightweightQuickPerformanceLogger.markerAnnotate(1028134711, "end_reason", str2);
                    lightweightQuickPerformanceLogger.markerEnd(1028134711, (short) 4);
                    return AbstractC44810L6p.A0P(dValueOf, str2, false);
                }
            }
            c5gu.A01("message_validation_end");
            OU5 ou5 = this.A01;
            if (ou5 == null) {
                throw AnonymousClass001.A0O();
            }
            C46107LqW c46107LqWCiD = ou5.CiD(c5gu, str);
            if (interfaceC50836Of6BMN.BaA() && c46107LqWCiD.A02) {
                c5gu.A01.markerAnnotate(1028134711, "prediction_score", ((Number) c46107LqWCiD.A00).doubleValue());
            }
            c5gu.A04(c46107LqWCiD.A02, c46107LqWCiD.A01);
            return c46107LqWCiD;
        } catch (Throwable th) {
            c5gu.A04(false, th.getMessage());
            return AbstractC44812L6r.A0f(dValueOf, th);
        }
    }

    public final synchronized void A01() {
        List listA07;
        OYN oyn = this.A00;
        InterfaceC50836Of6 interfaceC50836Of6BMN = oyn.BMN();
        if (interfaceC50836Of6BMN.Ba9()) {
            C5GU c5gu = new C5GU(oyn.B8J(), 1028142044);
            c5gu.A00();
            C46107LqW c46107LqWALQ = oyn.ALQ(c5gu);
            boolean z = c46107LqWALQ.A02;
            if (z) {
                Object obj = c46107LqWALQ.A00;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                this.A01 = (OU5) obj;
                if (interfaceC50836Of6BMN.BYX() || interfaceC50836Of6BMN.BYY()) {
                    oyn.Atw().A01();
                }
                if (interfaceC50836Of6BMN.BYf()) {
                    CYC cycAvI = oyn.AvI();
                    Set setA00 = AbstractC47258Mf7.A00(interfaceC50836Of6BMN.BH8());
                    C18P.A1I(cycAvI, setA00);
                    C46931MWv c46931MWv = new C46931MWv();
                    c46931MWv.A00 = cycAvI;
                    c46931MWv.A01 = setA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    listA07 = C24750yX.A07(c46931MWv);
                } else {
                    listA07 = C17700kr.A00;
                }
                this.A02 = listA07;
            }
            c5gu.A04(z, c46107LqWALQ.A01);
        }
    }
}
