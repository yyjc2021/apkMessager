package p000X;

/* renamed from: X.KSk */
/* loaded from: classes8.dex */
public final class RunnableC42958KSk implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$endCarousel$1";
    public final /* synthetic */ C36556HYj A00;

    public RunnableC42958KSk(C36556HYj c36556HYj) {
        this.A00 = c36556HYj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36556HYj c36556HYj = this.A00;
        c36556HYj.A04 = true;
        C78333kU.A00.A03("LmsRtssController", "endCarousel");
        JTB jtb = c36556HYj.A02;
        if (jtb != null) {
            jtb.A03 = false;
            jtb.A02.setBoolValue(jtb.A01, AbstractC22358AkJ.A1Z(C0RG.A01.intValue()) ? 1 : 0, false);
        }
        C36556HYj.A01(c36556HYj, new C187868si(c36556HYj, 14));
        C36556HYj.A00(c36556HYj);
    }
}
