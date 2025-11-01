package p000X;

/* loaded from: classes5.dex */
public final class ARY implements Runnable {
    public static final String __redex_internal_original_name = "CameraDevice$13$1$1";
    public final /* synthetic */ NRG A00;
    public final /* synthetic */ byte[] A01;

    public ARY(NRG nrg, byte[] bArr) {
        this.A00 = nrg;
        this.A01 = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr = this.A01;
        C206719rE c206719rE = ((CallableC21675AVw) this.A00.A00).A00;
        if (bArr == null) {
            c206719rE.A00.BtW(new C51784P2p("Failed to take photo.", AnonymousClass001.A0T("Jpeg data returned by Camera is null.")));
        } else {
            InterfaceC22295AjI interfaceC22295AjI = c206719rE.A00;
            interfaceC22295AjI.Bte(bArr);
            interfaceC22295AjI.Bta();
        }
    }
}
