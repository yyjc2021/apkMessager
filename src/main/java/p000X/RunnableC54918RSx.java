package p000X;

import android.media.MediaCodec;
import android.os.Handler;

/* renamed from: X.RSx */
/* loaded from: classes10.dex */
public final class RunnableC54918RSx implements Runnable {
    public static final String __redex_internal_original_name = "AbstractAudioEncoder$3";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ AbstractC54342R1p A01;
    public final /* synthetic */ InterfaceC22086AfT A02;

    public RunnableC54918RSx(Handler handler, AbstractC54342R1p abstractC54342R1p, InterfaceC22086AfT interfaceC22086AfT) {
        this.A01 = abstractC54342R1p;
        this.A02 = interfaceC22086AfT;
        this.A00 = handler;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0044 A[Catch: Exception -> 0x006c, all -> 0x007b, TryCatch #0 {Exception -> 0x006c, blocks: (B:45:0x0007, B:47:0x000b, B:49:0x0012, B:51:0x0018, B:52:0x001d, B:54:0x0029, B:60:0x0035, B:61:0x003a, B:62:0x0040, B:64:0x0044, B:66:0x0048, B:72:0x005d, B:69:0x0053), top: B:82:0x0007, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0053 A[Catch: Exception -> 0x006c, all -> 0x007b, TryCatch #0 {Exception -> 0x006c, blocks: (B:45:0x0007, B:47:0x000b, B:49:0x0012, B:51:0x0018, B:52:0x001d, B:54:0x0029, B:60:0x0035, B:61:0x003a, B:62:0x0040, B:64:0x0044, B:66:0x0048, B:72:0x005d, B:69:0x0053), top: B:82:0x0007, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005d A[Catch: Exception -> 0x006c, all -> 0x007b, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:45:0x0007, B:47:0x000b, B:49:0x0012, B:51:0x0018, B:52:0x001d, B:54:0x0029, B:60:0x0035, B:61:0x003a, B:62:0x0040, B:64:0x0044, B:66:0x0048, B:72:0x005d, B:69:0x0053), top: B:82:0x0007, outer: #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Exception excA00;
        AbstractC54342R1p abstractC54342R1p = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A02;
        Handler handler = this.A00;
        try {
            try {
                if (abstractC54342R1p instanceof C51653Ox4) {
                    C51653Ox4 c51653Ox4 = (C51653Ox4) abstractC54342R1p;
                    if (((AbstractC54342R1p) c51653Ox4).A01 != null && c51653Ox4.A08 == C0RG.A0C) {
                        C51653Ox4.A00(((AbstractC54342R1p) c51653Ox4).A01, c51653Ox4);
                    }
                }
                boolean zBXU = abstractC54342R1p.A06.BXU(116);
                if (abstractC54342R1p.A01 != null) {
                    Integer num = abstractC54342R1p.A08;
                    Integer num2 = C0RG.A0C;
                    if (num == num2) {
                        if (!zBXU) {
                            abstractC54342R1p.A01.stop();
                            abstractC54342R1p.A01.release();
                        }
                        if (abstractC54342R1p.A08 != num2) {
                            MediaCodec mediaCodec = abstractC54342R1p.A01;
                            if (mediaCodec != null) {
                                excA00 = QTC.A01(mediaCodec);
                                Exception excA002 = QTC.A00(mediaCodec);
                                if (excA00 == null) {
                                    excA00 = excA002;
                                }
                            }
                        } else {
                            excA00 = QTC.A00(abstractC54342R1p.A01);
                        }
                        if (excA00 != null) {
                            throw excA00;
                        }
                    } else {
                        if (!zBXU) {
                            abstractC54342R1p.A01.release();
                        }
                        if (abstractC54342R1p.A08 != num2) {
                        }
                        if (excA00 != null) {
                        }
                    }
                }
                abstractC54342R1p.A08 = C0RG.A00;
                abstractC54342R1p.A01 = null;
                abstractC54342R1p.A00 = null;
                abstractC54342R1p.A02 = null;
                QSe.A00(handler, interfaceC22086AfT);
            } catch (Exception e) {
                QSe.A01(handler, interfaceC22086AfT, e);
                abstractC54342R1p.A08 = C0RG.A00;
                abstractC54342R1p.A01 = null;
                abstractC54342R1p.A00 = null;
                abstractC54342R1p.A02 = null;
            }
        } catch (Throwable th) {
            abstractC54342R1p.A08 = C0RG.A00;
            abstractC54342R1p.A01 = null;
            abstractC54342R1p.A00 = null;
            abstractC54342R1p.A02 = null;
            throw th;
        }
    }
}
