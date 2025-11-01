package p000X;

/* renamed from: X.DgL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28760DgL implements Runnable {
    public static final String __redex_internal_original_name = "EmojiReactionComponent$animatedNativeEmoji$1$1$onAnimatableCreated$1";
    public final /* synthetic */ InterfaceC76573fZ A00;
    public final /* synthetic */ C25190Brv A01;

    public RunnableC28760DgL(InterfaceC76573fZ interfaceC76573fZ, C25190Brv c25190Brv) {
        this.A00 = interfaceC76573fZ;
        this.A01 = c25190Brv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC76573fZ interfaceC76573fZ = this.A00;
        C25190Brv c25190Brv = this.A01;
        interfaceC76573fZ.CqB(1);
        if (c25190Brv.A08) {
            interfaceC76573fZ.Cue(0.95f);
        } else {
            interfaceC76573fZ.A6E(c25190Brv.A05);
            interfaceC76573fZ.ChI();
        }
    }
}
