package p000X;

/* loaded from: classes7.dex */
public final class HBG implements Runnable {
    public static final String __redex_internal_original_name = "BlockerComposerPresenter$sendAdContextStatusUpdateMutation$futureCallback$1$onFailure$1";
    public final /* synthetic */ C135646Xp A00;

    public HBG(C135646Xp c135646Xp) {
        this.A00 = c135646Xp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C135656Xq c135656Xq = (C135656Xq) this.A00.A04();
        C125865w9 c125865w9 = (C125865w9) c135656Xq.A0A.get();
        GD1 gd1A00 = GRP.A00(c135656Xq.A09.A01().getContext());
        gd1A00.A00(2132023194);
        GRP.A01(gd1A00, c125865w9);
    }
}
