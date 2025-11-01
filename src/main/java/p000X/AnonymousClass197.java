package p000X;

import android.content.Context;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messenger.warmup.ClassPreloader;
import com.facebook.perf.background.BackgroundStartupDetector;

/* renamed from: X.197 */
/* loaded from: classes2.dex */
public final class AnonymousClass197 {
    public final C0M4 A00 = new C271818c(66918);

    private void forcePreloadClassesToLoad() {
    }

    public void A00() throws ClassNotFoundException {
        int i;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0G(contextA00, 0);
        if (C16320gt.A01(contextA00).A5N && BackgroundStartupDetector.Companion.A07()) {
            return;
        }
        forcePreloadClassesToLoad();
        ClassMarkerLoader.loadColdStartClassPreloadingStartMarker();
        if (C0w6.A04(contextA00, "messenger_preload_startup_classes_asap")) {
            try {
                try {
                    C14470de c14470deA00 = AbstractC16220gg.A01;
                    if (c14470deA00 == null) {
                        c14470deA00 = AbstractC16220gg.A00();
                    }
                    C14460dd c14460ddA00 = c14470deA00.A00("preloadClasses");
                    try {
                        if (!ClassTracingLogger.A01 && AbstractC64092vK.A00.compareAndSet(false, true)) {
                            ClassMarkerLoader.loadIsClassPreloadRunMarker();
                            ClassPreloader.preloadClasses();
                        }
                        c14460ddA00.close();
                        i = 929006773;
                    } finally {
                    }
                } catch (Throwable th) {
                    C02M.A00(516103765);
                    throw th;
                }
            } catch (Throwable unused) {
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A00.get();
                if (MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505027)) {
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "class_preloading_failed", true);
                }
                i = -2012362691;
            }
            C02M.A00(i);
        }
    }
}
