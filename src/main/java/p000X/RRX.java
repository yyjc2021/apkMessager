package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RRX implements Runnable {
    public static final String __redex_internal_original_name = "VideoPlayerSessionLogger$reportVideoLoggingEvents$runnable$1";
    public final /* synthetic */ C50974Ohu A00;
    public final /* synthetic */ List A01;

    public RRX(C50974Ohu c50974Ohu, List list) {
        this.A00 = c50974Ohu;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C50974Ohu c50974Ohu = this.A00;
        c50974Ohu.videoLoggerHandler.Cr4(this.A01, c50974Ohu.A00);
    }
}
