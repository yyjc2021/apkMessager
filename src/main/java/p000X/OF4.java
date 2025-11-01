package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class OF4 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onGetRewardedInterstitialAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ QuicksilverWebviewService A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OF4(LID lid, QuicksilverWebviewService quicksilverWebviewService, String str, String str2) {
        this.A00 = lid;
        this.A01 = quicksilverWebviewService;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50558OYn interfaceC50558OYn;
        LID lid = this.A00;
        if (lid.A0M == null || (interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lid.A0G)) == null) {
            return;
        }
        QuicksilverWebviewService quicksilverWebviewService = this.A01;
        interfaceC50558OYn.BTm(quicksilverWebviewService, new C49775Nye(quicksilverWebviewService, this.A03), this.A02);
    }
}
