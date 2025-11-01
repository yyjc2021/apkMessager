package p000X;

/* loaded from: classes8.dex */
public final class KZM implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$6";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ InterfaceC77103i2 A03;
    public final /* synthetic */ CharSequence A04;
    public final /* synthetic */ C03G A05;

    public KZM(C41797Jnk c41797Jnk, I14 i14, InterfaceC77103i2 interfaceC77103i2, CharSequence charSequence, C03G c03g, int i) {
        this.A01 = c41797Jnk;
        this.A05 = c03g;
        this.A02 = i14;
        this.A03 = interfaceC77103i2;
        this.A04 = charSequence;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence charSequenceBjF;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_emoji_processing");
            C03G c03g = this.A05;
            I14 i14 = this.A02;
            if (i14.A05.A0F) {
                charSequenceBjF = i14.A06;
            } else {
                charSequenceBjF = this.A03.BjF(this.A00, this.A04);
            }
            AbstractC36438HSt.A1K(c41797Jnk, charSequenceBjF, "fds_text_emoji_processing", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_text_emoji_processing");
            throw th;
        }
    }
}
