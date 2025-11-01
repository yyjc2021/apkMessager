package p000X;

/* loaded from: classes8.dex */
public final class KX5 implements Runnable {
    public static final String __redex_internal_original_name = "GrootFallbackImpl$play$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ EnumC105054wK A01;
    public final /* synthetic */ C6I5 A02;

    public KX5(EnumC105054wK enumC105054wK, C6I5 c6i5, int i) {
        this.A02 = c6i5;
        this.A01 = enumC105054wK;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6IC c6icA07;
        C6I5 c6i5 = this.A02;
        EnumC105054wK enumC105054wK = this.A01;
        int i = this.A00;
        C167227rv c167227rvA00 = C6I5.A00(c6i5);
        if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null || c6icA07 != c6i5.A04) {
            return;
        }
        AbstractC36448HTg.A03(enumC105054wK, c6icA07, i);
    }
}
