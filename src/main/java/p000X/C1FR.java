package p000X;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1FR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1FR {
    public Locale A00;
    public final AtomicReference A01;
    public final AtomicReference A02;
    public final InterfaceC12750aj A03;
    public final InterfaceC12750aj A04;
    public final InterfaceC12750aj A05;

    public C1FR(InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3) {
        C24750yX.A0G(interfaceC12750aj, 1);
        C24750yX.A0G(interfaceC12750aj2, 2);
        C24750yX.A0G(interfaceC12750aj3, 3);
        this.A04 = interfaceC12750aj;
        this.A03 = interfaceC12750aj2;
        this.A05 = interfaceC12750aj3;
        this.A02 = new AtomicReference();
        this.A01 = new AtomicReference();
    }

    public static final void A00(C1FR c1fr) {
        int i;
        C02M.A05("FrscLanguagePackLoader.blockingWaitOnLoadThread", -2097663595);
        try {
            C1FV c1fv = (C1FV) c1fr.A02.get();
            if (c1fv != null) {
                C18960nH.A0F("FrscLanguagePackLoader", "Blocked on loader thread");
                try {
                    c1fv.setPriority(10);
                } catch (IllegalArgumentException e) {
                    C18960nH.A0S("FrscLanguagePackLoader", e, "Unable to load thread");
                }
                C02M.A05("ThreadJoin", -2122391336);
                try {
                    try {
                        c1fv.join();
                        i = 338358209;
                    } catch (InterruptedException e2) {
                        C18960nH.A0S("FrscLanguagePackLoader", e2, "Loading thread interrupted");
                        i = 707747646;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(-1584862675);
                    throw th;
                }
            }
            C02M.A00(1546098561);
        } catch (Throwable th2) {
            C02M.A00(-529258165);
            throw th2;
        }
    }
}
