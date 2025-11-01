package p000X;

import android.media.MediaCodec;
import android.os.Handler;

/* loaded from: classes10.dex */
public final class RT0 implements Runnable {
    public static final String __redex_internal_original_name = "AudioEncoderImpl$3";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C54343R1q A01;
    public final /* synthetic */ InterfaceC22086AfT A02;

    public RT0(Handler handler, C54343R1q c54343R1q, InterfaceC22086AfT interfaceC22086AfT) {
        this.A01 = c54343R1q;
        this.A02 = interfaceC22086AfT;
        this.A00 = handler;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0066 A[Catch: Exception -> 0x0093, all -> 0x00a7, TryCatch #1 {Exception -> 0x0093, blocks: (B:42:0x0018, B:44:0x001c, B:46:0x0022, B:48:0x0031, B:50:0x004e, B:55:0x0057, B:56:0x005c, B:57:0x0062, B:59:0x0066, B:61:0x006a, B:67:0x007f, B:64:0x0075, B:49:0x0048), top: B:77:0x0018, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0075 A[Catch: Exception -> 0x0093, all -> 0x00a7, TryCatch #1 {Exception -> 0x0093, blocks: (B:42:0x0018, B:44:0x001c, B:46:0x0022, B:48:0x0031, B:50:0x004e, B:55:0x0057, B:56:0x005c, B:57:0x0062, B:59:0x0066, B:61:0x006a, B:67:0x007f, B:64:0x0075, B:49:0x0048), top: B:77:0x0018, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007f A[Catch: Exception -> 0x0093, all -> 0x00a7, TRY_LEAVE, TryCatch #1 {Exception -> 0x0093, blocks: (B:42:0x0018, B:44:0x001c, B:46:0x0022, B:48:0x0031, B:50:0x004e, B:55:0x0057, B:56:0x005c, B:57:0x0062, B:59:0x0066, B:61:0x006a, B:67:0x007f, B:64:0x0075, B:49:0x0048), top: B:77:0x0018, outer: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Exception excA00;
        boolean z;
        C54343R1q c54343R1q = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A02;
        Handler handler = this.A00;
        C8EJ c8ej = c54343R1q.A04;
        c8ej.A01("sAEi");
        boolean zBXU = c54343R1q.A07.BXU(116);
        try {
            try {
                if (c54343R1q.A01 != null) {
                    Integer num = c54343R1q.A0B;
                    Integer num2 = C0RG.A0C;
                    if (num == num2) {
                        c8ej.A01("sAEdq");
                        int iDequeueInputBuffer = c54343R1q.A01.dequeueInputBuffer(-1L);
                        if (iDequeueInputBuffer >= 0) {
                            c8ej.A01("sAEq");
                            c54343R1q.A01.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            c8ej.A01("sAEpT");
                            z = true;
                        } else {
                            c8ej.A01("sAEpF");
                            z = false;
                        }
                        C54343R1q.A00(c54343R1q, z);
                        if (!zBXU) {
                            c54343R1q.A01.stop();
                            c54343R1q.A01.release();
                        }
                        if (c54343R1q.A0B != num2) {
                            MediaCodec mediaCodec = c54343R1q.A01;
                            if (mediaCodec != null) {
                                excA00 = QTC.A01(mediaCodec);
                                Exception excA002 = QTC.A00(mediaCodec);
                                if (excA00 == null) {
                                    excA00 = excA002;
                                }
                            }
                        } else {
                            excA00 = QTC.A00(c54343R1q.A01);
                        }
                        if (excA00 != null) {
                            throw excA00;
                        }
                    } else {
                        if (!zBXU) {
                            c54343R1q.A01.release();
                        }
                        if (c54343R1q.A0B != num2) {
                        }
                        if (excA00 != null) {
                        }
                    }
                }
                c54343R1q.A0B = C0RG.A00;
                c54343R1q.A01 = null;
                c54343R1q.A00 = null;
                c54343R1q.A02 = null;
                c8ej.A01("sAEs");
                QSe.A00(handler, interfaceC22086AfT);
            } catch (Exception e) {
                c8ej.A01("sAEe");
                QSe.A01(handler, interfaceC22086AfT, e);
                c54343R1q.A0B = C0RG.A00;
                c54343R1q.A01 = null;
                c54343R1q.A00 = null;
                c54343R1q.A02 = null;
            }
        } catch (Throwable th) {
            c54343R1q.A0B = C0RG.A00;
            c54343R1q.A01 = null;
            c54343R1q.A00 = null;
            c54343R1q.A02 = null;
            throw th;
        }
    }
}
