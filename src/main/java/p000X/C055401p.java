package p000X;

import android.os.HandlerThread;
import android.os.StrictMode;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceConfigExtras;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.mmapbuf.core.MmapBufferManager;
import com.facebook.profilo.writer.NativeTraceWriter;
import com.facebook.profilo.writer.NativeTraceWriterCallbacks;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.01p */
/* loaded from: classes.dex */
public final class C055401p {
    public static final ThreadLocal A0B = new ThreadLocal() { // from class: X.01q
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream("/dev/urandom");
                    try {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                        fileInputStream.read(byteBufferAllocate.array());
                        Random random = new Random(byteBufferAllocate.getLong());
                        fileInputStream.close();
                        return random;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    throw new RuntimeException("Cannot read from /dev/urandom", e);
                }
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
    };
    public static volatile C055401p A0C;
    public C06Z A00;
    public final SparseArray A01;
    public final String A02;
    public final AtomicReference A04;
    public final InterfaceC09580Ln A06;
    public final C0NV A07;
    public final MmapBufferManager A08;
    public final File A09;
    public volatile boolean A0A;
    public final AtomicReferenceArray A05 = new AtomicReferenceArray(4);
    public final AtomicInteger A03 = new AtomicInteger(0);

    public C055401p(SparseArray sparseArray, C0Mj c0Mj, InterfaceC09580Ln interfaceC09580Ln, C0NV c0nv, MmapBufferManager mmapBufferManager, File file, String str) {
        this.A01 = sparseArray;
        this.A04 = new AtomicReference(c0Mj);
        this.A08 = mmapBufferManager;
        this.A09 = file;
        this.A02 = str;
        this.A07 = c0nv;
        this.A06 = interfaceC09580Ln;
    }

    public static void A05(C055401p c055401p, TraceContext traceContext) {
        AtomicInteger atomicInteger;
        int i;
        int i2 = 0;
        do {
            AtomicReferenceArray atomicReferenceArray = c055401p.A05;
            while (!atomicReferenceArray.compareAndSet(i2, traceContext, null)) {
                if (atomicReferenceArray.get(i2) != traceContext) {
                    i2++;
                }
            }
            do {
                atomicInteger = c055401p.A03;
                i = atomicInteger.get();
            } while (!atomicInteger.compareAndSet(i, (1 << i2) ^ i));
            return;
        } while (i2 < 4);
        Log.w("Profilo/TraceControl", "Could not reset Trace Context to null");
    }

    public TraceContext A09(int i, long j) {
        TraceContext traceContextA02 = A02(this, null, i, j);
        if (traceContextA02 != null) {
            return new TraceContext(traceContextA02);
        }
        return null;
    }

    public void A0C() {
        this.A0A = true;
    }

    public boolean A0E(long j, int i, int i2) {
        int iA01;
        int iA00;
        long jAbs;
        if (!this.A0A) {
            int i3 = this.A03.get() | ((i2 & 2) != 0 ? 8 : 7);
            if (((i3 ^ (-1)) & (i3 + 1) & ((1 << 4) - 1)) != 0) {
                C0KV c0kv = (C0KV) this.A01.get(i);
                if (c0kv == null) {
                    throw AbstractC10760Rg.A03("Unregistered controller for id = ", i);
                }
                if (A02(this, null, i, j) == null) {
                    C0Mj c0Mj = (C0Mj) this.A04.get();
                    boolean zA04 = c0kv.A04();
                    if (!zA04) {
                        iA00 = c0kv.A02();
                        iA01 = -1;
                    } else if (c0Mj != null && (iA01 = c0kv.A01(c0Mj, j)) >= 0) {
                        iA00 = ProvidersRegistry.A00.A00(Arrays.asList(c0Mj.getTraceConfigProviders(iA01)));
                    }
                    if (iA00 != 0) {
                        if (c0Mj == null) {
                            throw AnonymousClass001.A0L("No config available");
                        }
                        do {
                            jAbs = Math.abs(((Random) A0B.get()).nextLong());
                        } while (jAbs <= 0);
                        String strA02 = C06N.A02(jAbs);
                        Log.w("Profilo/TraceControl", AbstractC10760Rg.A0t("START PROFILO_TRACEID: ", strA02, " ", j));
                        TraceConfigExtras traceConfigExtras = zA04 ? new TraceConfigExtras(c0Mj, iA01) : c0kv.A03();
                        Buffer[] bufferArrA08 = A08(c0Mj, this, traceConfigExtras);
                        return A06(this, new TraceContext(c0Mj, traceConfigExtras, bufferArrA08[0], A0A(strA02), c0kv, null, strA02, this.A02, bufferArrA08, i, iA00, i2, 0, iA01, jAbs, j), i2);
                    }
                }
            }
        }
        return false;
    }

