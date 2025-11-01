package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102804r0 {
    public final long A00;
    public final InterfaceC163427kR A01;
    public final InterfaceC161897hr A02;
    public final Object A03;
    public final Map A04;

    public C102804r0(InterfaceC163427kR interfaceC163427kR, InterfaceC161897hr interfaceC161897hr) {
        C24750yX.A0G(interfaceC163427kR, 1);
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.A01 = interfaceC163427kR;
        this.A02 = interfaceC161897hr;
        this.A00 = millis;
        this.A03 = new Object();
        this.A04 = new LinkedHashMap();
    }

    public final void A00(C5KQ c5kq) {
        Runnable runnable;
        C24750yX.A0G(c5kq, 0);
        synchronized (this.A03) {
            runnable = (Runnable) this.A04.remove(c5kq);
        }
        if (runnable != null) {
            this.A01.ADt(runnable);
        }
    }

    public final void A01(final C5KQ c5kq) {
        C24750yX.A0G(c5kq, 0);
        Runnable runnable = new Runnable() { // from class: X.5Ws
            public static final String __redex_internal_original_name = "TimeLimiter$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C102804r0 c102804r0 = this;
                c102804r0.A02.DDV(c5kq, 3);
            }
        };
        synchronized (this.A03) {
            this.A04.put(c5kq, runnable);
        }
        this.A01.Cu5(runnable, this.A00);
    }
}
