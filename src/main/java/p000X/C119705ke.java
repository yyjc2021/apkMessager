package p000X;

import android.os.SystemClock;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.common.dextricks.fallback.FallbackDexLoader;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119705ke {
    public static volatile FallbackDexLoader A03;
    public final HashSet A00;
    public final ExecutorService A01;
    public final boolean A02;

    public C119705ke(ExecutorService executorService, boolean z) {
        C24750yX.A0G(executorService, 2);
        this.A02 = z;
        this.A01 = executorService;
        this.A00 = new HashSet();
    }

    public final void A00(final InterfaceC75563dG interfaceC75563dG) {
        int i;
        boolean z;
        C02M.A05("ClassPreloadController.ensurePreloaded", 1203207896);
        try {
            if (AbstractC16520iV.A00 || !this.A02) {
                i = -1702383355;
            } else {
                HashSet hashSet = this.A00;
                synchronized (hashSet) {
                    z = !hashSet.add(interfaceC75563dG.getClass());
                }
                ClassMarkerLoader.loadIsClassPreloadRunMarker();
                if (!z) {
                    this.A01.execute(new Runnable() { // from class: X.3aN
                        public static final String __redex_internal_original_name = "ClassPreloadController$ensurePreloaded$2";

                        public static final void A00() {
                            FallbackDexLoader fallbackDexLoader = C119705ke.A03;
                            if (fallbackDexLoader != null) {
                                C0XA c0xa = (C0XA) fallbackDexLoader;
                                synchronized (c0xa) {
                                    long id = Thread.currentThread().getId();
                                    if (!c0xa.A05.remove(Long.valueOf(id))) {
                                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("Not paused for thread ", id));
                                    }
                                }
                            }
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC75563dG interfaceC75563dG2 = interfaceC75563dG;
                            String strA01 = AbstractC34521e6.A01(interfaceC75563dG2);
                            try {
                                SystemClock.elapsedRealtime();
                                C02M.A07("StartPreloading.%s", strA01, 1957283520);
                                try {
                                    FallbackDexLoader fallbackDexLoader = C119705ke.A03;
                                    if (fallbackDexLoader != null) {
                                        C0XA c0xa = (C0XA) fallbackDexLoader;
                                        synchronized (c0xa) {
                                            long id = Thread.currentThread().getId();
                                            if (!c0xa.A05.add(Long.valueOf(id))) {
                                                throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("Already paused for thread ", id));
                                            }
                                        }
                                    }
                                    interfaceC75563dG2.preloadClasses();
                                    A00();
                                    C02M.A00(-1761978539);
                                } catch (Throwable th) {
                                    A00();
                                    C02M.A00(-20282122);
                                    throw th;
                                }
                            } catch (Exception | NoClassDefFoundError | UnsatisfiedLinkError unused) {
                            }
                        }
                    });
                }
                i = -1133931886;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1418667099);
            throw th;
        }
    }
}
