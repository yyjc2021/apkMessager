package p000X;

import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class KZN implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$8";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ I14 A03;
    public final /* synthetic */ EnumC40022Iym A04;
    public final /* synthetic */ C03G A05;

    public KZN(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I14 i14, EnumC40022Iym enumC40022Iym, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A05 = c03g;
        this.A00 = c41922Jrn;
        this.A04 = enumC40022Iym;
        this.A01 = c41797Jnk2;
        this.A03 = i14;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_calculate_line_height");
            C03G c03g = this.A05;
            C41922Jrn c41922Jrn = this.A00;
            EnumC40022Iym enumC40022Iym = this.A04;
            C41797Jnk c41797Jnk2 = this.A01;
            AbstractC93754aD.A1K(c41922Jrn, c41797Jnk2);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            float fA00 = C18N.A00(AbstractC36435HSq.A1H(new RunnableC43110KYg(c41922Jrn, c41797Jnk2, c41797Jnk2, enumC40022Iym, c03gA0x), "fds_text_line_height_pt", c03gA0x));
            I14 i14 = this.A03;
            float fA06 = fA00 + i14.A09.A06(R.integer._name_removed__res_0x7f0c0016);
            Float f = i14.A07;
            float f2 = AbstractC165617oR.A0A(((AbstractC37931I1b) i14).A04.A0C).fontScale;
            if (f != null && !C24750yX.A0R(f, 0.0f)) {
                float fFloatValue = f.floatValue();
                if (f2 >= fFloatValue) {
                    fA06 = (fA06 / f2) * fFloatValue;
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, Float.valueOf(fA06), "fds_text_calculate_line_height", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fds_text_calculate_line_height");
            throw th;
        }
    }
}
