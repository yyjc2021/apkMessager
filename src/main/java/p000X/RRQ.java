package p000X;

/* loaded from: classes10.dex */
public final class RRQ implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onPlaybackError$1";
    public final /* synthetic */ C51063OjQ A00;
    public final /* synthetic */ C53860QhX A01;

    public RRQ(C51063OjQ c51063OjQ, C53860QhX c53860QhX) {
        this.A00 = c51063OjQ;
        this.A01 = c53860QhX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("FbHeroPlayer.mVideoPlayerListener.onError", 331089592);
        try {
            InterfaceC56019RuP interfaceC56019RuP = this.A00.A0R;
            C53860QhX c53860QhX = this.A01;
            EnumC51000OiK enumC51000OiK = c53860QhX.A00;
            String strName = enumC51000OiK.name();
            EnumC52206Pfv enumC52206PfvA00 = EnumC52206Pfv.A00.A00(enumC51000OiK);
            String str = c53860QhX.A02;
            C24750yX.A0B(str);
            interfaceC56019RuP.C3U(enumC52206PfvA00, strName, str);
            C02M.A00(-1052854677);
        } catch (Throwable th) {
            C02M.A00(-43493384);
            throw th;
        }
    }
}
