package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.ODh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50121ODh implements Runnable {
    public static final String __redex_internal_original_name = "BaseMobileConfigApi2Logger$log$1";
    public final /* synthetic */ N0U A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public RunnableC50121ODh(N0U n0u, String str, String str2) {
        this.A00 = n0u;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        N0U n0u = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        AtomicBoolean atomicBoolean = n0u.A04;
        if (atomicBoolean.get()) {
            C02M.A05("MobileConfigApi2LoggerImpl_scheduleLog", 1185915684);
            try {
                C24750yX.A0F(str2);
                n0u.A00(str, str2);
                C02M.A00(200563531);
                return;
            } finally {
            }
        }
        synchronized (n0u.A02) {
            if (atomicBoolean.get()) {
                C02M.A05("MobileConfigApi2LoggerImpl_scheduleLog", 1185915684);
                try {
                    C24750yX.A0F(str2);
                    n0u.A00(str, str2);
                    C02M.A00(200563531);
                } finally {
                }
            } else {
                n0u.A03.add(AbstractC36435HSq.A0e(str, str2));
            }
        }
    }
}
