package com.facebook.profilo.provider.qpl;

import android.util.Log;
import android.util.SparseIntArray;
import com.facebook.jni.HybridData;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceConfigExtras;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AbstractC09650Lw;
import p000X.AbstractC10760Rg;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.AnonymousClass009;
import p000X.AnonymousClass055;
import p000X.AnonymousClass056;
import p000X.AnonymousClass057;
import p000X.AnonymousClass058;
import p000X.AnonymousClass066;
import p000X.C055401p;
import p000X.C064606f;
import p000X.C06S;
import p000X.C0DX;
import p000X.C0KV;
import p000X.C0MU;
import p000X.C0Mj;
import p000X.C0RU;
import p000X.C0zU;
import p000X.C20050pB;
import p000X.InterfaceC09520Lc;
import p000X.InterfaceC09780Mr;

/* loaded from: classes.dex */
public final class QplEventsProvider extends AbstractC24870yj implements InterfaceC09520Lc {
    public static final long ACTION_ID_MASK = 65535;
    public static final long EVENT_LEVEL_MASK = -1152921504606846976L;
    public static final long FLAGS_MASK = 1152640029630136320L;
    public static final int MAX_STRING_ANNOTATION = 512;
    public static final int MAX_STRING_TAGS = 1024;
    public static final String QPL_ALL_USER_FLOW_EVENTS = "provider.qpl.all_user_flow_events";
    public static final String QPL_BUFFERS = "provider.qpl.buffers";
    public static final String QPL_POINT_MAX_LEVEL_CONFIG_PARAM = "provider.qpl.point_max_level";
    public static final String QPL_WHITELIST_CONFIG_PARAM = "provider.qpl.event_whitelist";
    public static final long SUSPECT_TIMESTAMP_FLAG = 281474976710656L;
    public static final String TAG_IDENTIFIER = "tags";
    public static final long TRIGGER_EVENT_FLAG = 562949953421312L;
    public static final long UNIQUE_ID_MASK = 281474976645120L;
    public HybridData mHybridData;
    public boolean mIgnoreNativeLibrary;
    public volatile boolean mIsNativeTracingEnabled;
    public QuickPerformanceLogger mQPL;
    public final CopyOnWriteArrayList mQplLoggerInstances;
    public volatile SparseIntArray mTracingEvents;
    public final ThreadLocal triggerTimestamp;
    public static final int PROVIDER_QPL = ProvidersRegistry.A00.A02("qpl");
    public static final int[] ALWAYS_ON_QPL_EVENTS = {8136209};
    public static final QplEventsProvider sInstance = new QplEventsProvider();

    public QplEventsProvider() {
        super(null, null);
        this.mTracingEvents = new SparseIntArray(4);
        this.mQplLoggerInstances = new CopyOnWriteArrayList();
        this.triggerTimestamp = new ThreadLocal();
    }

    private synchronized boolean ensureNativeLibrary() {
        if (!this.mIgnoreNativeLibrary) {
            if (this.mHybridData == null) {
                try {
                    if (C20050pB.loadLibrary("profilo_qplprovider")) {
                        this.mHybridData = initHybrid();
                    } else {
                        this.mIgnoreNativeLibrary = true;
                    }
                } catch (UnsatisfiedLinkError e) {
                    Log.w("Profilo/QplEventsProvider", "Failed to load native library", e);
                    this.mIgnoreNativeLibrary = true;
                }
            }
            return true;
        }
        return false;
    }

    private int[] extendQplAllowlistWithDefaults(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = ALWAYS_ON_QPL_EVENTS;
        int[] iArr3 = new int[iArr2.length + length];
        System.arraycopy(iArr, 0, iArr3, 0, length);
        System.arraycopy(iArr2, 0, iArr3, length, iArr2.length);
        return iArr3;
    }

    public static String getBufferSpecificParamIfAny(String str, int i, int i2) {
        return i > 1 ? AbstractC10760Rg.A0P(str, '.', i2) : str;
    }

    public static native HybridData initHybrid();

    private native void nativeUpdateTracingState(int[] iArr);

