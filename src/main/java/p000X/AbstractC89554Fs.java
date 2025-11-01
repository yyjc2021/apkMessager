package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4Fs */
/* loaded from: classes3.dex */
public abstract class AbstractC89554Fs implements C46H {
    public static final AtomicInteger A01 = new AtomicInteger(0);
    public final LightweightQuickPerformanceLogger A00 = QuickPerformanceLoggerProvider.getQPLInstance();

    public abstract C28871Gq A00();

    @Override // p000X.C46H
    public File AWZ(C2OR c2or, C32471a2 c32471a2, int i) {
        String strA03 = C1S2.A03(i);
        int iIncrementAndGet = A01.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A00;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerStart(38480731, iIncrementAndGet);
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(38480731, iIncrementAndGet, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, strA03);
        }
        if (lightweightQuickPerformanceLogger != null) {
            try {
                lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "start_get_path");
            } catch (Throwable th) {
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerEnd(38480731, iIncrementAndGet, (short) 3);
                }
                throw th;
            }
        }
        File fileBOn = BOn(c2or, c32471a2, i);
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "end_get_path");
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "start_path_migrator");
        }
        if ((c2or != null ? c2or.A01 : null) != null) {
            AbstractC96814g7.A00(c2or.A01, fileBOn, false);
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "end_path_migrator");
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "start_mkdirs");
        }
        fileBOn.mkdirs();
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "end_mkdirs");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            fileBOn.setLastModified(jCurrentTimeMillis);
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerEnd(38480731, iIncrementAndGet, (short) 2);
        }
        return fileBOn;
    }

    @Override // p000X.C46H
    public File AWa(C54872cV c54872cV) {
        C24750yX.A0G(c54872cV, 0);
        return AZT(null, c54872cV.A00);
    }

    @Override // p000X.C46H
    public /* synthetic */ File AZS(int i) {
        return AZT(null, i);
    }

    @Override // p000X.C46H
    public File AZT(C2OR c2or, int i) {
        String strA03 = C1S2.A03(i);
        if (strA03 == null) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0V("Invalid storage config id: ", i));
        }
        int iIncrementAndGet = A01.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A00;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerStart(38480731, iIncrementAndGet);
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(38480731, iIncrementAndGet, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, strA03);
        }
        try {
            File fileBOp = BOp(c2or, i);
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "start_path_migrator");
            }
            if ((c2or != null ? c2or.A01 : null) != null) {
                AbstractC96814g7.A00(c2or.A01, fileBOp, false);
            }
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "end_path_migrator");
            }
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "start_mkdirs");
            }
            fileBOp.mkdirs();
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38480731, iIncrementAndGet, "end_mkdirs");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > 0) {
                fileBOp.setLastModified(jCurrentTimeMillis);
            }
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerEnd(38480731, iIncrementAndGet, (short) 2);
            }
            return fileBOp;
        } catch (Throwable th) {
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerEnd(38480731, iIncrementAndGet, (short) 3);
            }
            throw th;
        }
    }

    @Override // p000X.C46H
    public File BOn(C2OR c2or, C32471a2 c32471a2, int i) {
        long j;
        HashMap map = new HashMap();
        if (c2or != null) {
            map.putAll(c2or.A02);
        }
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A00 && !map.containsKey("__scope__")) {
            String str = c32471a2.A01;
            map.put("__scope__", (str == null || AbstractC18130li.A0Q(str)) ? "__out_of_scope__" : String.valueOf(str));
        }
        if (i != 1852206675) {
            j = i == 1855827962 ? 1L : 2L;
            return A00().A03(map, i);
        }
        String strA00 = C18M.A00(151);
        if (!map.containsKey(strA00)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('v');
            sbA0k.append(j);
            map.put(strA00, sbA0k.toString());
        }
        return A00().A03(map, i);
    }

    @Override // p000X.C46H
    public /* synthetic */ File BOo(int i) {
        return BOp(null, i);
    }

    @Override // p000X.C46H
    public File BOp(C2OR c2or, int i) {
        long j;
        HashMap map = new HashMap();
        if (c2or != null) {
            map.putAll(c2or.A02);
        }
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A00 && !map.containsKey("__scope__")) {
            String strBC0 = BC0();
            if (strBC0 == null || AbstractC18130li.A0Q(strBC0)) {
                strBC0 = "__out_of_scope__";
            }
            map.put("__scope__", strBC0);
        }
        if (i != 1852206675) {
            j = i == 1855827962 ? 1L : 2L;
            return A00().A03(map, i);
        }
        String strA00 = C18M.A00(151);
        if (!map.containsKey(strA00)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('v');
            sbA0k.append(j);
            map.put(strA00, sbA0k.toString());
        }
        return A00().A03(map, i);
    }
}
