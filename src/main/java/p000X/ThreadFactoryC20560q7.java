package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC20560q7 implements ThreadFactory {
    public final int A00;
    public final String A01;
    public final AtomicInteger A02 = new AtomicInteger(1);

    public ThreadFactoryC20560q7(String str, int i) {
        this.A01 = str;
        this.A00 = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Lacrima_");
        sbA0k.append(this.A01);
        sbA0k.append("_");
        sbA0k.append(this.A02.getAndIncrement());
        C21660s1 c21660s1 = C19510oB.A04;
        if (c21660s1 != null) {
            sbA0k.append(":");
            String str = c21660s1.A05;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            sbA0k.append(str);
        }
        final String string = sbA0k.toString();
        return new Thread(string) { // from class: X.0q6
            public static final String __redex_internal_original_name = "LacrimaExecutors$NamedThreadFactory$1";

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    AbstractC13400bm.A00(this.A00.A00, 820050873);
                } catch (Throwable th) {
                    AbstractC23000uN.A00().C3q("ExecutorSetPriority", th, null);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
    }
}
