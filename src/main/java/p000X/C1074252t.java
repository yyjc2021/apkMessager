package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.52t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1074252t {
    public final C1074052r A00;

    public C1074252t(C1074052r c1074052r) {
        this.A00 = c1074052r;
    }

    public void A00() {
        C1074152s c1074152s = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1074152s.A01;
        c1ye.A05("messaging.stella.incomingmessageconfig.IncomingMessageConfigInterfaceSpec", "shouldDropEpdMessages");
        try {
            if (C1074152s.A00(c1074152s)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.stella.productionincomingmessage.stella.StellaImplementation", "shouldDropEpdMessages");
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
