package p000X;

/* loaded from: classes11.dex */
public final class TtJ implements Runnable {
    public static final String __redex_internal_original_name = "PollStickerOverlayExperimentalController$4";
    public final /* synthetic */ TVv A00;

    public TtJ(TVv tVv) {
        this.A00 = tVv;
    }

    @Override // java.lang.Runnable
    public void run() {
        C02M.A05("PollStickerOverlayController.Runnable2.run", 398879411);
        try {
            this.A00.A0A();
            C02M.A00(1033488083);
        } catch (Throwable th) {
            C02M.A00(602542795);
            throw th;
        }
    }
}
