package p000X;

/* loaded from: classes9.dex */
public final class O8R implements Runnable {
    public static final String __redex_internal_original_name = "ViewStickerPackHandlerImpl$viewStickerPack$1$onLoadFailed$1";
    public final /* synthetic */ C6U9 A00;

    public O8R(C6U9 c6u9) {
        this.A00 = c6u9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6U9 c6u9 = this.A00;
        C34820Gfu c34820Gfu = c6u9.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        ECF.A10(c6u9.A03).A02(new C152387Av(c6u9.A01.getResources().getString(2132023194)));
    }
}
