package p000X;

import com.facebook.webrtc.models.FbWebrtcDataMessage;

/* loaded from: classes5.dex */
public final class ASP implements Runnable {
    public static final String __redex_internal_original_name = "OrcaRsysCallUtils$sendDataMessageTransacted$1";
    public final /* synthetic */ C8NR A00;
    public final /* synthetic */ FbWebrtcDataMessage A01;

    public ASP(C8NR c8nr, FbWebrtcDataMessage fbWebrtcDataMessage) {
        this.A00 = c8nr;
        this.A01 = fbWebrtcDataMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8NR.A01(this.A00, this.A01, true);
    }
}
