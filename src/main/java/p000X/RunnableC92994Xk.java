package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.logginginfra.falco.Identity;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4Xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC92994Xk implements Runnable {
    public static final String __redex_internal_original_name = "QPLConfigManager$$ExternalSyntheticLambda0";
    public final /* synthetic */ C91764Qe A00;

    public /* synthetic */ RunnableC92994Xk(C91764Qe c91764Qe) {
        this.A00 = c91764Qe;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int size;
        C0NH c0nh;
        C4D9 c4d9;
        InterfaceC88944Cu interfaceC88944Cu;
        C4VL c4vlA00;
        C91764Qe c91764Qe = this.A00;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = c91764Qe.A00;
        long jNowNanos = awakeTimeSinceBootClock.nowNanos();
        boolean z = false;
        try {
            AtomicReference atomicReference = c91764Qe.A07;
            C1J3 c1j3 = (C1J3) c91764Qe.A08.get();
            Identity identityA00 = c91764Qe.A04.A00();
            C1FT c1ft = c91764Qe.A05;
            C51281OpF c51281OpF = c91764Qe.A01;
            if (identityA00 != null) {
                try {
                    c4vlA00 = C4VL.A00(c51281OpF, identityA00, c1j3, c1ft, atomicReference);
                } catch (IOException e) {
                    C18960nH.A0I("QPLConfig", "failed to load config", e);
                }
                if (c4vlA00 != null) {
                    C1GT.A00(atomicReference, null, c4vlA00);
                    try {
                        InterfaceC76473fO interfaceC76473fO = c4vlA00.A04.A00;
                        int size2 = interfaceC76473fO != null ? interfaceC76473fO.size() : 0;
                        InterfaceC93404Za interfaceC93404Za = c4vlA00.A03.A00;
                        size = size2 + (interfaceC93404Za != null ? interfaceC93404Za.size() : 0);
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        size = 0;
                        c0nh = (C0NH) c91764Qe.A09.get();
                        if (c0nh != null) {
                        }
                        long jNowNanos2 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
                        c4d9 = c91764Qe.A0I;
                        if (c4d9 != null) {
                        }
                        interfaceC88944Cu = c91764Qe.A0J;
                        if (interfaceC88944Cu != null) {
                        }
                        if (!z) {
                        }
                        c91764Qe.A0G = jNowNanos2;
                        c91764Qe.A0E = size;
                    }
                    try {
                        if (c91764Qe.A07.get() != null) {
                            synchronized (c91764Qe) {
                            }
                        }
                        z = true;
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                        c0nh = (C0NH) c91764Qe.A09.get();
                        if (c0nh != null) {
                            c0nh.softReport("QPLConfig", "Failed to load config", e);
                        }
                        long jNowNanos22 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
                        c4d9 = c91764Qe.A0I;
                        if (c4d9 != null) {
                        }
                        interfaceC88944Cu = c91764Qe.A0J;
                        if (interfaceC88944Cu != null) {
                        }
                        if (!z) {
                        }
                        c91764Qe.A0G = jNowNanos22;
                        c91764Qe.A0E = size;
                    }
                } else {
                    size = 0;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
        long jNowNanos222 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
        c4d9 = c91764Qe.A0I;
        if (c4d9 != null) {
            c4d9.AHP(jNowNanos222, size, z);
        }
        interfaceC88944Cu = c91764Qe.A0J;
        if (interfaceC88944Cu != null) {
            interfaceC88944Cu.Bwx();
        }
        if (!z) {
            jNowNanos222 = -jNowNanos222;
        }
        c91764Qe.A0G = jNowNanos222;
        c91764Qe.A0E = size;
    }
}
