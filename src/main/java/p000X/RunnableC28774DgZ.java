package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DgZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28774DgZ implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$updateCarouselPosition$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C36556HYj A01;

    @NeverInline
    public RunnableC28774DgZ(C36556HYj c36556HYj, int i) {
        this.A01 = c36556HYj;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JTB jtb = this.A01.A02;
        if (jtb != null) {
            int i = this.A00;
            jtb.A00 = i;
            jtb.A02.setIntValue(jtb.A01, AbstractC22358AkJ.A1Z(C0RG.A00.intValue()) ? 1 : 0, i);
        }
    }
}
