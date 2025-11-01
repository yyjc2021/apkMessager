package p000X;

/* renamed from: X.KYd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43107KYd implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ EnumC40022Iym A03;
    public final /* synthetic */ C03G A04;

    public RunnableC43107KYd(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, I14 i14, EnumC40022Iym enumC40022Iym, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = i14;
        this.A00 = c41922Jrn;
        this.A03 = enumC40022Iym;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_calculate_size");
            C03G c03g = this.A04;
            I14 i14 = this.A02;
            C41922Jrn c41922Jrn = this.A00;
            EnumC40022Iym enumC40022Iym = this.A03;
            C24750yX.A0G(c41922Jrn, 0);
            float fA03 = c41922Jrn.A03(AbstractC41982JtD.A02(enumC40022Iym));
            Float f = i14.A07;
            float f2 = AbstractC165617oR.A0A(((AbstractC37931I1b) i14).A04.A0C).fontScale;
            if (f != null && !C24750yX.A0R(f, 0.0f)) {
                float fFloatValue = f.floatValue();
                if (f2 >= fFloatValue) {
                    fA03 = (fA03 / f2) * fFloatValue;
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, Float.valueOf(fA03), "fds_text_calculate_size", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_text_calculate_size");
            throw th;
        }
    }
}
