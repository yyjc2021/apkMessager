package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2Ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49072Ej {
    public final Map A00 = new HashMap();
    public final C49022Ed A01;
    public final C49062Ei A02;

    public C49072Ej(C49022Ed c49022Ed, C49062Ei c49062Ei) {
        this.A01 = c49022Ed;
        this.A02 = c49062Ei;
        c49022Ed.A02 = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[Catch: 3mU -> 0x00e0, IOException -> 0x00e5, all -> 0x00f9, TryCatch #8 {3mU -> 0x00e0, IOException -> 0x00e5, blocks: (B:20:0x007d, B:22:0x0081, B:23:0x0084, B:25:0x0088, B:27:0x0090, B:29:0x0098, B:35:0x00c2, B:37:0x00cf, B:39:0x00dc, B:30:0x00a6, B:32:0x00ae, B:33:0x00bc), top: B:70:0x007d, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2 A[Catch: 3mU -> 0x00e0, IOException -> 0x00e5, all -> 0x00f9, TryCatch #8 {3mU -> 0x00e0, IOException -> 0x00e5, blocks: (B:20:0x007d, B:22:0x0081, B:23:0x0084, B:25:0x0088, B:27:0x0090, B:29:0x0098, B:35:0x00c2, B:37:0x00cf, B:39:0x00dc, B:30:0x00a6, B:32:0x00ae, B:33:0x00bc), top: B:70:0x007d, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed A[DONT_GENERATE, PHI: r2 r3
      0x00ed: PHI (r2v10 X.2El) = (r2v7 X.2El), (r2v12 X.2El) binds: [B:43:0x00eb, B:39:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00ed: PHI (r3v3 com.facebook.quicklog.LightweightQuickPerformanceLogger) = 
      (r3v2 com.facebook.quicklog.LightweightQuickPerformanceLogger)
      (r3v4 com.facebook.quicklog.LightweightQuickPerformanceLogger)
     binds: [B:43:0x00eb, B:39:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC49092El A00(long j) {
        Long lValueOf;
        InterfaceC49092El interfaceC49092El;
        int i;
        int[] iArr;
        InterfaceC49092El interfaceC49092ElA00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        String str;
        short s;
        Map map = this.A00;
        synchronized (map) {
            lValueOf = Long.valueOf(j);
            interfaceC49092El = (InterfaceC49092El) map.get(lValueOf);
        }
        if (interfaceC49092El != null) {
            return interfaceC49092El;
        }
        C49022Ed c49022Ed = this.A01;
        int i2 = (int) ((j >>> 32) & QplEventsProvider.ACTION_ID_MASK);
        try {
            try {
                iArr = AbstractC27721At.A00[1];
            } catch (IndexOutOfBoundsException unused) {
                iArr = new int[0];
            }
            i = iArr[i2];
        } catch (IndexOutOfBoundsException unused2) {
            i = -1;
        }
        int iA00 = AbstractC32601aJ.A00(j);
        String strBGU = ((MobileConfigUnsafeContext) C272118f.A01(16391)).BGU(C1DO.A07, j);
        c49022Ed.A00.now();
        C49102Em c49102Em = new C49102Em(strBGU);
        Map map2 = c49102Em.A00;
        map2.put("conduit", "mobile_config");
        map2.put("conduit_info", AbstractC10760Rg.A0B(i, iA00, ":"));
        Map map3 = c49022Ed.A01;
        synchronized (map3) {
            Integer numValueOf = Integer.valueOf(i);
            if (map3.get(numValueOf) == null) {
                map3.put(numValueOf, new HashSet());
            }
            ((Set) map3.get(numValueOf)).add(lValueOf);
        }
        C49062Ei c49062Ei = this.A02;
        try {
            try {
                lightweightQuickPerformanceLogger = c49062Ei.A03;
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerStart(37945345);
                }
                str = c49102Em.A02;
            } catch (C79383mU unused3) {
                interfaceC49092ElA00 = C49062Ei.A00(c49102Em, c49062Ei);
                synchronized (map) {
                }
            } catch (IOException unused4) {
                interfaceC49092ElA00 = C49062Ei.A00(c49102Em, c49062Ei);
                synchronized (map) {
                }
            }
            if (str == null || !str.contains("\"version\":")) {
                interfaceC49092ElA00 = C49062Ei.A00(c49102Em, c49062Ei);
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(37945345, "name", interfaceC49092ElA00.getName());
                    if (interfaceC49092ElA00 instanceof C49212Ex) {
                        lightweightQuickPerformanceLogger.markerAnnotate(37945345, "error", ((C49212Ex) interfaceC49092ElA00).A00);
                        s = 3;
                    } else {
                        s = 2;
                    }
                    lightweightQuickPerformanceLogger.markerEnd(37945345, s);
                }
            } else {
                if (str.contains("\"cctype\":\"dense\"")) {
                    interfaceC49092ElA00 = new C110285Et(c49102Em, c49062Ei.A01, AbstractC110245Ep.A00(str), c49062Ei.A02);
                } else if (str.contains("\"cctype\":\"table\"")) {
                    interfaceC49092ElA00 = new C5FT(c49102Em, c49062Ei.A01, AbstractC110245Ep.A01(str), c49062Ei.A02);
                }
                if (lightweightQuickPerformanceLogger != null) {
                }
            }
            synchronized (map) {
                map.put(lValueOf, interfaceC49092ElA00);
            }
            return interfaceC49092ElA00;
        } finally {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c49062Ei.A03;
            if (lightweightQuickPerformanceLogger2 != null) {
                lightweightQuickPerformanceLogger2.markerEnd(37945345, (short) 4);
            }
        }
    }
}
