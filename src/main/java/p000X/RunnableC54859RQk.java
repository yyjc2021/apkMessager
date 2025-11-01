package p000X;

import java.io.File;

/* renamed from: X.RQk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54859RQk implements Runnable {
    public static final String __redex_internal_original_name = "MusicLibraryDownloadHelper$downloadMusic$downloadMusicFuture$1$run$1";
    public final /* synthetic */ InterfaceC55799Rpt A00;
    public final /* synthetic */ File A01;

    public RunnableC54859RQk(InterfaceC55799Rpt interfaceC55799Rpt, File file) {
        this.A00 = interfaceC55799Rpt;
        this.A01 = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.CY9(this.A01);
    }
}
