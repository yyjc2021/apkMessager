package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.util.EventLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132156Jt implements EventLogger {
    public VpsEventCallback A00;

    @Override // com.facebook.video.util.EventLogger
    public void logEvent(String str, String str2) {
        C24750yX.A0I(str, str2);
        VpsEventCallback vpsEventCallback = this.A00;
        P5J p5j = new P5J(EnumC132206Jy.A06);
        p5j.eventName = str;
        p5j.extraData = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        vpsEventCallback.ADL(p5j);
    }

    @Override // com.facebook.video.util.EventLogger
    public void logLiveTraceFrameDownloaded(long j, long j2, String str, long j3) {
    }
}
