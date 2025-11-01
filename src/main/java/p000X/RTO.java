package p000X;

import com.facebook.msys.mcf.MsysError;

/* loaded from: classes10.dex */
public final class RTO implements Runnable {
    public static final String __redex_internal_original_name = "ArmadilloMediaDownloader$streamingDownload$3$callback$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC55932Rsi A01;
    public final /* synthetic */ MsysError A02;

    public RTO(InterfaceC55932Rsi interfaceC55932Rsi, MsysError msysError, int i) {
        this.A01 = interfaceC55932Rsi;
        this.A02 = msysError;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BT8 bt8;
        InterfaceC55932Rsi interfaceC55932Rsi = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("streaming download media error: ");
        MsysError msysError = this.A02;
        RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T(AnonymousClass001.A0b(msysError, sbA0k));
        int i = this.A00;
        C51034Ois c51034Ois = C51034Ois.A00;
        if (msysError != null) {
            String domain = msysError.getDomain();
            C24750yX.A0C(domain);
            bt8 = new BT8(msysError.getCode(), domain, msysError.getUserInfo());
        } else {
            bt8 = null;
        }
        interfaceC55932Rsi.C4p(bt8, runtimeExceptionA0T, i);
    }
}
