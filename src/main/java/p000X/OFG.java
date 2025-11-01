package p000X;

/* loaded from: classes9.dex */
public final class OFG implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaUploader$2";
    public final /* synthetic */ InterfaceC55930Rsg A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C48072Mt7 A03;

    public OFG(InterfaceC55930Rsg interfaceC55930Rsg, String str, String str2, C48072Mt7 c48072Mt7) {
        this.A03 = c48072Mt7;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = interfaceC55930Rsg;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C44926LCt c44926LCt = new C44926LCt(AnonymousClass001.A0G(this.A01), "image/jpeg");
            C51313OqE c51313OqE = new C51313OqE();
            c51313OqE.A08 = this.A02;
            c51313OqE.A04(Px6.A00());
            c51313OqE.A02(new OqL(0, false));
            this.A03.A00.DBu(new C51316OqH(c51313OqE), c44926LCt, this.A00);
        } catch (C52312PkR e) {
            this.A00.C4V(e);
        }
    }
}
