package p000X;

/* loaded from: classes9.dex */
public final class O8S implements Runnable {
    public static final String __redex_internal_original_name = "ViewStickerPackHandlerImpl$viewStickerPack$1$onLoadingAsync$1";
    public final /* synthetic */ C6U9 A00;

    public O8S(C6U9 c6u9) {
        this.A00 = c6u9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6U9 c6u9 = this.A00;
        C34820Gfu c34820GfuA03 = c6u9.A00;
        if (c34820GfuA03 == null) {
            c34820GfuA03 = ((GDQ) C273418w.A0D(c6u9.A05)).A03(c6u9.A0B.getContext(), c6u9.A01.getResources().getText(2132023201).toString());
            c6u9.A00 = c34820GfuA03;
        }
        c34820GfuA03.ABM();
    }
}
