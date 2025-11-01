package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D92 {
    public final C273418w A01 = AbstractC22354AkF.A0B();
    public final C273418w A02 = C273318u.A00(82133);
    public final Object A03 = new Object();
    public CPR A00 = C26.A00;

    public static void A00(D92 d92, String str, int i) {
        A01(d92, new C22481AmL(str, d92, i));
    }

    public static final void A01(D92 d92, Function1 function1) {
        synchronized (d92.A03) {
            CPR cpr = d92.A00;
            if (cpr instanceof C25) {
                if (AbstractC93744aC.A0O(d92.A01).isOngoingFlow(((C25) cpr).A00)) {
                    function1.invoke(cpr);
                } else {
                    C273418w.A0G(d92.A02);
                }
            } else {
                if (!(cpr instanceof C26)) {
                    throw C18N.A16();
                }
                C273418w.A0G(d92.A02);
            }
        }
    }

    public final void A02() {
        synchronized (this.A03) {
            CPR cpr = this.A00;
            if (!C24750yX.areEqual(cpr, C26.A00)) {
                if (!(cpr instanceof C25)) {
                    throw C18N.A16();
                }
                C273418w.A0G(this.A02);
            }
        }
    }

    public final void A03(EnumC25999CMt enumC25999CMt, boolean z) {
        synchronized (this.A03) {
            if (!C24750yX.areEqual(this.A00, C26.A00)) {
                C273418w.A0G(this.A02);
            }
            if (z) {
                long jGenerateNewFlowId = AbstractC93744aC.A0O(this.A01).generateNewFlowId(231348960);
                C25 c25 = new C25();
                c25.A00 = jGenerateNewFlowId;
                c25.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = c25;
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
                String string = enumC25999CMt.toString();
                AbstractC22355AkG.A1T(userFlowLoggerA0O, string, jGenerateNewFlowId, false);
                AbstractC93744aC.A0O(this.A01).flowAnnotateWithCrucialData(jGenerateNewFlowId, "ENTRY_POINT", string);
            } else {
                long jGenerateNewFlowId2 = AbstractC93744aC.A0O(this.A01).generateNewFlowId(231349378);
                C25 c252 = new C25();
                c252.A00 = jGenerateNewFlowId2;
                c252.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = c252;
                AbstractC22355AkG.A1T(AbstractC93744aC.A0O(this.A01), enumC25999CMt.toString(), jGenerateNewFlowId2, false);
            }
        }
    }
}
