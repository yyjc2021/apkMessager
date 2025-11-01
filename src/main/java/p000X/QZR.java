package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZR {
    public Throwable A00;
    public Throwable A01;

    public static final void A00(QZR qzr, Throwable th) {
        Throwable th2 = qzr.A01;
        if (th2 == null) {
            th2 = th;
        }
        qzr.A01 = th2;
        if (qzr.A00 != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            th = new Throwable(AbstractC10760Rg.A0Z(" Exception2: ", message), new Throwable("exception1", qzr.A00));
        }
        qzr.A00 = th;
    }

    public final C52398Pme A01(InterfaceC56028RuZ interfaceC56028RuZ) {
        P65 p65 = new P65(this, interfaceC56028RuZ, 0);
        C52398Pme c52398Pme = new C52398Pme();
        c52398Pme.A00 = p65;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52398Pme;
    }

    public final void A02() throws Throwable {
        Throwable th = this.A01;
        if (th != null) {
            throw th;
        }
    }
}
