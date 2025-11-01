package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes6.dex */
public final class CwV {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C23126Axd A02;

    public CwV(FbUserSession fbUserSession, C273418w c273418w, C23126Axd c23126Axd) {
        this.A02 = c23126Axd;
        this.A00 = fbUserSession;
        this.A01 = c273418w;
    }

    public void A00() {
        C23126Axd c23126Axd = this.A02;
        C27100Cor c27100Cor = (C27100Cor) c23126Axd.A05.getValue();
        C0M4 c0m4 = c27100Cor.A01.A00;
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        int i = c27100Cor.A00;
        quickPerformanceLoggerA0W.markerAnnotate(744820896, i, "fail_reason", "save");
        C18N.A0W(c0m4).markerEnd(744820896, i, (short) 3);
        ((C22G) c23126Axd.A03.getValue()).A00(c23126Axd.A00, CK5.A02);
    }
}
