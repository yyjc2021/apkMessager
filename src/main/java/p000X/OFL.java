package p000X;

/* loaded from: classes9.dex */
public final class OFL implements Runnable {
    public static final String __redex_internal_original_name = "ShowBottomSheetActionHandler$show$1";
    public final /* synthetic */ EnumC99524kr A00;
    public final /* synthetic */ NG9 A01;
    public final /* synthetic */ MTP A02;
    public final /* synthetic */ C48389N2c A03;
    public final /* synthetic */ BTP A04;

    public OFL(EnumC99524kr enumC99524kr, NG9 ng9, MTP mtp, C48389N2c c48389N2c, BTP btp) {
        this.A01 = ng9;
        this.A02 = mtp;
        this.A03 = c48389N2c;
        this.A00 = enumC99524kr;
        this.A04 = btp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NMP.A00(this.A00, this.A01, this.A02, this.A03, this.A04);
    }
}
