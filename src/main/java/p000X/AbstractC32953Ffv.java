package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Ffv */
/* loaded from: classes7.dex */
public abstract class AbstractC32953Ffv {
    public void A00() {
    }

    public void A01() {
        if (this instanceof C32229F6i) {
            C32229F6i c32229F6i = (C32229F6i) this;
            C30229EEa c30229EEa = c32229F6i.A03;
            C30246EEu c30246EEu = c32229F6i.A04;
            C30229EEa.A0C(null, c32229F6i.A02, c30229EEa, c30246EEu, EnumC28021Bz.A25, c32229F6i.A00, c32229F6i.A01);
            return;
        }
        if (!(this instanceof C32230F6j)) {
            if (this instanceof C32228F6h) {
                C32228F6h c32228F6h = (C32228F6h) this;
                FbUserSession fbUserSession = c32228F6h.A02;
                ThreadSummary threadSummary = c32228F6h.A03;
                ((C48192Aj) C272118f.A01(67856)).A04(c32228F6h.A01, fbUserSession, threadSummary);
                return;
            }
            return;
        }
        C32230F6j c32230F6j = (C32230F6j) this;
        C30607EVz c30607EVz = c32230F6j.A04;
        ThreadSummary threadSummary2 = c32230F6j.A03;
        int i = c32230F6j.A00;
        C51b c51b = c32230F6j.A06;
        InterfaceC36423HSd interfaceC36423HSd = c32230F6j.A07;
        int i2 = c32230F6j.A01;
        C30607EVz.A07(c32230F6j.A02, threadSummary2, c30607EVz, c32230F6j.A05, c51b, interfaceC36423HSd, i, i2);
    }
}