    @NeverInline
    public boolean A0F(Object obj, int i, long j) {
        return A07(this, obj, i, 1, 0, j);
    }

    public static C055401p A00() {
        return A0C;
    }

    public static TraceContext A01(C055401p c055401p, long j) {
        if (c055401p.A03.get() != 0) {
            int i = 0;
            do {
                TraceContext traceContext = (TraceContext) c055401p.A05.get(i);
                if (traceContext != null && traceContext.A06 == j) {
                    return traceContext;
                }
                i++;
            } while (i < 4);
        }
        return null;
    }

    public static TraceContext A02(C055401p c055401p, Object obj, int i, long j) {
        Object obj2;
        if (c055401p.A03.get() != 0) {
            int i2 = 0;
            do {
                TraceContext traceContext = (TraceContext) c055401p.A05.get(i2);
                if (traceContext != null && (traceContext.A01 & i) != 0 && (obj2 = traceContext.A0C) != null) {
                    if (((C0KV) obj2).A05(traceContext.A0B, obj, traceContext.A05, j)) {
                        return traceContext;
                    }
                }
                i2++;
            } while (i2 < 4);
        }
        return null;
    }

    public static String A03(C055401p c055401p, int i) {
        if (c055401p.A03.get() != 0) {
            int i2 = 0;
            do {
                TraceContext traceContext = (TraceContext) c055401p.A05.get(i2);
                if (traceContext != null && (traceContext.A0C instanceof InterfaceC24760yY) && ((int) traceContext.A05) == i) {
                    return traceContext.A0D;
                }
                i2++;
            } while (i2 < 4);
        }
        return null;
    }

    public static void A04(C055401p c055401p) {
        C06Y c06y;
        HandlerThread handlerThread;
        if (c055401p.A00 == null) {
            InterfaceC09580Ln interfaceC09580Ln = c055401p.A06;
            synchronized (C06Y.class) {
                c06y = C06Y.A01;
                if (c06y == null) {
                    c06y = new C06Y();
                    C06Y.A01 = c06y;
                }
            }
            synchronized (c06y) {
                if (c06y.A00 == null) {
                    HandlerThread handlerThread2 = new HandlerThread("Prflo:TraceCtl");
                    AbstractC11190Tg.A00(handlerThread2);
                    c06y.A00 = handlerThread2;
                    handlerThread2.start();
                }
                handlerThread = c06y.A00;
            }
            c055401p.A00 = new C06Z(handlerThread.getLooper(), interfaceC09580Ln, c055401p.A07);
        }
    }

