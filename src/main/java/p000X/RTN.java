package p000X;

import android.net.Uri;

/* loaded from: classes10.dex */
public final class RTN implements Runnable {
    public static final String __redex_internal_original_name = "ArmadilloMediaDownloader$streamingDownload$3$callback$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ InterfaceC55932Rsi A01;
    public final /* synthetic */ String A02;

    public RTN(Uri uri, InterfaceC55932Rsi interfaceC55932Rsi, String str) {
        this.A01 = interfaceC55932Rsi;
        this.A02 = str;
        this.A00 = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.CXK(this.A02, this.A00);
    }
}
