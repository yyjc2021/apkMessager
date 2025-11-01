package p000X;

import android.graphics.Typeface;

/* renamed from: X.KYe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43108KYe implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$3";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ EnumC40022Iym A03;
    public final /* synthetic */ C03G A04;

    public RunnableC43108KYe(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, I14 i14, EnumC40022Iym enumC40022Iym, C03G c03g) {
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
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_get_typeface");
            C03G c03g = this.A04;
            I14 i14 = this.A02;
            Typeface typefaceA01 = i14.A02;
            if (typefaceA01 == null) {
                typefaceA01 = AbstractC41982JtD.A01(C41681s6.A00(((AbstractC37931I1b) i14).A04), this.A00, this.A03);
            }
            AbstractC36438HSt.A1K(c41797Jnk, typefaceA01, "fds_text_get_typeface", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_text_get_typeface");
            throw th;
        }
    }
}
