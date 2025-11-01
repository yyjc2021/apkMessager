package p000X;

import com.facebook.stash.core.FileStash;

/* renamed from: X.RUf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54952RUf implements Runnable {
    public static final String __redex_internal_original_name = "MusicLibraryDownloadHelper$downloadMusic$downloadMusicFuture$1$run$2$onResponse$1$1$1$2";
    public final /* synthetic */ InterfaceC55799Rpt A00;
    public final /* synthetic */ Qm2 A01;
    public final /* synthetic */ FileStash A02;
    public final /* synthetic */ String A03;

    public RunnableC54952RUf(InterfaceC55799Rpt interfaceC55799Rpt, Qm2 qm2, FileStash fileStash, String str) {
        this.A00 = interfaceC55799Rpt;
        this.A02 = fileStash;
        this.A03 = str;
        this.A01 = qm2;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55799Rpt interfaceC55799Rpt = this.A00;
        FileStash fileStash = this.A02;
        String str = this.A03;
        interfaceC55799Rpt.CY9(fileStash.getFilePath(str));
        Qm2 qm2 = this.A01;
        synchronized (qm2.A05) {
            qm2.A06.remove(str);
        }
    }
}