    public static boolean A06(C055401p c055401p, TraceContext traceContext, int i) {
        Buffer buffer;
        AtomicInteger atomicInteger;
        int i2;
        int i3;
        boolean z;
        C24880yk c24880yk;
        ArrayList arrayList;
        int length;
        int iA00;
        InterfaceC24820ye c24830yf;
        int length2;
        Buffer[] bufferArr = traceContext.A0F;
        if (bufferArr != null && bufferArr.length != 0 && (buffer = traceContext.A09) != null) {
            do {
                atomicInteger = c055401p.A03;
                i2 = atomicInteger.get();
                int i4 = i2 | ((i & 2) != 0 ? 8 : 7);
                i3 = (i4 ^ (-1)) & (i4 + 1) & ((1 << 4) - 1);
                if (i3 != 0) {
                }
            } while (!atomicInteger.compareAndSet(i2, i2 | i3));
            AtomicReferenceArray atomicReferenceArray = c055401p.A05;
            int i5 = -1;
            while (i3 != 0) {
                i5++;
                i3 >>= 1;
            }
            String[] strArrA1b = null;
            while (!atomicReferenceArray.compareAndSet(i5, null, traceContext)) {
                if (atomicReferenceArray.get(i5) != null) {
                    throw AnonymousClass001.A0T("ORDERING VIOLATION - ACQUIRED SLOT BUT SLOT NOT EMPTY");
                }
            }
            for (Buffer buffer2 : traceContext.A0F) {
                int i6 = traceContext.A02;
                long j = traceContext.A05;
                long j2 = traceContext.A06;
                C0Mj c0Mj = traceContext.A07;
                buffer2.updateHeader(i6, j, j2, c0Mj == null ? 0L : c0Mj.getID());
                buffer2.nativeSetCoinflip(traceContext.A08.A00("trace_config.coinflip_sample_rate", 0));
                String strA01 = traceContext.A08.A01("trace_config.id", "");
                if (strA01 == null) {
                    strA01 = "";
                }
                buffer2.nativeUpdateTraceConfigId(strA01);
            }
            int iA002 = (traceContext.A03 & 3) != 0 ? Integer.MAX_VALUE : traceContext.A08.A00("trace_config.trace_timeout_ms", HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
            synchronized (c055401p) {
                A04(c055401p);
                if (A01(c055401p, traceContext.A06) != null) {
                    C06Z c06z = c055401p.A00;
                    synchronized (c06z) {
                        C064206a c064206a = c06z.A00;
                        synchronized (c064206a) {
                            try {
                                C064306b c064306b = new C064306b();
                                try {
                                    int[] iArrA03 = traceContext.A08.A03("trace_config.duration_condition");
                                    if (iArrA03 == null || (length2 = iArrA03.length) <= 0) {
                                        c24880yk = null;
                                    } else {
                                        c24880yk = new C24880yk();
                                        c24880yk.A00 = -1L;
                                        if (length2 % 2 != 0) {
                                            throw AnonymousClass001.A0L("Int conditions should come in pairs");
                                        }
                                        int i7 = length2 / 2;
                                        int[] iArr = new int[i7];
                                        c24880yk.A01 = iArr;
                                        int[] iArr2 = new int[i7];
                                        c24880yk.A02 = iArr2;
                                        int i8 = 0;
                                        for (int i9 = 0; i9 < i7; i9++) {
                                            int i10 = i8 + 1;
                                            iArr[i9] = iArrA03[i8];
                                            i8 = i10 + 1;
                                            int i11 = iArrA03[i10];
                                            iArr2[i9] = i11;
                                            if (iArr[i9] < 0 || i11 < 0) {
                                                throw AnonymousClass001.A0L("Int conditions should be > 0");
                                            }
                                        }
                                    }
                                    c064306b.A01 = c24880yk;
                                    TraceConfigExtras traceConfigExtras = traceContext.A08;
                                    C0Mj c0Mj2 = traceConfigExtras.A01;
                                    if (c0Mj2 != null) {
                                        strArrA1b = c0Mj2.optTraceConfigParamStringList(traceConfigExtras.A00, "trace_config.string_list_condition");
                                    } else {
                                        TreeMap treeMap = traceConfigExtras.A05;
                                        if (treeMap != null && (arrayList = (ArrayList) treeMap.get("trace_config.string_list_condition")) != null) {
                                            strArrA1b = AnonymousClass001.A1b(arrayList);
                                        }
                                    }
                                    C24850yh c24850yh = null;
                                    if (strArrA1b != null && (length = strArrA1b.length) > 0 && strArrA1b[0].equals("annotation") && (iA00 = traceContext.A08.A00("trace_config.fallback_sampling_rate_for_string_list_condition", 0)) != 1) {
                                        c24850yh = new C24850yh();
                                        if (length < 3) {
                                            throw AnonymousClass001.A0L("Annotation conditions should have at least 3 elements");
                                        }
                                        if (iA00 < 0) {
                                            throw AbstractC10760Rg.A03("Fallback sampling rate < 0: ", iA00);
                                        }
                                        String str = strArrA1b[1];
                                        if (str.equals("any")) {
                                            c24830yf = new C24840yg();
                                        } else {
                                            if (!str.equals("all")) {
                                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("'", str, "' is not a valid operation"));
                                            }
                                            c24830yf = new C24830yf();
                                        }
                                        c24850yh.A01 = c24830yf;
                                        int i12 = length - 2;
                                        String[] strArr = new String[i12];
                                        c24850yh.A03 = strArr;
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            strArr[i13] = strArrA1b[i13 + 2];
                                        }
                                        c24850yh.A02 = AnonymousClass001.A0x();
                                        c24850yh.A00 = iA00;
                                    }
                                    c064306b.A00 = c24850yh;
                                } catch (IllegalArgumentException unused) {
                                    c064306b.A02 = true;
                                }
                                if (c064306b.A01 != null || c064306b.A00 != null) {
                                    c064306b.A03 = true;
                                }
                                if (c064306b.A02) {
                                    z = false;
                                } else {
                                    if (c064306b.A03) {
                                        c064206a.A00.put(traceContext.A06, c064306b);
                                    }
                                    try {
                                        C064406d c064406d = new C064406d(new NativeTraceWriterCallbacks() { // from class: X.06c
                                            public final /* synthetic */ TraceContext A01;

                                            public C06c(TraceContext traceContext2) {
                                                traceContext = traceContext2;
                                            }

                                            @Override // com.facebook.profilo.writer.NativeTraceWriterCallbacks
                                            public void onTraceWriteAbort(long j3, int i14) {
                                                c06z.A02.Cat(traceContext, i14);
                                            }

                                            @Override // com.facebook.profilo.writer.NativeTraceWriterCallbacks
                                            public void onTraceWriteEnd(long j3) {
                                                c06z.A02.Cau(traceContext);
                                            }

                                            @Override // com.facebook.profilo.writer.NativeTraceWriterCallbacks
                                            public void onTraceWriteException(long j3, Throwable th) {
                                                c06z.A02.Cav(traceContext, th);
                                            }

                                            @Override // com.facebook.profilo.writer.NativeTraceWriterCallbacks
                                            public void onTraceWriteStart(long j3, int i14) {
                                                c06z.A02.Caw(traceContext);
                                            }
                                        }, traceContext2.A0A.getCanonicalPath(), traceContext2.A0E, traceContext2.A0F, traceContext2.A06);
                                        traceContext2.A0G = c064406d;
                                        if ((traceContext2.A03 & 2) == 0) {
                                            NativeTraceWriter nativeTraceWriter = c064406d.A01;
                                            long j3 = traceContext2.A06;
                                            int iA003 = traceContext2.A08.A00("system_config.trace_writer_buffer_size_kb", -1);
                                            if (iA003 == -1) {
                                                iA003 = traceContext2.A08.A00("trace_config.trace_writer_buffer_size_kb", 512);
                                            }
                                            BufferLogger.writeAndWakeupTraceWriter(nativeTraceWriter, buffer, j3, 39, iA003, traceContext2.A03, traceContext2.A06);
                                        }
                                        c06z.A03.add(Long.valueOf(traceContext2.A06));
                                        InterfaceC09580Ln interfaceC09580Ln = c06z.A01;
                                        if (interfaceC09580Ln != null) {
                                            interfaceC09580Ln.Caq(traceContext2);
                                        }
                                        c06z.sendMessage(c06z.obtainMessage(1, traceContext2));
                                        c06z.sendMessageDelayed(c06z.obtainMessage(0, traceContext2), iA002);
                                        z = true;
                                    } catch (IOException e) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("Could not get canonical path of trace directory ");
                                        throw new IllegalArgumentException(AnonymousClass001.A0b(traceContext2.A0A, sbA0k), e);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } else {
                    z = true;
                }
            }
            if (!z) {
                Log.e("Profilo/TraceControl", AbstractC10760Rg.A0t("Failed to start trace ", traceContext2.A0D, " due to malformed config for context ", traceContext2.A05));
            }
            return z;
        }
        Log.e("Profilo/TraceControl", AbstractC10760Rg.A0k("No buffer was allocated for trace ", traceContext2.A0D, ", failing startTrace"));
        return false;
    }

    public static boolean A07(C055401p c055401p, Object obj, int i, int i2, int i3, long j) {
        TraceContext traceContextA02 = A02(c055401p, obj, i, j);
        if (traceContextA02 == null) {
            return false;
        }
        A05(c055401p, traceContextA02);
        AbstractC10760Rg.A1F("STOP PROFILO_TRACEID: ", C06N.A02(traceContextA02.A06), "Profilo/TraceControl");
        synchronized (c055401p) {
            A04(c055401p);
            if (i2 != 0) {
                BufferLogger.writeStandardEntry(traceContextA02.A09, 6, 61, 0L, 0, 0, 0, traceContextA02.A06);
                c055401p.A00.A02(traceContextA02);
            } else {
                BufferLogger.writeStandardEntry(traceContextA02.A09, 6, 37, 0L, 0, 0, 0, traceContextA02.A06);
                c055401p.A00.A01(new TraceContext(traceContextA02, i3));
            }
        }
        return true;
    }

    public static Buffer[] A08(C0Mj c0Mj, C055401p c055401p, TraceConfigExtras traceConfigExtras) {
        int iA00 = traceConfigExtras.A00("trace_config.buffers", 1);
        int iOptSystemConfigParamInt = c0Mj.optSystemConfigParamInt("system_config.buffer_size", 5000);
        int i = 0;
        boolean zA02 = traceConfigExtras.A02("trace_config.mmap_buffer", false);
        int[] iArrA03 = traceConfigExtras.A03("trace_config.buffer_sizes");
        Buffer[] bufferArr = new Buffer[iA00];
        while (i < iA00) {
            bufferArr[i] = c055401p.A08.allocateBuffer((iArrA03 == null || i >= iArrA03.length) ? iOptSystemConfigParamInt : iArrA03[i], zA02);
            i++;
        }
        return bufferArr;
    }

    public File A0A(String str) {
        return new File(this.A09, str.replace("+", "_p_").replace("/", "_s_"));
    }

    public List A0B() {
        if (this.A03.get() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(4);
        int i = 0;
        do {
            TraceContext traceContext = (TraceContext) this.A05.get(i);
            if (traceContext != null) {
                arrayList.add(new TraceContext(traceContext));
            }
            i++;
        } while (i < 4);
        return arrayList;
    }

    public String[] A0G() {
        if (this.A03.get() != 0) {
            String[] strArr = new String[4];
            int i = 0;
            int i2 = 0;
            do {
                TraceContext traceContext = (TraceContext) this.A05.get(i);
                if (traceContext != null) {
                    strArr[i2] = traceContext.A0D;
                    i2++;
                }
                i++;
            } while (i < 4);
            if (i2 != 0) {
                return (String[]) Arrays.copyOf(strArr, i2);
            }
        }
        return null;
    }

    @NeverInline
    public void A0D(long j, int i) {
        TraceContext traceContextA01 = A01(this, j);
        if (traceContextA01 == null || traceContextA01.A06 != j) {
            return;
        }
        A05(this, traceContextA01);
        synchronized (this) {
            A04(this);
            this.A00.A01(new TraceContext(traceContextA01, i));
        }
    }
}
