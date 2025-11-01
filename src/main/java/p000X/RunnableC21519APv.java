package p000X;

/* renamed from: X.APv */
/* loaded from: classes5.dex */
public final class RunnableC21519APv implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcEffectsManagerImpl$updateAvailableBackgrounds$1";
    public final /* synthetic */ A2B A00;

    public RunnableC21519APv(A2B a2b) {
        this.A00 = a2b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A2B a2b = this.A00;
        C8I7 c8i7 = a2b.A0B;
        if (c8i7 != null && c8i7.A0F() && a2b.A0H) {
            a2b.A0H = false;
            a2b.A02();
        }
    }
}
