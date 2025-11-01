package p000X;

/* loaded from: classes9.dex */
public final class OFQ implements Runnable {
    public static final String __redex_internal_original_name = "InternalFbEffectManagerFactory$1";
    public final /* synthetic */ OTP A00;
    public final /* synthetic */ OTX A01;
    public final /* synthetic */ MS1 A02;
    public final /* synthetic */ C48189Mvb A03;
    public final /* synthetic */ InterfaceC22254Aia A04;

    public OFQ(OTP otp, OTX otx, MS1 ms1, C48189Mvb c48189Mvb, InterfaceC22254Aia interfaceC22254Aia) {
        this.A03 = c48189Mvb;
        this.A00 = otp;
        this.A02 = ms1;
        this.A01 = otx;
        this.A04 = interfaceC22254Aia;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48189Mvb c48189Mvb = this.A03;
        if (c48189Mvb.A08 == null) {
            C48189Mvb.A00(this.A01, this.A02, c48189Mvb, this.A04);
        }
        this.A00.C2b(c48189Mvb.A08);
    }
}
