package p000X;

/* renamed from: X.RLs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54748RLs implements Runnable {
    public static final String __redex_internal_original_name = "BoomerangOutputFrameHandler$2";
    public final /* synthetic */ R3H A00;

    public RunnableC54748RLs(R3H r3h) {
        this.A00 = r3h;
    }

    @Override // java.lang.Runnable
    public void run() {
        double size = r0.A0F.size() / 20.0d;
        InterfaceC22228Ai6 interfaceC22228Ai6 = this.A00.A09.A00.A06;
        if (interfaceC22228Ai6 != null) {
            interfaceC22228Ai6.CMq(size);
        }
    }
}
