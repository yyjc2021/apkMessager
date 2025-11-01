package p000X;

/* loaded from: classes10.dex */
public final class RTM implements Runnable {
    public static final String __redex_internal_original_name = "ArmadilloMediaDownloader$streamingDownload$1$callback$1";
    public final /* synthetic */ InterfaceC55932Rsi A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RTM(InterfaceC55932Rsi interfaceC55932Rsi, String str, String str2) {
        this.A00 = interfaceC55932Rsi;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.CXL(this.A02, this.A01);
    }
}
