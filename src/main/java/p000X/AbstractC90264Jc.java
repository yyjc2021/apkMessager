package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90264Jc extends AbstractC89554Fs {
    public static final AtomicInteger A03 = new AtomicInteger(0);
    public C28871Gq A00;
    public InterfaceC89024Dd A01;
    public C1HD A02;

    @Override // p000X.AbstractC89554Fs
    public C28871Gq A00() {
        C28871Gq c28871Gq = this.A00;
        if (c28871Gq != null) {
            return c28871Gq;
        }
        C24750yX.A0O("defaultRegistryCreator");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC89554Fs, p000X.C46H
    public File AWZ(C2OR c2or, C32471a2 c32471a2, int i) {
        String strA03 = C1S2.A03(i);
        int iIncrementAndGet = A03.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = super.A00;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerStart(38478381, iIncrementAndGet);
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(38478381, iIncrementAndGet, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, strA03);
        }
        if (lightweightQuickPerformanceLogger != null) {
            try {
                lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "start_get_path");
            } catch (Throwable th) {
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerEnd(38478381, iIncrementAndGet, (short) 3);
                }
                throw th;
            }
        }
        File fileAWZ = super.AWZ(c2or, c32471a2, i);
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "end_get_path");
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "start_path_config_creation");
        }
        if (this.A02 == null) {
            C24750yX.A0O("superstoreConstraintsProvider");
        } else {
            C1S5 c1s5 = new C1S5(c2or, i);
            c1s5.A01 = c32471a2;
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "end_path_config_creation");
            }
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "start_register_path");
            }
            InterfaceC89024Dd interfaceC89024Dd = this.A01;
            if (interfaceC89024Dd != null) {
                C1S9.A00(interfaceC89024Dd, c1s5, fileAWZ);
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "end_register_path");
                }
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerEnd(38478381, iIncrementAndGet, (short) 2);
                }
                return fileAWZ;
            }
            C24750yX.A0O("caskPluginMapper");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC89554Fs, p000X.C46H
    public File AZT(C2OR c2or, int i) {
        String strA03 = C1S2.A03(i);
        int iIncrementAndGet = A03.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = super.A00;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerStart(38478381, iIncrementAndGet);
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(38478381, iIncrementAndGet, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, strA03);
        }
        if (lightweightQuickPerformanceLogger != null) {
            try {
                lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "start_get_path");
            } catch (Throwable th) {
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerEnd(38478381, iIncrementAndGet, (short) 3);
                }
                throw th;
            }
        }
        File fileAZT = super.AZT(c2or, i);
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "end_get_path");
        }
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "start_path_config_creation");
        }
        if (this.A02 == null) {
            C24750yX.A0O("superstoreConstraintsProvider");
        } else {
            C1S5 c1s5 = new C1S5(c2or, i);
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "end_path_config_creation");
            }
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "start_register_path");
            }
            InterfaceC89024Dd interfaceC89024Dd = this.A01;
            if (interfaceC89024Dd != null) {
                C1S9.A00(interfaceC89024Dd, c1s5, fileAZT);
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerPoint(38478381, iIncrementAndGet, "end_register_path");
                }
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerEnd(38478381, iIncrementAndGet, (short) 2);
                }
                return fileAZT;
            }
            C24750yX.A0O("caskPluginMapper");
        }
        throw C0RU.createAndThrow();
    }
}
