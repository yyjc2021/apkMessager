package p000X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.L6y, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ThreadFactoryC44817L6y implements ThreadFactory {

    /* renamed from: $t */
    public final int f2624$t;

    public ThreadFactoryC44817L6y(int i) {
        this.f2624$t = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        String str;
        switch (this.f2624$t) {
            case 0:
                C24750yX.A0G(runnable, 0);
                str = "IABJSUnifiedJSBridge-executor";
                break;
            case 1:
                str = "BrowserLiteFragment-executor";
                break;
            case 2:
                str = "BrowserLiteWebViewClient-executor";
                break;
            case 3:
                str = "IntegrityLoggingController-executor";
                break;
            case 4:
                return new Thread(new Runnable() { // from class: X.3yz
                    public static final String __redex_internal_original_name = "TigonHttpClientAdapterModule$1$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC13400bm.A00(10, 917660757);
                        runnable.run();
                    }
                }, "SimpleTigonCallbacks");
            case 5:
                str = "com.facebook.papaya.scheduling_thread";
                break;
            case 6:
                str = "com.facebook.papaya.random_thread";
                break;
            case 7:
                Thread thread = new Thread(runnable);
                thread.setName("Prflo:Upload");
                AbstractC13400bm.A00(10, -1424478149);
                return thread;
            default:
                return null;
        }
        return new Thread(runnable, str);
    }
}
