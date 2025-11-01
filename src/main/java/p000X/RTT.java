package p000X;

/* loaded from: classes10.dex */
public final class RTT implements Runnable {
    public static final String __redex_internal_original_name = "MusicLibraryDownloadHelper$downloadMusic$downloadMusicFuture$1$run$2$onFailure$1";
    public final /* synthetic */ InterfaceC55799Rpt A00;
    public final /* synthetic */ Qm2 A01;
    public final /* synthetic */ String A02;

    public RTT(InterfaceC55799Rpt interfaceC55799Rpt, Qm2 qm2, String str) {
        this.A00 = interfaceC55799Rpt;
        this.A01 = qm2;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.C4R();
        Qm2 qm2 = this.A01;
        String str = this.A02;
        synchronized (qm2.A05) {
            qm2.A06.remove(str);
        }
    }
}
