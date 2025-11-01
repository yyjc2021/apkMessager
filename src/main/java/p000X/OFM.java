package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class OFM implements Runnable {
    public static final String __redex_internal_original_name = "BrowserReportingOrchestrator$4";
    public final /* synthetic */ C48641NDw A00;
    public final /* synthetic */ InterfaceC55860RrE A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OFM(C48641NDw c48641NDw, InterfaceC55860RrE interfaceC55860RrE, SettableFuture settableFuture, String str, String str2) {
        this.A00 = c48641NDw;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = interfaceC55860RrE;
        this.A02 = settableFuture;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A01.DBu(AbstractC44812L6r.A0Q(), new C44926LCt(AnonymousClass001.A0G(this.A03), this.A04), new C49342NmS(this, 1));
        } catch (Exception e) {
            this.A02.setException(e);
        }
    }
}
