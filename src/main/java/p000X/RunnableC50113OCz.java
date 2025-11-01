package p000X;

/* renamed from: X.OCz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50113OCz implements Runnable {
    public static final String __redex_internal_original_name = "ServicesMediaUploader$2";
    public final /* synthetic */ C48006Mrx A00;
    public final /* synthetic */ InterfaceC55930Rsg A01;
    public final /* synthetic */ String A02;

    public RunnableC50113OCz(C48006Mrx c48006Mrx, InterfaceC55930Rsg interfaceC55930Rsg, String str) {
        this.A00 = c48006Mrx;
        this.A02 = str;
        this.A01 = interfaceC55930Rsg;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C44926LCt c44926LCt = new C44926LCt(AnonymousClass001.A0G(this.A02), "image/jpeg");
            C51313OqE c51313OqE = new C51313OqE();
            c51313OqE.A03(EnumC44931LCz.A1W);
            c51313OqE.A04(Px6.A00());
            c51313OqE.A02(new OqL(0, false));
            this.A00.A00.DBu(new C51316OqH(c51313OqE), c44926LCt, this.A01);
        } catch (C52312PkR e) {
            this.A01.C4V(e);
        }
    }
}
