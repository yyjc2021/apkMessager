package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class OF6 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onShowAdAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ QuicksilverWebviewService A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OF6(LID lid, QuicksilverWebviewService quicksilverWebviewService, String str, String str2) {
        this.A00 = lid;
        this.A02 = str;
        this.A01 = quicksilverWebviewService;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(this.A00.A0G);
        if (interfaceC50558OYn != null) {
            String str = this.A02;
            QuicksilverWebviewService quicksilverWebviewService = this.A01;
            boolean zD9P = interfaceC50558OYn.D9P(new C49775Nye(quicksilverWebviewService, this.A03), str);
            if (Boolean.valueOf(zD9P) == null || !zD9P) {
                return;
            }
            try {
                quicksilverWebviewService.onPause();
            } catch (Exception unused) {
            }
        }
    }
}
