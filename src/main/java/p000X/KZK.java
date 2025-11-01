package p000X;

import android.text.Spanned;

/* loaded from: classes8.dex */
public final class KZK implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$11";
    public final /* synthetic */ C40334JAd A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ C2IM A03;
    public final /* synthetic */ CharSequence A04;
    public final /* synthetic */ C03G A05;

    public KZK(C40334JAd c40334JAd, C41797Jnk c41797Jnk, I14 i14, C2IM c2im, CharSequence charSequence, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A05 = c03g;
        this.A04 = charSequence;
        this.A02 = i14;
        this.A03 = c2im;
        this.A00 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FFu[] fFuArr;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_apply_spannable_options");
            C03G c03g = this.A05;
            CharSequence charSequence = this.A04;
            if (charSequence instanceof Spanned) {
                C40831JUi c40831JUi = this.A02.A05;
                if (c40831JUi.A0E) {
                    C2IM c2im = this.A03;
                    c2im.A35(true);
                    c2im.A2Y(c40831JUi.A00);
                    c2im.A01.A0A = this.A00.A00(EnumC41571rt.A11);
                    Spanned spanned = (Spanned) charSequence;
                    if (spanned != null && (fFuArr = (FFu[]) spanned.getSpans(0, charSequence.length(), FFu.class)) != null && fFuArr.length != 0) {
                        c2im.A2H(true);
                    }
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "fds_text_apply_spannable_options", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_text_apply_spannable_options");
            throw th;
        }
    }
}
