package p000X;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2dd */
/* loaded from: classes2.dex */
public final class C55322dd {
    public static NRE A02;
    public static String A03;
    public final NotificationManager A00;
    public final Context A01;
    public static final Object A05 = new Object();
    public static Set A04 = new HashSet();
    public static final Object A06 = new Object();

    public C55322dd(Context context) {
        this.A01 = context;
        this.A00 = (NotificationManager) context.getSystemService("notification");
    }

    public static C55322dd A00(Context context) {
        return new C55322dd(context);
    }

    public void A01(String str, int i, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            this.A00.notify(str, i, notification);
            return;
        }
        Context context = this.A01;
        String packageName = context.getPackageName();
        C48868NcP c48868NcP = new C48868NcP();
        c48868NcP.A02 = packageName;
        c48868NcP.A00 = i;
        c48868NcP.A03 = str;
        c48868NcP.A01 = notification;
        int i2 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (A06) {
            NRE nre = A02;
            if (nre == null) {
                Context applicationContext = context.getApplicationContext();
                nre = new NRE();
                nre.A03 = AnonymousClass001.A0w();
                nre.A04 = AnonymousClass001.A0x();
                nre.A00 = applicationContext;
                HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
                AbstractC11190Tg.A00(handlerThread);
                nre.A02 = handlerThread;
                handlerThread.start();
                nre.A01 = new Handler(handlerThread.getLooper(), nre);
                i2 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A02 = nre;
            }
            nre.A01.obtainMessage(i2, c48868NcP).sendToTarget();
        }
        this.A00.cancel(str, i);
    }

    @NeverInline
    public boolean A02() {
        return this.A00.areNotificationsEnabled();
    }

    public boolean A03() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return i < 34 ? this.A01.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0 : AbstractC184858mi.A00(this.A00);
        }
        return true;
    }
}
