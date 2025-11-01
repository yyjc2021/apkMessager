package p000X;

/* renamed from: X.Ok6 */
/* loaded from: classes10.dex */
public final class RunnableC51100Ok6 implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onVideoStartedPlaying$1";
    public final /* synthetic */ C51065OjS A00;
    public final /* synthetic */ C51063OjQ A01;

    public RunnableC51100Ok6(C51065OjS c51065OjS, C51063OjQ c51063OjQ) {
        this.A01 = c51063OjQ;
        this.A00 = c51065OjS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51063OjQ c51063OjQ = this.A01;
        if (c51063OjQ.A0v) {
            C02M.A05("FbHeroPlayer.mVideoPlayerListener.onAfterVideoPlayed", -1027906599);
            try {
                C51073Oja c51073Oja = this.A00.A01;
                if (c51073Oja != null) {
                    InterfaceC56019RuP interfaceC56019RuP = c51063OjQ.A0R;
                    EnumC105054wK enumC105054wK = c51073Oja.A0o;
                    C118835ih c118835ih = c51063OjQ.A08;
                    if (c118835ih == null) {
                        AbstractC50863Ofy.A1B();
                        throw C0RU.createAndThrow();
                    }
                    interfaceC56019RuP.Bol(enumC105054wK, c118835ih.A0W);
                }
                C02M.A00(596061867);
            } catch (Throwable th) {
                C02M.A00(297317821);
                throw th;
            }
        }
    }
}
