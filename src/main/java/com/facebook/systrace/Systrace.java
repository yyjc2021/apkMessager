package com.facebook.systrace;

import android.os.Build;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC12600aO;
import p000X.AbstractC20550q5;
import p000X.AbstractC23620vY;
import p000X.AbstractC24410xi;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C02N;
import p000X.C0OO;
import p000X.C0RU;
import p000X.C14J;
import p000X.C20150pL;
import p000X.C20680qL;

/* loaded from: classes.dex */
public abstract class Systrace {
    public static long A00;
    public static final ThreadLocal A01;
    public static final AtomicInteger A02;
    public static final String[][] A03;

    static {
        C20150pL c20150pL = AbstractC23620vY.A00;
        if (AbstractC12600aO.A03) {
            Method method = AbstractC12600aO.A02;
            if (method == null) {
                C0OO.A00(method);
                throw C0RU.createAndThrow();
            }
            AbstractC12600aO.A00(method, true);
        }
        AbstractC23620vY.A02(false, false);
        AbstractC24410xi abstractC24410xi = AbstractC24410xi.$redex_init_class;
        A02 = new AtomicInteger();
        A01 = new ThreadLocal() { // from class: X.13X
            @Override // java.lang.ThreadLocal
            public /* bridge */ /* synthetic */ Object initialValue() {
                return new AnonymousClass118();
            }
        };
        A03 = new String[][]{new String[]{"com.facebook.common.fury.FBSystraceReqContextLifecycleCallbacks.onActivate", "com.facebook.common.fury.FBSystraceReqContextLifecycleCallbacks.onDeactivate"}, new String[]{"com.facebook.common.plugins.fblogging.FbPluginsLogger.pluginMarkerStart", "com.facebook.common.plugins.fblogging.FbPluginsLogger.pluginMarkerEnd"}, new String[]{"com.facebook.common.plugins.fblogging.FbPluginsLogger.onSocketGetPluginsStart", "com.facebook.common.plugins.fblogging.FbPluginsLogger.onSocketGetPluginsEnd"}};
    }

    @NeverInline
    public static void A00() {
        if (Build.VERSION.SDK_INT >= 30) {
            C02N.A00();
        }
    }

    public static void A01(long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            C02N.A00();
        }
        if (A0F(j)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeEndSection();
            } else {
                AbstractC20550q5.A00("E");
            }
        }
    }

    public static void A02(long j, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            C02N.A00();
        }
        if (A0F(j)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeBeginSection(str);
            } else {
                FileOutputStream fileOutputStream = AbstractC20550q5.A00;
                AnonymousClass001.A1A(C20680qL.A00(str, 'B'));
            }
        }
    }

    public static void A07(Runnable runnable, String str) {
        A02(1L, str);
        try {
            runnable.run();
        } finally {
            A01(1L);
        }
    }

    public static void A08(String str) throws IOException {
        A00();
        if (A0F(1L)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeTraceCounter(str, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'C');
            c20680qLA00.A01(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A09(String str, int i, long j) {
        A00();
        if (A0F(4L)) {
            TraceDirect.asyncTraceBegin(str, i, C14J.A00(j));
        }
    }

    public static void A0A(String str, int i, long j) {
        A00();
        if (A0F(4L)) {
            long jA00 = C14J.A00(j);
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeAsyncTraceEnd(str, i, jA00);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'F');
            AnonymousClass002.A0E(c20680qLA00, (jA00 > 0L ? 1 : (jA00 == 0L ? 0 : -1)), jA00);
            c20680qLA00.A01(i);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A0B(String str, int i, String str2) {
        A00();
        if (A0F(8L)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeAsyncTraceStageBegin(str, i, 0L, str2);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'T');
            AnonymousClass002.A0E(c20680qLA00, (0L > 0L ? 1 : (0L == 0L ? 0 : -1)), 0L);
            c20680qLA00.A01(i);
            c20680qLA00.A03(str2);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A0C(String str, int i, String str2) {
        A00();
        if (A0F(4L)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeAsyncTraceRename(str, str2, i);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'F');
            c20680qLA00.A02("<M>");
            c20680qLA00.A01(i);
            c20680qLA00.A03(str2);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A0D(String str, int i, String str2) throws IOException {
        A00();
        if (A0F(64L)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeTraceMetadata(str, str2, i);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'M');
            c20680qLA00.A01(i);
            c20680qLA00.A03(str2);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static boolean A0F(long j) {
        return ((j & AbstractC23620vY.A02) == 0 && (A00 & j) == 0) ? false : true;
    }

    public static void A03(long j, String str, int i) {
        A00();
        if (A0F(j)) {
            TraceDirect.asyncTraceBegin(str, i, 0L);
        }
    }

    public static void A04(long j, String str, int i) {
        A00();
        if (A0F(j)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeEndAsyncFlow(str, i);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'f');
            c20680qLA00.A01(i);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A05(long j, String str, int i) throws IOException {
        A00();
        if (A0F(j)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeAsyncTraceEnd(str, i, 0L);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'F');
            AnonymousClass002.A0E(c20680qLA00, (0L > 0L ? 1 : (0L == 0L ? 0 : -1)), 0L);
            c20680qLA00.A01(i);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A06(long j, String str, int i) {
        A00();
        if (A0F(j)) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeStartAsyncFlow(str, i);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 's');
            c20680qLA00.A01(i);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }

    public static void A0E(String str, String str2, int i, long j, long j2) {
        A00();
        if (A0F(j)) {
            long jA00 = C14J.A00(j2);
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeAsyncTraceStageBegin(str, i, jA00, str2);
                return;
            }
            FileOutputStream fileOutputStream = AbstractC20550q5.A00;
            C20680qL c20680qLA00 = C20680qL.A00(str, 'T');
            AnonymousClass002.A0E(c20680qLA00, (jA00 > 0L ? 1 : (jA00 == 0L ? 0 : -1)), jA00);
            c20680qLA00.A01(i);
            c20680qLA00.A03(str2);
            AnonymousClass001.A1A(c20680qLA00);
        }
    }
}
