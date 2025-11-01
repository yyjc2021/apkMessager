package p000X;

/* loaded from: classes9.dex */
public final class ODB implements Runnable {
    public static final String __redex_internal_original_name = "BaseOffsiteFbPaySDKInjector$sendMessageToWebView$1$1";
    public final /* synthetic */ OTB A00;
    public final /* synthetic */ C46942MXj A01;
    public final /* synthetic */ LVK A02;

    public ODB(OTB otb, C46942MXj c46942MXj, LVK lvk) {
        this.A02 = lvk;
        this.A00 = otb;
        this.A01 = c46942MXj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MWN mwn = this.A02.A0B;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        mwn.A00(this.A01.A00, this.A00, num, num2);
    }
}
