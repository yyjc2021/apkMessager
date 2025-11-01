package com.facebook.common.dextricks.classtracing.logger;

import android.util.Log;
import com.facebook.common.dextricks.ClassLoadsTracer$$ExternalSyntheticLambda0;
import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.systrace.Systrace;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p000X.AbstractC16520iV;
import p000X.AbstractC23620vY;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.InterfaceC16480iN;

/* loaded from: classes.dex */
public final class ClassTracingLogger {
    public static final CopyOnWriteArraySet A00 = new CopyOnWriteArraySet();
    public static volatile boolean A01;
    public static volatile boolean A02;
    public static volatile boolean A03;
    public static volatile boolean A04;
    public static volatile boolean A05;

    static {
        InterfaceC16480iN interfaceC16480iN = new InterfaceC16480iN() { // from class: X.0iO
            @Override // p000X.InterfaceC16480iN
            public void Car() {
                if (Systrace.A0F(34359738368L)) {
                    Systrace.A03(34359738368L, "CLASS_LOAD_TRACE", 0);
                    ClassTracingLogger.A04 = true;
                    ClassTracingLogger.A01();
                }
            }

            @Override // p000X.InterfaceC16480iN
            public void Cas() throws IOException {
                if (Systrace.A0F(34359738368L)) {
                    ClassTracingLogger.A04 = false;
                    ClassTracingLogger.A01();
                    Systrace.A05(34359738368L, "CLASS_LOAD_TRACE", 0);
                }
            }
        };
        String[][] strArr = Systrace.A03;
        AbstractC23620vY.A01(interfaceC16480iN);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012 A[Catch: all -> 0x005d, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:16:0x0032, B:18:0x0038, B:21:0x003d, B:22:0x004b, B:24:0x0051, B:10:0x0012, B:12:0x001c, B:15:0x002e, B:14:0x0025), top: B:32:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: all -> 0x005d, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:16:0x0032, B:18:0x0038, B:21:0x003d, B:22:0x004b, B:24:0x0051, B:10:0x0012, B:12:0x001c, B:15:0x002e, B:14:0x0025), top: B:32:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[Catch: all -> 0x005d, LOOP:0: B:22:0x004b->B:24:0x0051, LOOP_END, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:16:0x0032, B:18:0x0038, B:21:0x003d, B:22:0x004b, B:24:0x0051, B:10:0x0012, B:12:0x001c, B:15:0x002e, B:14:0x0025), top: B:32:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A01() {
        boolean z;
        Iterator it;
        boolean z2 = A03;
        boolean z3 = false;
        if (A02 || A04) {
            A05 = true;
            boolean z4 = !z2;
            boolean z5 = A02;
            boolean z6 = A04;
            if (z4) {
                try {
                    C20050pB.loadLibrary("classtracing");
                    ClassTracingLoggerNativeHolder.sIsInitialized = true;
                    ClassTracingLoggerNativeHolder.configureTracing(z5, z6);
                    z = true;
                } catch (UnsatisfiedLinkError e) {
                    Log.w("ClassTracingLoggerNH", "Failed to load native library", e);
                    z = false;
                }
                A03 = z;
                if (A03 && ClassId.sInitialized) {
                    z3 = true;
                }
                A01 = z3;
                AbstractC16520iV.A00 = A01;
                AbstractC16520iV.A01 = true;
                it = A00.iterator();
                while (it.hasNext()) {
                    ((ClassLoadsTracer$$ExternalSyntheticLambda0) it.next()).onInitializationFinished(true);
                }
            } else {
                ClassTracingLoggerNativeHolder.configureTracing(z5, z6);
                z = true;
                A03 = z;
                if (A03) {
                    z3 = true;
                }
                A01 = z3;
                AbstractC16520iV.A00 = A01;
                AbstractC16520iV.A01 = true;
                it = A00.iterator();
                while (it.hasNext()) {
                }
            }
        } else {
            z = false;
            if (!z2) {
                A03 = z;
                if (A03) {
                }
                A01 = z3;
                AbstractC16520iV.A00 = A01;
                AbstractC16520iV.A01 = true;
                it = A00.iterator();
                while (it.hasNext()) {
                }
            }
        }
    }

    public static void A02(int i) {
        if (A03) {
            ClassTracingLoggerNativeHolder.classLoadStarted(null);
            ClassTracingLoggerNativeHolder.classLoaded((i << 32) | 2425405050L);
        }
    }

    public static long[] A03() {
        if (!A05) {
            return new long[0];
        }
        long[] jArrLoadedClassIds = ClassTracingLoggerNativeHolder.loadedClassIds();
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = 0;
        boolean z = false;
        for (long j : jArrLoadedClassIds) {
            if (j != -1) {
                int i2 = (int) (j & KeyPairVersion.UINT32MAX);
                if (i2 != 1505373456 && i2 != 1215735889) {
                    z = true;
                } else if (!mapA0w.containsKey(Long.valueOf(j)) || z) {
                    z = false;
                }
                int i3 = i + 1;
                jArrLoadedClassIds[i] = j;
                if (i2 == 1505373456 || i2 == 1215735889) {
                    mapA0w.put(Long.valueOf(j), true);
                }
                i = i3;
            }
        }
        return Arrays.copyOf(jArrLoadedClassIds, i);
    }

    public static void beginClassLoad(String str) {
        if (A01 && ClassTracingLoggerNativeHolder.sIsInitialized) {
            ClassTracingLoggerNativeHolder.classLoadStarted(str);
        }
    }

    public static void classLoaded(Class cls) {
        long classId;
        if (A01 && ClassTracingLoggerNativeHolder.sIsInitialized) {
            if (ClassId.sInitialized) {
                classId = ClassId.getClassId(cls);
                if (((-281474976710656L) & classId) != 0) {
                    throw AnonymousClass001.A0p();
                }
                Thread threadCurrentThread = Thread.currentThread();
                if (threadCurrentThread != null) {
                    classId |= (threadCurrentThread.getId() & QplEventsProvider.ACTION_ID_MASK) << 48;
                }
            } else {
                classId = -1;
            }
            ClassTracingLoggerNativeHolder.classLoaded(classId);
        }
    }

    public static void classNotFound() {
        if (A01 && ClassTracingLoggerNativeHolder.sIsInitialized) {
            ClassTracingLoggerNativeHolder.classLoadCancelled();
        }
    }

    public static HashMap A00() {
        Thread[] threadArr = new Thread[Thread.activeCount() + 20];
        int iEnumerate = Thread.enumerate(threadArr);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < iEnumerate; i++) {
            mapA0w.put(Long.valueOf(threadArr[i].getId()), threadArr[i].getName());
        }
        return mapA0w;
    }
}
