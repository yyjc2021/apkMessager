package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Environment;
import android.os.Handler;
import android.os.StatFs;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8EC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8EC {
    public static final InterfaceC55800Rpu A0O = new C191468zq(1);
    public InterfaceC55800Rpu A00;
    public C52667PrK A01;
    public C207149sB A02;
    public C209449xa A03;
    public HashMap A04;
    public boolean A06;
    public MediaFormat A07;
    public final Handler A08;
    public final InterfaceC22331Ajs A09;
    public final InterfaceC22229Ai7 A0A;
    public volatile int A0C;
    public volatile int A0D;
    public volatile int A0E;
    public volatile long A0F;
    public volatile long A0G;
    public volatile long A0H;
    public volatile long A0I;
    public volatile boolean A0J;
    public volatile boolean A0K;
    public volatile boolean A0L;
    public volatile boolean A0M;
    public volatile int[] A0N = new int[1];
    public final Runnable A0B = new Runnable() { // from class: X.8ED
        public static final String __redex_internal_original_name = "AvRecordingTrackMuxer$1";

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            int length = "checkIfAnySamplesReceived".length();
            if (length != 0) {
                AbstractC53794QbQ.A01("checkIfAnySamplesReceived");
            }
            try {
                C8EC c8ec = this.A00;
                C207149sB c207149sB = c8ec.A02;
                if (c8ec.A0M && c8ec.A05.compareAndSet(false, true)) {
                    c8ec.A0M = false;
                    if (c207149sB != null) {
                        C9TU c9tu = new C9TU("Timeout while waiting for first samples for muxing", null, 21003);
                        c9tu.A04("muxer_first_samples_written", AbstractC10760Rg.A1A("v", "_a", c8ec.A0L, c8ec.A0K));
                        c9tu.A04("muxer_has_started", String.valueOf(true));
                        c8ec.A08.post(new AU7(c9tu, c207149sB, c8ec));
                    }
                }
                if (length != 0) {
                    AbstractC53794QbQ.A00();
                }
            } catch (Throwable th) {
                if (length != 0) {
                    try {
                        AbstractC53794QbQ.A00();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    };
    public AtomicBoolean A05 = new AtomicBoolean(false);

    public C8EC(Handler handler, InterfaceC22331Ajs interfaceC22331Ajs, InterfaceC22229Ai7 interfaceC22229Ai7) {
        this.A08 = handler;
        this.A0A = interfaceC22229Ai7;
        this.A09 = interfaceC22331Ajs;
    }

    public static void A00(InterfaceC55800Rpu interfaceC55800Rpu, C8EC c8ec, Exception exc, String str, int i) {
        C9TU c9tu = new C9TU(str, exc, i);
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
        long availableBlocksLong2 = statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong();
        c9tu.A04("internal_free_space", String.valueOf(availableBlocksLong));
        c9tu.A04("external_free_space", String.valueOf(availableBlocksLong2));
        c9tu.A04("muxer_first_samples_written", AbstractC10760Rg.A1A("v", "_a", c8ec.A0L, c8ec.A0K));
        c9tu.A04("muxer_has_started", String.valueOf(c8ec.A0M));
        if (interfaceC55800Rpu != null) {
            c8ec.A08.post(new AU8(interfaceC55800Rpu, c9tu, c8ec));
        }
    }

    private void A01(InterfaceC55800Rpu interfaceC55800Rpu, Exception exc, String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3) {
        C9TU c9tu = new C9TU(str, exc, i);
        c9tu.mErrorSeverity = str2;
        c9tu.A04("muxer_first_samples_written", AbstractC10760Rg.A1A("v", "_a", z2, z3));
        c9tu.A04("muxer_has_started", String.valueOf(z));
        c9tu.A04("muxer_detailed_error_code", String.valueOf(i2));
        AbstractC53611QSv.A00(this.A08, c9tu, interfaceC55800Rpu);
    }

    public void A02() {
        C209449xa c209449xa;
        if (this.A06 || (c209449xa = this.A03) == null) {
            return;
        }
        A1H a1h = c209449xa.A06;
        if (!a1h.A08) {
            a1h.A04.ARa();
            a1h.A08 = true;
        }
        this.A06 = true;
    }

    public void A03() {
        this.A0C = 0;
        this.A0E = 0;
        this.A0D = 0;
        this.A0F = 0L;
        this.A0G = 0L;
        this.A0H = 0L;
        this.A0I = 0L;
        this.A0M = true;
        this.A08.postDelayed(this.A0B, this.A09.Agb(1007));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01aa A[Catch: all -> 0x01df, TryCatch #3 {all -> 0x01df, blocks: (B:5:0x000e, B:7:0x0014, B:9:0x0018, B:11:0x001e, B:13:0x002a, B:14:0x002f, B:16:0x003d, B:18:0x0043, B:19:0x004a, B:20:0x004b, B:22:0x0053, B:24:0x0057, B:26:0x005d, B:28:0x006c, B:29:0x007d, B:30:0x0081, B:32:0x0087, B:33:0x008b, B:98:0x0197, B:100:0x019d, B:102:0x01aa, B:104:0x01ae, B:107:0x01bd, B:109:0x01c5, B:34:0x0093, B:36:0x009c, B:37:0x00a3, B:38:0x00a8, B:40:0x00b8, B:42:0x00bc, B:44:0x00c9, B:46:0x00cd, B:48:0x00d5, B:49:0x00da, B:53:0x00ea, B:55:0x00ee, B:57:0x00f4, B:59:0x00fa, B:61:0x00fe, B:63:0x0104, B:64:0x011c, B:78:0x0153, B:80:0x0157, B:82:0x015b, B:84:0x0161, B:86:0x0165, B:88:0x016b, B:89:0x0171, B:91:0x0177, B:92:0x017b, B:93:0x0182, B:67:0x0124, B:69:0x012e, B:70:0x0131, B:76:0x013f, B:77:0x0141, B:97:0x0192, B:96:0x018a), top: B:128:0x000e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0153 A[Catch: IOException | InterruptedException -> 0x0188, all -> 0x01df, TryCatch #2 {IOException | InterruptedException -> 0x0188, blocks: (B:38:0x00a8, B:40:0x00b8, B:42:0x00bc, B:44:0x00c9, B:46:0x00cd, B:48:0x00d5, B:49:0x00da, B:53:0x00ea, B:55:0x00ee, B:57:0x00f4, B:59:0x00fa, B:61:0x00fe, B:63:0x0104, B:64:0x011c, B:78:0x0153, B:80:0x0157, B:82:0x015b, B:84:0x0161, B:86:0x0165, B:88:0x016b, B:89:0x0171, B:91:0x0177, B:92:0x017b, B:93:0x0182, B:67:0x0124, B:69:0x012e, B:70:0x0131, B:76:0x013f, B:77:0x0141), top: B:127:0x00a8, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(MediaCodec.BufferInfo bufferInfo, C8EM c8em, ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C52667PrK c52667PrK;
        String str = null;
        int length = "writeSampleData".length();
        if (length != 0) {
            AbstractC53794QbQ.A01("writeSampleData");
        }
        try {
            if (this.A0M && !this.A06) {
                InterfaceC55800Rpu interfaceC55800Rpu = this.A00;
                if (this.A03 == null) {
                    A00(interfaceC55800Rpu, this, null, "mMuxerWrapperManager is null", 21000);
                } else if (c8em.ordinal() != 1) {
                    str = "VIDEO";
                    AbstractC53794QbQ.A01("VIDEO");
                    try {
                        Integer num = (Integer) EnumC198159Xu.A00.mFailureCounters.get(C9YJ.SAMPLE_VIDEO_DATA_WRITE);
                        if (num != null && num.intValue() > 0) {
                            throw new IOException("Video Recording: forcing exception during muxer write");
                        }
                        if (this.A03.A01(bufferInfo, byteBuffer)) {
                            if (!this.A0L && (bufferInfo.flags & 2) == 0) {
                                this.A0L = true;
                                HashMap map = this.A04;
                                Preconditions.checkNotNull(map);
                                C8EM c8em2 = C8EM.VIDEO;
                                if (map.get(c8em2) != null) {
                                    HashMap map2 = this.A04;
                                    Preconditions.checkNotNull(map2);
                                    this.A07 = ((InterfaceC22012AeA) map2.get(c8em2)).B3m();
                                }
                                this.A0G = bufferInfo.presentationTimeUs;
                            }
                            if ((bufferInfo.flags & 2) == 0) {
                                this.A0I = bufferInfo.presentationTimeUs;
                            }
                            this.A0E++;
                        } else {
                            this.A0D++;
                        }
                    } catch (IOException | IllegalStateException | InterruptedException e) {
                        A00(interfaceC55800Rpu, this, e, "Error while writing sample video data", 21004);
                    }
                } else {
                    str = "AUDIO";
                    AbstractC53794QbQ.A01("AUDIO");
                    try {
                        c52667PrK = this.A01;
                        Preconditions.checkNotNull(c52667PrK);
                    } catch (IOException | InterruptedException e2) {
                        A00(interfaceC55800Rpu, this, e2, "Error while writing sample audio data", 21004);
                    }
                    if (c52667PrK.A00 == Long.MAX_VALUE || !this.A0K || bufferInfo.presentationTimeUs - this.A0F <= this.A01.A00) {
                        C209449xa c209449xa = this.A03;
                        long j = bufferInfo.presentationTimeUs;
                        if (j >= c209449xa.A02 && j >= 0) {
                            if (!c209449xa.A04 || (bufferInfo.flags & 2) == 0) {
                                c209449xa.A02 = j;
                                long j2 = c209449xa.A00;
                                if (j2 == -1) {
                                    c209449xa.A00 = j;
                                    j2 = j;
                                }
                                if (!c209449xa.A05) {
                                    long j3 = -1;
                                    if (j != -1 && j2 != -1) {
                                        j3 = j - j2;
                                    }
                                    bufferInfo.set(bufferInfo.offset, bufferInfo.size, j3, bufferInfo.flags);
                                }
                            }
                            A1H a1h = c209449xa.A06;
                            if (!a1h.A08) {
                                if (!a1h.A0A) {
                                    a1h.A09 = true;
                                    CountDownLatch countDownLatch = a1h.A07;
                                    if (countDownLatch != null) {
                                        countDownLatch.countDown();
                                        a1h.A03.A8h("muxer_sync_barrier_timed_out", String.valueOf(!countDownLatch.await(2L, TimeUnit.SECONDS)));
                                    }
                                    A1H.A00(a1h);
                                    if (a1h.A0A) {
                                        C52667PrK c52667PrK2 = a1h.A02;
                                        if (c52667PrK2 == null || !c52667PrK2.A04 || (bufferInfo.flags & 2) == 0) {
                                            a1h.A04.DMD(bufferInfo, byteBuffer);
                                        }
                                        if (!this.A0K && (bufferInfo.flags & 2) == 0) {
                                            this.A0K = true;
                                            this.A0F = bufferInfo.presentationTimeUs;
                                        }
                                        if ((bufferInfo.flags & 2) == 0) {
                                            this.A0H = bufferInfo.presentationTimeUs;
                                        }
                                        this.A0C++;
                                    }
                                }
                            }
                        }
                    } else {
                        if (!this.A0J) {
                            this.A0J = true;
                            InterfaceC55800Rpu interfaceC55800Rpu2 = this.A01.A01;
                            if (interfaceC55800Rpu2 != null) {
                                A05(interfaceC55800Rpu2);
                            }
                        }
                        AbstractC53794QbQ.A00();
                    }
                }
                C207149sB c207149sB = this.A02;
                if (!this.A0K) {
                    HashMap map3 = this.A04;
                    Preconditions.checkNotNull(map3);
                    if (!map3.containsKey(C8EM.AUDIO)) {
                        if (!this.A0L) {
                            HashMap map4 = this.A04;
                            Preconditions.checkNotNull(map4);
                            if (!map4.containsKey(C8EM.VIDEO)) {
                                if (c207149sB != null && this.A05.compareAndSet(false, true)) {
                                    Handler handler = this.A08;
                                    handler.removeCallbacks(this.A0B);
                                    handler.post(new RunnableC21577ASb(c207149sB, this));
                                }
                            }
                        }
                    }
                    if (str != null) {
                        AbstractC53794QbQ.A00();
                    }
                }
            }
            if (length != 0) {
                AbstractC53794QbQ.A00();
            }
        } catch (Throwable th) {
            if (str != null) {
                try {
                    AbstractC53794QbQ.A00();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            if (length != 0) {
                AbstractC53794QbQ.A00();
                throw th;
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [X.Rpu] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r25v0, types: [X.8EC, java.lang.Object] */
    public void A05(InterfaceC55800Rpu interfaceC55800Rpu) {
        int iA00;
        this.A0N[0] = 0;
        HashMap mapA0w = AnonymousClass001.A0w();
        MediaFormat mediaFormat = this.A07;
        if (mediaFormat != null) {
            AbstractC93744aC.A1M(mediaFormat, AbstractC50862Ofx.A00(278), mapA0w);
        }
        InterfaceC22229Ai7 interfaceC22229Ai7 = this.A0A;
        InterfaceC55800Rpu interfaceC55800Rpu2 = "stop_recording_muxer_started";
        interfaceC22229Ai7.Bgm(null, "stop_recording_muxer_started", "AvRecordingTrackMuxer", "", null, mapA0w, AbstractC165607oQ.A06(this));
        Handler handler = this.A08;
        handler.removeCallbacks(this.A0B);
        boolean z = this.A0M;
        boolean z2 = this.A0L;
        boolean z3 = this.A0K;
        this.A0M = false;
        try {
            interfaceC55800Rpu2 = interfaceC55800Rpu;
            C209449xa c209449xa = this.A03;
            if (c209449xa != null) {
                iA00 = c209449xa.A00(this.A0N);
                this.A0N[0] = 4;
            } else {
                iA00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            }
            if (iA00 != 0 && z) {
                A01(interfaceC55800Rpu2, null, "Muxer output is empty", "low", 21001, iA00, z, z2, z3);
                return;
            }
            interfaceC22229Ai7.Bgm(null, "stop_recording_muxer_finished", "AvRecordingTrackMuxer", "", null, null, AbstractC165607oQ.A06(this));
            this.A0N[0] = 5;
            AbstractC53611QSv.A01(interfaceC55800Rpu2, handler);
        } catch (Exception e) {
            C209449xa c209449xa2 = this.A03;
            long j = c209449xa2.A02;
            long j2 = -1;
            if (j != -1) {
                long j3 = c209449xa2.A00;
                if (j3 != -1) {
                    j2 = j - j3;
                }
            }
            long j4 = c209449xa2.A03;
            long j5 = -1;
            if (j4 != -1) {
                long j6 = c209449xa2.A01;
                if (j6 != -1) {
                    j5 = j4 - j6;
                }
            }
            if ((j2 <= -1 || j2 >= 10000) && (j5 <= -1 || j5 >= 10000)) {
                A01(interfaceC55800Rpu2, e, "Error while stopping", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, 21005, 0, z, z2, z3);
            } else {
                A01(interfaceC55800Rpu2, e, "Muxer output is empty - not enough data written", "low", 21001, 0, z, z2, z3);
            }
        } finally {
            this.A03 = null;
            this.A00 = null;
            this.A02 = null;
        }
    }
}
