package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class OFX implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onLoadAdAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OFX(LID lid, String str, String str2, String str3, String str4) {
        this.A00 = lid;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A04 = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50558OYn interfaceC50558OYn;
        LID lid = this.A00;
        QuicksilverWebviewService quicksilverWebviewService = lid.A0M;
        if (quicksilverWebviewService == null || (interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lid.A0G)) == null) {
            return;
        }
        String str = this.A01;
        String str2 = this.A02;
        String str3 = lid.A0K.A0K;
        if (str3 == null) {
            str3 = "";
        }
        interfaceC50558OYn.Bdz(new C49775Nye(quicksilverWebviewService, this.A03), str, str2, str3, this.A04);
    }
}