    @NeverInline
    public synchronized void enableNativeQPLTracing() {
        this.mIsNativeTracingEnabled = true;
    }

    public void onMarkerDrop(int i, int i2, long j) {
        onMarkerDrop(i, false, i2, j);
    }

    public static QplEventsProvider get() {
        return sInstance;
    }

    private int[] getDesiredNormalEventsForTracing(int[] iArr) {
        int i;
        SparseIntArray sparseIntArray = this.mTracingEvents;
        int size = sparseIntArray.size();
        int[] iArr2 = null;
        if (iArr != null || size != 0) {
            if (sparseIntArray.get(-1) > 0) {
                return InterfaceC09520Lc.A00;
            }
            int i2 = 0;
            int length = (iArr == null ? 0 : iArr.length) + size;
            if (length != 0) {
                iArr2 = new int[length];
                if (iArr != null) {
                    int length2 = iArr.length;
                    int i3 = 0;
                    i = 0;
                    while (i3 < length2) {
                        iArr2[i] = iArr[i3];
                        i3++;
                        i++;
                    }
                } else {
                    i = 0;
                }
                while (i2 < size) {
                    iArr2[i] = sparseIntArray.keyAt(i2);
                    i2++;
                    i++;
                }
            }
        }
        return iArr2;
    }

    public static String getLoggerInstanceID(TraceContext traceContext, int i) {
        return AbstractC10760Rg.A0P(traceContext.A0D, '-', i);
    }

    public static int[] getTraceQPLBufferIdxs(TraceContext traceContext) {
        int[] iArrA03 = traceContext.A08.A03(QPL_BUFFERS);
        return iArrA03 == null ? new int[]{0} : iArrA03;
    }

    public static QplEventsProvider newInstance() {
        return new QplEventsProvider();
    }

