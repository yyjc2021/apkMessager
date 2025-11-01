package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.writer.NativeTraceWriter;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Random;

/* renamed from: X.06Z */
/* loaded from: classes.dex */
public final class C06Z extends Handler {
    public final C064206a A00;
    public final InterfaceC09580Ln A01;
    public final C0NV A02;
    public final HashSet A03;
    public final Random A04;

    @NeverInline
    public synchronized void A01(TraceContext traceContext) {
        HashSet hashSet = this.A03;
        if (hashSet.contains(Long.valueOf(traceContext.A06))) {
            sendMessage(obtainMessage(3, traceContext));
            hashSet.remove(Long.valueOf(traceContext.A06));
        }
    }

    @NeverInline
    public synchronized void A02(TraceContext traceContext) {
        HashSet hashSet = this.A03;
        if (hashSet.contains(Long.valueOf(traceContext.A06))) {
            sendMessage(obtainMessage(2, traceContext));
            hashSet.remove(Long.valueOf(traceContext.A06));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        C24850yh c24850yh;
        C24880yk c24880yk;
        C24880yk c24880yk2;
        int i;
        InterfaceC09580Ln interfaceC09580Ln;
        AbstractC24870yj[] abstractC24870yjArr;
        AbstractC24870yj[] abstractC24870yjArr2;
        int i2 = message.what;
        if (i2 == 7) {
            C08690Gm c08690Gm = (C08690Gm) message.obj;
            TraceContext traceContext = c08690Gm.A00;
            String str = c08690Gm.A01;
            C064206a c064206a = this.A00;
            long j = traceContext.A06;
            synchronized (c064206a) {
                C064306b c064306b = (C064306b) c064206a.A00.get(j);
                if (c064306b != null && (c24850yh = c064306b.A00) != null) {
                    HashSet hashSet = c24850yh.A02;
                    synchronized (hashSet) {
                        hashSet.add(str);
                    }
                }
            }
            return;
        }
        TraceContext traceContext2 = (TraceContext) message.obj;
        switch (i2) {
            case 0:
                AnonymousClass066.A00(traceContext2);
                long j2 = traceContext2.A06;
                C055401p c055401p = C055401p.A0C;
                if (c055401p == null) {
                    throw AnonymousClass001.A0P("TraceControl not initialized");
                }
                TraceContext traceContextA01 = C055401p.A01(c055401p, j2);
                if (traceContextA01 != null) {
                    BufferLogger.writeStandardEntry(traceContextA01.A09, 6, 41, 0L, 0, 0, 0, traceContextA01.A06);
                    c055401p.A0D(j2, 4);
                    return;
                }
                return;
            case 1:
                if ((traceContext2.A03 & 2) == 0) {
                    if (traceContext2.A0G == null) {
                        throw AnonymousClass001.A0P("Worker thread not initialized");
                    }
                    traceContext2.A0G.start();
                    A00(traceContext2);
                }
                InterfaceC09580Ln interfaceC09580Ln2 = this.A01;
                if (interfaceC09580Ln2 != null) {
                    interfaceC09580Ln2.Cap(traceContext2);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    removeMessages(0, traceContext2);
                    if ((traceContext2.A03 & 2) != 0) {
                        if (traceContext2.A0G == null) {
                            throw AnonymousClass001.A0P("Trace stopped but never started");
                        }
                        traceContext2.A0G.start();
                        A00(traceContext2);
                        NativeTraceWriter nativeTraceWriter = traceContext2.A0G.A01;
                        Buffer buffer = traceContext2.A09;
                        long j3 = traceContext2.A06;
                        BufferLogger.writeAndWakeupTraceWriter(nativeTraceWriter, buffer, j3, 40, 0, traceContext2.A03, j3);
                    }
                    int iA00 = traceContext2.A08.A00("trace_config.post_trace_extension_ms", 0);
                    sendMessageDelayed(obtainMessage(4, traceContext2), iA00);
                    if (iA00 > 0 && (interfaceC09580Ln = this.A01) != null) {
                        C01l c01l = (C01l) interfaceC09580Ln;
                        synchronized (c01l) {
                            try {
                                abstractC24870yjArr = c01l.A05;
                                abstractC24870yjArr2 = c01l.A06;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        int length = abstractC24870yjArr.length;
                        for (int i3 = 0; i3 < length; i3++) {
                        }
                        for (int i4 = 0; i4 < abstractC24870yjArr2.length; i4++) {
                        }
                    }
                }
                return;
            case 3:
                synchronized (this) {
                    removeMessages(0, traceContext2);
                }
                InterfaceC09580Ln interfaceC09580Ln3 = this.A01;
                if (interfaceC09580Ln3 != null) {
                    interfaceC09580Ln3.onTraceAbort(traceContext2);
                    return;
                }
                return;
            case 4:
                InterfaceC09580Ln interfaceC09580Ln4 = this.A01;
                if (interfaceC09580Ln4 != null) {
                    interfaceC09580Ln4.onTraceStop(traceContext2);
                }
                BufferLogger.writeStandardEntry(traceContext2.A09, 6, 38, 0L, 0, 0, 0, traceContext2.A06);
                return;
            case 5:
                long j4 = message.arg1;
                C064206a c064206a2 = this.A00;
                long j5 = traceContext2.A06;
                synchronized (c064206a2) {
                    C064306b c064306b2 = (C064306b) c064206a2.A00.get(j5);
                    if (c064306b2 != null && (c24880yk = c064306b2.A01) != null && j4 > c24880yk.A00) {
                        c24880yk.A00 = j4;
                    }
                }
                return;
            case 6:
                C064206a c064206a3 = this.A00;
                long j6 = traceContext2.A06;
                synchronized (c064206a3) {
                    LongSparseArray longSparseArray = c064206a3.A00;
                    C064306b c064306b3 = (C064306b) longSparseArray.get(j6);
                    if (c064306b3 != null) {
                        C24850yh c24850yh2 = c064306b3.A00;
                        if (c24850yh2 != null) {
                            HashSet hashSet2 = c24850yh2.A02;
                            synchronized (hashSet2) {
                                if (!c24850yh2.A01.ASA(hashSet2, c24850yh2.A03)) {
                                    i = c24850yh2.A00;
                                    if (i != 1) {
                                        if (i == 0) {
                                            BufferLogger.writeStandardEntry(traceContext2.A09, 6, 37, 0L, 0, 0, 0, traceContext2.A06);
                                            A01(new TraceContext(traceContext2, 6));
                                        }
                                    }
                                }
                            }
                            c24880yk2 = c064306b3.A01;
                            if (c24880yk2 == null) {
                                int i5 = -1;
                                int i6 = 0;
                                i = 0;
                                while (true) {
                                    int[] iArr = c24880yk2.A01;
                                    if (i6 < iArr.length) {
                                        long j7 = c24880yk2.A00;
                                        int i7 = iArr[i6];
                                        if (j7 > i7 && i7 > i5) {
                                            i = c24880yk2.A02[i6];
                                            i5 = i7;
                                        }
                                        i6++;
                                    }
                                }
                            } else {
                                i = 1;
                            }
                            if (i == 0) {
                            }
                        } else {
                            c24880yk2 = c064306b3.A01;
                            if (c24880yk2 == null) {
                            }
                            if (i == 0) {
                            }
                        }
                        synchronized (c064206a3) {
                            longSparseArray.delete(traceContext2.A06);
                        }
                        return;
                    }
                    i = 1;
                }
                if (this.A04.nextInt(i) == 0) {
                    Buffer buffer2 = traceContext2.A09;
                    BufferLogger.writeStandardEntry(buffer2, 6, 99, 0L, 0, 0, 0, i);
                    BufferLogger.writeStandardEntry(buffer2, 6, 61, 0L, 0, 0, 0, traceContext2.A06);
                    A02(traceContext2);
                }
                synchronized (c064206a3) {
                }
                break;
            default:
                return;
        }
    }

    @NeverInline
    public static void A00(TraceContext traceContext) {
        BufferLogger.writeStandardEntry(traceContext.A09, 6, 98, 0L, 0, traceContext.A08.A00("trace_config.logger_priority", 5), 0, traceContext.A06);
    }

    public C06Z(Looper looper, InterfaceC09580Ln interfaceC09580Ln, C0NV c0nv) {
        super(looper);
        this.A01 = interfaceC09580Ln;
        this.A02 = c0nv;
        this.A03 = new HashSet();
        this.A00 = new C064206a();
        this.A04 = new Random();
    }
}