    private void updateNativeTracingState() {
        if (this.mIsNativeTracingEnabled && ensureNativeLibrary()) {
            nativeUpdateTracingState(getListenerMarkers().A00);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass058 getListenerFlags() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x003a, code lost:
    
        if (r0 == null) goto L29;
     */
    @Override // p000X.InterfaceC09520Lc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass055 getListenerMarkers() {
        int[] desiredNormalEventsForTracing;
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            AbstractC09650Lw abstractC09650Lw = (AbstractC09650Lw) ((C0KV) c055401p.A01.get(AnonymousClass009.A01));
            if (abstractC09650Lw != null) {
                AnonymousClass057[] anonymousClass057Arr = ((AnonymousClass056) abstractC09650Lw.A07((C0Mj) c055401p.A04.get())).A01;
                int length = anonymousClass057Arr.length;
                int[] iArr = new int[length];
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    iArr[i2] = anonymousClass057Arr[i].A01;
                    i++;
                    i2++;
                }
                if (length != 0) {
                    desiredNormalEventsForTracing = getDesiredNormalEventsForTracing(iArr);
                }
                return new AnonymousClass055(desiredNormalEventsForTracing, null);
            }
            desiredNormalEventsForTracing = getDesiredNormalEventsForTracing(null);
        }
        return AnonymousClass055.A03;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "profilo_event_provider";
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_QPL;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        return PROVIDER_QPL & TraceEvents.sProviders;
    }

    public boolean hasQuickPerformanceLogger() {
        return this.mQPL != null;
    }

    public boolean isNormalEventAllowed(int i) {
        SparseIntArray sparseIntArray = this.mTracingEvents;
        return sparseIntArray.get(-1) > 0 || sparseIntArray.get(i) > 0;
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkEvent(InterfaceC09780Mr interfaceC09780Mr) {
        int i;
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f c064606f = (C064606f) it.next();
            if (C064606f.A06(c064606f, interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.BcL())) {
                C0zU c0zU = c064606f.A00;
                if (c0zU != null) {
                    long jA00 = 64 + C0zU.A00("type") + C0zU.A00(interfaceC09780Mr.BGr());
                    Iterator it2 = interfaceC09780Mr.AnV().iterator();
                    while (it2.hasNext()) {
                        jA00 += C0zU.A00(AnonymousClass001.A0h(it2));
                    }
                    C0zU.A05(c0zU, interfaceC09780Mr, jA00);
                    C0zU.A04(c0zU, interfaceC09780Mr);
                    if (C0zU.A07(c0zU, interfaceC09780Mr)) {
                    }
                }
                MultiBufferLogger multiBufferLogger = c064606f.A04;
                int i2 = 0;
                multiBufferLogger.writeStandardEntry(7, 51, 0L, 0, interfaceC09780Mr.getMarkerId(), 0, ((interfaceC09780Mr.Amt() << 60) & EVENT_LEVEL_MASK) | C064606f.A00(interfaceC09780Mr.BLs()));
                int iWriteStandardEntry = multiBufferLogger.writeStandardEntry(7, 59, 0L, 0, interfaceC09780Mr.getMarkerId(), 0, C064606f.A00(interfaceC09780Mr.BLs()));
                multiBufferLogger.writeBytesEntry(1, 57, multiBufferLogger.writeBytesEntry(1, 56, iWriteStandardEntry, "type"), interfaceC09780Mr.BGr());
                List listAnV = interfaceC09780Mr.AnV();
                int size = listAnV.size();
                while (i2 < size) {
                    int i3 = i2 + 1;
                    String str = (String) listAnV.get(i2);
                    i2 = i3 + 1;
                    String str2 = (String) listAnV.get(i3);
                    int iWriteBytesEntry = multiBufferLogger.writeBytesEntry(1, 56, iWriteStandardEntry, str);
                    if (str2 == null) {
                        str2 = StrictModeDI.empty;
                    }
                    int length = str2.length();
                    if (length > 512) {
                        int i4 = 0;
                        do {
                            i = i4 + 512;
                            iWriteBytesEntry = multiBufferLogger.writeBytesEntry(1, 57, iWriteBytesEntry, str2.substring(i4, Math.min(length, i)));
                            i4 = i;
                        } while (i < length);
                    } else {
                        multiBufferLogger.writeBytesEntry(1, 57, iWriteBytesEntry, str2);
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f c064606f = (C064606f) it.next();
            C0zU c0zU = c064606f.A00;
            if (c0zU != null) {
                C0zU.A05(c0zU, interfaceC09780Mr, 32 + C0zU.A00(interfaceC09780Mr.AvM()) + C0zU.A00(interfaceC09780Mr.AvN()));
                if (C0zU.A07(c0zU, interfaceC09780Mr)) {
                }
            }
            int markerId = interfaceC09780Mr.getMarkerId();
            boolean zBcL = interfaceC09780Mr.BcL();
            C064606f.A04(c064606f, interfaceC09780Mr.AvM(), interfaceC09780Mr.AvN(), markerId, interfaceC09780Mr.BLs(), interfaceC09780Mr.Atq(), interfaceC09780Mr.AvX(), interfaceC09780Mr.AvJ(), zBcL);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerPoint(InterfaceC09780Mr interfaceC09780Mr, String str, C06S c06s, long j, long j2, boolean z, int i) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f c064606f = (C064606f) it.next();
            if (i <= c064606f.A02 && C064606f.A06(c064606f, interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.BcL())) {
                C0zU c0zU = c064606f.A00;
                if (c0zU != null) {
                    long jA00 = 32 + C0zU.A00(str);
                    if (c06s != null) {
                        jA00 = jA00 + C0zU.A00("QPL::data") + C0zU.A00(c06s.toString());
                    }
                    C0zU.A05(c0zU, interfaceC09780Mr, jA00);
                    if (C0zU.A07(c0zU, interfaceC09780Mr)) {
                    }
                }
                C064606f.A05(c064606f, str, c06s != null ? c06s.toString() : null, interfaceC09780Mr.getMarkerId(), i, interfaceC09780Mr.AvX(), C064606f.A00(interfaceC09780Mr.BLs()), interfaceC09780Mr.BcL(), z);
            }
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            ((C064606f) it.next()).A07(interfaceC09780Mr);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            this.triggerTimestamp.set(Long.valueOf(System.nanoTime()));
            c055401p.A0E((interfaceC09780Mr.Atq() << 32) | interfaceC09780Mr.getMarkerId(), AnonymousClass009.A01, 0);
        }
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            ((C064606f) it.next()).A07(interfaceC09780Mr);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f c064606f = (C064606f) it.next();
            C0zU c0zU = c064606f.A00;
            if (c0zU != null) {
                C0zU.A05(c0zU, interfaceC09780Mr, 32L);
                if (!C0zU.A07(c0zU, interfaceC09780Mr)) {
                    c0zU.A05.remove(InterfaceC09780Mr.A00(interfaceC09780Mr));
                }
            }
            int markerId = interfaceC09780Mr.getMarkerId();
            boolean zBcL = interfaceC09780Mr.BcL();
            C064606f.A01(c064606f, markerId, interfaceC09780Mr.BLs(), interfaceC09780Mr.Atq(), interfaceC09780Mr.Akm(), interfaceC09780Mr.AvX(), interfaceC09780Mr.AvJ(), zBcL, !interfaceC09780Mr.BcP(), false);
        }
    }

    @Override // p000X.AbstractC24870yj
    public boolean requiresSynchronousCallbacks() {
        return true;
    }

    private int[] getListenerMarkersForNative() {
        return getListenerMarkers().A00;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(-561358212, C0DX.A03(-1883740770));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(1942287159, C0DX.A03(800229478));
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0067, code lost:
    
        r3 = r4.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0069, code lost:
    
        if (r3 == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x006b, code lost:
    
        monitor-enter(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x006c, code lost:
    
        r2 = p000X.AnonymousClass001.A11(new java.util.HashMap(r3.A04));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x007b, code lost:
    
        if (r2.hasNext() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x007d, code lost:
    
        r1 = (p000X.C0zT) r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0085, code lost:
    
        if (r1.A09 == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0087, code lost:
    
        p000X.C0zU.A02(r1, r3);
        r1.A09 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x008d, code lost:
    
        monitor-exit(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x008e, code lost:
    
        r12.mQplLoggerInstances.remove(r4);
     */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(-1387458835);
        int[] traceQPLBufferIdxs = getTraceQPLBufferIdxs(traceContext);
        SparseIntArray sparseIntArrayClone = this.mTracingEvents.clone();
        int i = 0;
        while (true) {
            int length = traceQPLBufferIdxs.length;
            if (i >= length) {
                break;
            }
            int i2 = traceQPLBufferIdxs[i];
            int[] iArrA03 = traceContext.A08.A03(getBufferSpecificParamIfAny(QPL_WHITELIST_CONFIG_PARAM, length, i2));
            if (iArrA03 == null) {
                iArrA03 = new int[]{-1};
            } else if (i == 0) {
                extendQplAllowlistWithDefaults(iArrA03);
            }
            for (int i3 : iArrA03) {
                AnonymousClass066.A00(sparseIntArrayClone);
                int i4 = sparseIntArrayClone.get(i3);
                if (i4 == 1) {
                    sparseIntArrayClone.delete(i3);
                } else if (i4 > 1) {
                    sparseIntArrayClone.put(i3, i4 - 1);
                }
            }
            String loggerInstanceID = getLoggerInstanceID(traceContext, i2);
            Iterator it = this.mQplLoggerInstances.iterator();
            while (true) {
                if (it.hasNext()) {
                    C064606f c064606f = (C064606f) it.next();
                    if (c064606f.A05.equals(loggerInstanceID)) {
                        break;
                    }
                }
            }
            i++;
        }
        this.mTracingEvents = sparseIntArrayClone;
        QuickPerformanceLogger quickPerformanceLogger = this.mQPL;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.updateListenerMarkers();
        }
        updateNativeTracingState();
        C0DX.A09(734793714, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x003f  */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTraceStarted(TraceContext traceContext, C0MU c0mu) {
        boolean z;
        int iA03 = C0DX.A03(-1845284512);
        int[] traceQPLBufferIdxs = getTraceQPLBufferIdxs(traceContext);
        SparseIntArray sparseIntArrayClone = this.mTracingEvents.clone();
        int i = 0;
        while (true) {
            int length = traceQPLBufferIdxs.length;
            if (i >= length) {
                Number number = (Number) this.triggerTimestamp.get();
                if (number != null) {
                    BufferLogger.writeStandardEntry(traceContext.A09, 4, 42, number.longValue(), 0, 0, 0, 0L);
                    this.triggerTimestamp.remove();
                }
                this.mTracingEvents = sparseIntArrayClone;
                QuickPerformanceLogger quickPerformanceLogger = this.mQPL;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.updateListenerMarkers();
                }
                updateNativeTracingState();
                C0DX.A09(186457599, iA03);
                return;
            }
            int i2 = traceQPLBufferIdxs[i];
            Buffer buffer = traceContext.A0F[i2];
            TraceConfigExtras traceConfigExtras = traceContext.A08;
            String strA0P = QPL_WHITELIST_CONFIG_PARAM;
            if (length > 1) {
                strA0P = AbstractC10760Rg.A0P(QPL_WHITELIST_CONFIG_PARAM, '.', i2);
            }
            int[] iArrA03 = traceConfigExtras.A03(strA0P);
            if (i == 0) {
                z = traceContext.A08.A02(QPL_ALL_USER_FLOW_EVENTS, true);
            }
            if (iArrA03 == null) {
                iArrA03 = new int[]{-1};
            } else if (i == 0) {
                iArrA03 = extendQplAllowlistWithDefaults(iArrA03);
            }
            Arrays.sort(iArrA03);
            for (int i3 : iArrA03) {
                if (sparseIntArrayClone == null) {
                    AnonymousClass066.A00(sparseIntArrayClone);
                    throw C0RU.createAndThrow();
                }
                sparseIntArrayClone.put(i3, sparseIntArrayClone.get(i3) + 1);
            }
            TraceConfigExtras traceConfigExtras2 = traceContext.A08;
            String strA0P2 = QPL_POINT_MAX_LEVEL_CONFIG_PARAM;
            if (length > 1) {
                strA0P2 = AbstractC10760Rg.A0P(QPL_POINT_MAX_LEVEL_CONFIG_PARAM, '.', i2);
            }
            int iA00 = traceConfigExtras2.A00(strA0P2, 9);
            MultiBufferLogger multiBufferLogger = new MultiBufferLogger();
            multiBufferLogger.addBuffer(buffer);
            C064606f c064606f = new C064606f(multiBufferLogger, getLoggerInstanceID(traceContext, i2), iArrA03, iA00, traceContext.A05, z);
            this.mQplLoggerInstances.add(c064606f);
            if (traceContext.A08.A02("trace_config.aggregator.enabled", false)) {
                C0zU c0zU = new C0zU(c064606f);
                c064606f.A00 = c0zU;
                c0zU.A02 = traceContext.A08.A00("trace_config.aggregator.max_rate_bytes_per_ms", 32);
                c0zU.A03 = traceContext.A08.A00("trace_config.aggregator.max_aggregation_duration_ms", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                c0zU.A01 = traceContext.A08.A00("trace_config.aggregator.min_event_count", 5);
                c0zU.A00 = traceContext.A08.A00("trace_config.aggregator.max_event_count", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
            i++;
        }
    }

    public void onMetadataCollected(InterfaceC09780Mr interfaceC09780Mr) {
    }

    @Override // p000X.InterfaceC09520Lc
    public void setQuickPerformanceLogger(QuickPerformanceLogger quickPerformanceLogger) {
        this.mQPL = quickPerformanceLogger;
    }

    public void onMarkerAnnotate(int i, boolean z, int i2, String str, String str2, long j) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f.A04((C064606f) it.next(), str, str2, i, i2, i2, j, (short) 0, z);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f c064606f = (C064606f) it.next();
            C0zU c0zU = c064606f.A00;
            if (c0zU != null) {
                C0zU.A05(c0zU, interfaceC09780Mr, 32L);
                if (!C0zU.A07(c0zU, interfaceC09780Mr)) {
                    c0zU.A05.remove(InterfaceC09780Mr.A00(interfaceC09780Mr));
                }
            }
            C064606f.A02(c064606f, interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.BLs(), interfaceC09780Mr.Atq(), interfaceC09780Mr.AvX(), interfaceC09780Mr.BcL(), !interfaceC09780Mr.BcP());
        }
    }

    public void onMarkerStart(int i, int i2, long j, boolean z) {
        onMarkerStart(i, false, i2, j, z);
    }

    public void onMarkerStop(int i, int i2, long j, boolean z) {
        onMarkerStop(i, false, i2, j, z);
    }

    public void onMarkEvent(int i, boolean z, String str, int i2, String[] strArr, long j) {
        int i3;
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f c064606f = (C064606f) it.next();
            if (C064606f.A06(c064606f, i, z)) {
                MultiBufferLogger multiBufferLogger = c064606f.A04;
                long j2 = (i2 << 60) & EVENT_LEVEL_MASK;
                long jA00 = C064606f.A00(i);
                int i4 = 0;
                multiBufferLogger.writeStandardEntry(7, 51, 0L, 0, i, 0, j2 | jA00);
                int iWriteStandardEntry = multiBufferLogger.writeStandardEntry(7, 59, 0L, 0, i, 0, jA00);
                multiBufferLogger.writeBytesEntry(1, 57, multiBufferLogger.writeBytesEntry(1, 56, iWriteStandardEntry, "type"), str);
                int length = strArr.length;
                while (i4 < length) {
                    int i5 = i4 + 1;
                    String str2 = strArr[i4];
                    i4 = i5 + 1;
                    String str3 = strArr[i5];
                    int iWriteBytesEntry = multiBufferLogger.writeBytesEntry(1, 56, iWriteStandardEntry, str2);
                    if (str3 == null) {
                        str3 = StrictModeDI.empty;
                    }
                    int length2 = str3.length();
                    if (length2 > 512) {
                        int i6 = 0;
                        do {
                            i3 = i6 + 512;
                            iWriteBytesEntry = multiBufferLogger.writeBytesEntry(1, 57, iWriteBytesEntry, str3.substring(i6, Math.min(length2, i3)));
                            i6 = i3;
                        } while (i3 < length2);
                    } else {
                        multiBufferLogger.writeBytesEntry(1, 57, iWriteBytesEntry, str3);
                    }
                }
            }
        }
    }

    public void onMarkerPoint(int i, boolean z, String str, String str2, int i2, int i3, long j, boolean z2) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f.A05((C064606f) it.next(), str, str2, i, i2, j, C064606f.A00(i3), z, z2);
        }
    }

    public void onMarkEvent(int i, String str, int i2, String[] strArr, long j) {
        onMarkEvent(i, false, str, i2, strArr, j);
    }

    public void onMarkerAnnotate(int i, int i2, String str, String str2, long j) {
        onMarkerAnnotate(i, false, i2, str, str2, j);
    }

    public void onMarkerStart(int i, boolean z, int i2, long j, boolean z2) {
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            this.triggerTimestamp.set(Long.valueOf(System.nanoTime()));
            c055401p.A0E((i2 << 32) | i, AnonymousClass009.A01, 0);
        }
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f.A03((C064606f) it.next(), i, i2, i2, j, z, z2, true);
        }
    }

    public void onMarkerStop(int i, boolean z, int i2, long j, boolean z2) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f.A01((C064606f) it.next(), i, i2, i2, 0, j, (short) 0, z, z2, true);
        }
    }

    public void onMarkerDrop(int i, boolean z, int i2, long j) {
        Iterator it = this.mQplLoggerInstances.iterator();
        while (it.hasNext()) {
            C064606f.A02((C064606f) it.next(), i, i2, i2, j, z, false);
        }
    }

    public void onMarkerPoint(int i, String str, String str2, int i2, int i3, long j, boolean z) {
        onMarkerPoint(i, false, str, str2, i2, i3, j, z);
    }
}
